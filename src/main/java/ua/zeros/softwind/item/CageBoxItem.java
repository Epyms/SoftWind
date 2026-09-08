package ua.zeros.softwind.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.block.CageBoxBlock;
import ua.zeros.softwind.client.SwSoundEvents;
import ua.zeros.softwind.interfaces.IMob;
import ua.zeros.softwind.utils.CompoundTagUtil;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.UUID;

@ParametersAreNonnullByDefault
public class CageBoxItem extends BlockItem {

    public static final String ENTITY_DATA_NAME = "entityData";

    public CageBoxItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(ItemStack itemStack, Player player, LivingEntity livingEntity, InteractionHand interactionHand) {
        ItemStack handStack = player.getItemInHand(interactionHand);
        CompoundTag nbt = handStack.getTag();
        if (nbt == null) return InteractionResult.CONSUME;
        CompoundTag blockEntityTag = nbt.getCompound("BlockEntityTag");
        boolean hasEntityData = blockEntityTag.contains(ENTITY_DATA_NAME);

        boolean canTake = canTakeEntity(player, livingEntity);
        if (!player.level().isClientSide() && !hasEntityData && canTake) {
            CompoundTag entityData = new CompoundTag();
            entityData.put("data", livingEntity.serializeNBT());

            Component name = livingEntity.getName();
            if (name.getContents() instanceof TranslatableContents translatableContents) {
                entityData.putString("name", translatableContents.getKey());
            } else {
                entityData.putString("name", name.getString());
            }

            if (livingEntity instanceof IMob iMob) {
                SoundEvent ambientSoundEvent = iMob.softwind$getAmbientSound();
                if (ambientSoundEvent != null) {
                    CompoundTag ambientSound = CompoundTagUtil.createNbtFromSoundEvent(ambientSoundEvent);
                    ambientSound.putFloat("volume", iMob.softwind$getSoundVolume());
                    ambientSound.putFloat("pitch", iMob.softwind$getVoicePitch());
                    entityData.put("ambientSound", ambientSound);
                }
            }

            if (livingEntity instanceof Bee bee && !player.isCreative()) {
                setNearbeBeeAnger(player.level(), player, bee);
            }

            livingEntity.remove(Entity.RemovalReason.DISCARDED);

            if (handStack.getCount() == 1) {
                blockEntityTag.put(ENTITY_DATA_NAME, entityData);
                if (player.isCreative()) {
                    this.giveNewBoxStack(player, handStack, entityData);
                } else {
                    nbt.put("BlockEntityTag", blockEntityTag);
                    handStack.setTag(nbt);
                }
            } else {
                if (!player.isCreative()) handStack.setCount(handStack.getCount() - 1);
                this.giveNewBoxStack(player, handStack, entityData);
            }
            player.level().playSound(null, player.getOnPos(), SwSoundEvents.CAGE_BOX_PACK.get(), SoundSource.PLAYERS);
        }

        return InteractionResult.sidedSuccess(!hasEntityData && canTake);
    }

