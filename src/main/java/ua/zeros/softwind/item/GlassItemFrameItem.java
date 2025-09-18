package ua.zeros.softwind.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.entityType.GlassItemFrame;
import ua.zeros.softwind.entity.entityType.GlowGlassItemFrame;

import javax.annotation.Nullable;
import java.util.List;

@SuppressWarnings("NullableProblems")
public class GlassItemFrameItem extends Item {

    private static final Component TOOLTIP_RANDOM_VARIANT = Component.translatable("painting.random").withStyle(ChatFormatting.GRAY);
    private final RegistryObject<EntityType<? extends GlassItemFrame>> type;

    public GlassItemFrameItem(RegistryObject<EntityType<? extends GlassItemFrame>> entityType, Properties properties) {
        super(properties);
        this.type = entityType;
    }

    protected boolean mayPlace(Player player, Direction direction, ItemStack itemStack, BlockPos blockPos) {
        return !player.level().isOutsideBuildHeight(blockPos) && player.mayUseItemAt(blockPos, direction, itemStack);
    }

    private EntityType<? extends HangingEntity> getType() {
        return this.type.isPresent() ? this.type.get() : null;
    }

    @Override
    public InteractionResult useOn(UseOnContext p_41331_) {
        BlockPos blockpos = p_41331_.getClickedPos();
        Direction direction = p_41331_.getClickedFace();
        BlockPos blockpos1 = blockpos.relative(direction);
        Player player = p_41331_.getPlayer();
        ItemStack itemstack = p_41331_.getItemInHand();
        if (player != null && !this.mayPlace(player, direction, itemstack, blockpos1)) {
            return InteractionResult.FAIL;
        } else {
            Level level = p_41331_.getLevel();
            HangingEntity hangingentity;

            if (this.getType() == ModEntityType.GLASS_ITEM_FRAME.get()) {
                hangingentity = new GlassItemFrame(level, blockpos1, direction);
            } else {
                if (this.getType() != ModEntityType.GLOW_GLASS_ITEM_FRAME.get()) {
                    return InteractionResult.sidedSuccess(level.isClientSide);
                }

                hangingentity = new GlowGlassItemFrame(level, blockpos1, direction);
            }

            CompoundTag compoundtag = itemstack.getTag();
            if (compoundtag != null) {
                EntityType.updateCustomEntityTag(level, player, hangingentity, compoundtag);
            }

            if (hangingentity.survives()) {
                if (!level.isClientSide) {
                    hangingentity.playPlacementSound();
                    level.gameEvent(player, GameEvent.ENTITY_PLACE, hangingentity.position());
                    level.addFreshEntity(hangingentity);
                }

                itemstack.shrink(1);
                return InteractionResult.sidedSuccess(level.isClientSide);
            } else {
                return InteractionResult.CONSUME;
            }
        }
    }

    public void appendHoverText(ItemStack p_270235_, @Nullable Level p_270688_, List<Component> p_270630_, TooltipFlag p_270170_) {
        super.appendHoverText(p_270235_, p_270688_, p_270630_, p_270170_);
        if (this.getType() == EntityType.PAINTING) {
            CompoundTag compoundtag = p_270235_.getTag();
            if (compoundtag != null && compoundtag.contains("EntityTag", 10)) {
                CompoundTag compoundtag1 = compoundtag.getCompound("EntityTag");
                Painting.loadVariant(compoundtag1).ifPresentOrElse((p_270767_) -> {
                    p_270767_.unwrapKey().ifPresent((p_270217_) -> {
                        p_270630_.add(Component.translatable(p_270217_.location().toLanguageKey("painting", "title")).withStyle(ChatFormatting.YELLOW));
                        p_270630_.add(Component.translatable(p_270217_.location().toLanguageKey("painting", "author")).withStyle(ChatFormatting.GRAY));
                    });
                    p_270630_.add(Component.translatable("painting.dimensions", Mth.positiveCeilDiv(p_270767_.value().getWidth(), 16), Mth.positiveCeilDiv(p_270767_.value().getHeight(), 16)));
                }, () -> p_270630_.add(TOOLTIP_RANDOM_VARIANT));
            } else if (p_270170_.isCreative()) {
                p_270630_.add(TOOLTIP_RANDOM_VARIANT);
            }
        }

    }
}
