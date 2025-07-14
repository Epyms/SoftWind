package ua.zeros.softwind.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

///  Палиця для розробки
///  - shift + ПКМ змінює відображення спрайта білборда
///  - ПКМ по root блоку дерева, встановлює паличці дерево для висаджування, при обраному дереві ПКМ по блоку миттєво вирощує обране дерево
///  - ПКМ по іншім білбордам змінює розмір shape для взаємодії з блоком та колізії
///  - ПКМ по BonemealableBlock миттєво вирощує рослину

@ParametersAreNonnullByDefault
public class MagicStick extends PickaxeItem {

    private static final float DAMAGE_BASE = 666.0F - 5F; // - 4 це шкода від рівня інструменту незерит
    private static final float DAMAGE_SPEED = 662.0F;

    public MagicStick(Properties properties) {
        super(Tiers.NETHERITE, (int) DAMAGE_BASE, DAMAGE_SPEED, properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext useOnContext) {
        if (useOnContext.getLevel() instanceof ServerLevel level) {
            BlockPos pos = useOnContext.getClickedPos();
            BlockState state = level.getBlockState(pos);
            Block block = state.getBlock();
            Player player = useOnContext.getPlayer();
            if (player == null) return InteractionResult.PASS;


            ///  Миттєво вирощує рослини
            if (block instanceof BonemealableBlock bonemealableBlock && !state.is(BlockTags.DIRT)) {
                if (state.hasProperty(BlockStateProperties.STAGE)) {
                    state = state.setValue(BlockStateProperties.STAGE, 1);
                }
                level.setBlock(pos, state, 4);
                bonemealableBlock.performBonemeal(level, level.random, pos, state);
                if (!level.isClientSide) {
                    level.levelEvent(1505, pos, 0);
                }
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.SUCCESS;
        }
        return InteractionResult.CONSUME;
    }

    ///  Методи для мультиінструменту  /////////////////////////////////////////////////////////////////////////////////
    @Override public float getDestroySpeed(@NotNull ItemStack itemStack, BlockState state) {
        return state.is(BlockTags.MINEABLE_WITH_AXE) || state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL) || state.is(BlockTags.MINEABLE_WITH_HOE)  ? this.speed : 1.0F;
    }
    @Override public boolean hurtEnemy(ItemStack itemStack, LivingEntity livingEntity, LivingEntity livingEntity1) {
        itemStack.hurtAndBreak(0, livingEntity1, (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }
    @Override public boolean mineBlock(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity) {
        if (!level.isClientSide && blockState.getDestroySpeed(level, blockPos) != 0.0F) {
            itemStack.hurtAndBreak(0, livingEntity, (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        }
        return true;
    }
}