    protected void giveNewBoxStack(Player player, ItemStack boxStack, CompoundTag entityData) {
        ItemStack newStack = new ItemStack(boxStack.getItem(), 1);
        CompoundTag tag = new CompoundTag();
        CompoundTag data = new CompoundTag();
        data.put(ENTITY_DATA_NAME, entityData);
        tag.put("BlockEntityTag", data);
        newStack.setTag(tag);
        player.addItem(newStack);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext useOnContext) {
        Level level = useOnContext.getLevel();
        ItemStack itemStack = useOnContext.getItemInHand();
        Player player = useOnContext.getPlayer();
        if (player == null) return InteractionResult.FAIL;

        // Просте встановлення блока у світі з записом даних про моба у BlockEntity
        if (player.isShiftKeyDown()) {
            return super.useOn(useOnContext);
        }

        // Спавн нового моба у світі
        if (itemStack.getItem() instanceof CageBoxItem) {
            CompoundTag nbt = itemStack.getOrCreateTag().getCompound("BlockEntityTag");
            if (!nbt.isEmpty() && nbt.contains(ENTITY_DATA_NAME)) {
                if (!level.isClientSide) {
                    boolean isCreative = player.isCreative();

                    Entity entity = EntityType.loadEntityRecursive(nbt.getCompound(ENTITY_DATA_NAME).getCompound("data").copy(), level, (e) -> {
                        // розмір моба
                        float width = e.getBbWidth();
                        float height = e.getBbHeight();

                        BlockPos clickedPos = useOnContext.getClickedPos();
                        Direction face = useOnContext.getClickedFace();

                        // центр блоку clickedPos
                        double x = clickedPos.getX() + 0.5F;
                        double y;
                        double z = clickedPos.getZ() + 0.5F;

                        switch (face) {
                            case UP -> {
                                // верхня грань
                                VoxelShape shape = level.getBlockState(clickedPos).getCollisionShape(level, clickedPos);
                                y = clickedPos.getY() + (shape.isEmpty() ? 1.0D : shape.max(Direction.Axis.Y));
                            }
                            case DOWN -> y = clickedPos.getY() - height;
                            default -> { // NORTH, SOUTH, EAST, WEST
                                // відступ від блока з урахуванням ширини моба
                                x += face.getStepX() * (0.5D + width / 2.0D);
                                z += face.getStepZ() * (0.5D + width / 2.0D);

                                VoxelShape shape = level.getBlockState(clickedPos).getCollisionShape(level, clickedPos);
                                y = clickedPos.getY() + (shape.isEmpty() ? 0.0D : shape.min(Direction.Axis.Y));
                            }
                        }

                        e.moveTo(x, y, z, player.getYRot(), 0.0F);
                        if (isCreative) e.setUUID(UUID.randomUUID());
                        return e;
                    });

                    if (entity != null) {
                        level.addFreshEntity(entity);
                        level.playSound(null, useOnContext.getClickedPos(), SwSoundEvents.CAGE_BOX_UNPACK.get(), SoundSource.PLAYERS);
                        if (!isCreative) {
                            nbt.remove(ENTITY_DATA_NAME);
                            itemStack.setTag(nbt);
                        }
                    }
                } else {
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }


    // робить бджіл навколо гравця ворожими до нього
    public static void setNearbeBeeAnger(Level level, Player targetPlayer, Bee bee) {
        double d0 = bee.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB aabb = AABB.unitCubeFromLowerCorner(bee.position()).inflate(d0, 10.0D, d0);
        List<Bee> list = level.getEntitiesOfClass(Bee.class, aabb, EntitySelector.NO_SPECTATORS);

        for (Bee mob : list) {
            mob.setTarget(targetPlayer);
        }
    }

    // перевіряє чи можна взяти ентіті в коробку на основі розмірів його хітбоксу
    public static boolean canTakeEntity(Player player, LivingEntity livingEntity) {
        boolean flag = livingEntity instanceof TamableAnimal tamableAnimal ? tamableAnimal.isOwnedBy(player) : !(livingEntity instanceof Monster || livingEntity instanceof Bucketable);
        return flag && (livingEntity.getBbHeight() <= 1.0F && livingEntity.getBbWidth() <= 1.0F) && livingEntity.isAlive();
    }

    @Nullable
    protected BlockState getPlacementState(BlockPlaceContext blockPlaceContext) {
        BlockState blockState = this.getBlock().getStateForPlacement(blockPlaceContext);
        blockState =  blockState != null && this.canPlace(blockPlaceContext, blockState) ? blockState : null;

        if (blockState != null && blockState.hasProperty(CageBoxBlock.CAGE_BOX_PACK)) {
            ItemStack itemStack = blockPlaceContext.getItemInHand();
            blockState = blockState.setValue(CageBoxBlock.CAGE_BOX_PACK, haveEntityInside(itemStack));
        }
        return blockState;
    }

    private static boolean haveEntityInside(ItemStack itemStack) {
        CompoundTag nbt = itemStack.getOrCreateTag().getCompound("BlockEntityTag");
        return !nbt.isEmpty() && nbt.contains(ENTITY_DATA_NAME);
    }

    @Override
    public @NotNull Component getName(ItemStack itemStack) {
        CompoundTag nbt = itemStack.getOrCreateTag().getCompound("BlockEntityTag");
        Component state = nbt.contains(ENTITY_DATA_NAME) ? Component.translatable(nbt.getCompound(ENTITY_DATA_NAME).getString("name")) : Component.translatable("block.softwind.cage_box_empty");
        return Component.translatable("block.softwind.cage_box", state);
    }
}
