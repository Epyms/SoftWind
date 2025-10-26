package ua.zeros.softwind.mixin.minecraft.entity.ai;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Змінює час ламання дверей та додає додаткову перевірку на існування дверей, щоб моби не ламали пусті двері
@Mixin(BreakDoorGoal.class)
public abstract class MixinBreakDoorGoal extends DoorInteractGoal {
    @Shadow protected int doorBreakTime;
    @Shadow protected int breakTime;
    @Shadow protected abstract int getDoorBreakTime();
    @Shadow protected abstract boolean isValidDifficulty(Difficulty difficulty);

    public MixinBreakDoorGoal(Mob mob) { super(mob); }

    // Зменшує час ламання дверей залежно від того яка шкода у інструмента в руках
    @Inject(method = "getDoorBreakTime", at = @At("HEAD"), cancellable = true)
    protected void doorBreakTime(CallbackInfoReturnable<Integer> cir) {
        ItemStack mainHandStack = this.mob.getMainHandItem();

        float breakTime = 240;
        if (mainHandStack.getItem() instanceof TieredItem tieredItem) {
            breakTime /= tieredItem.getTier().getAttackDamageBonus();
        }

        cir.setReturnValue(Math.max((int) breakTime, this.doorBreakTime));
    }

    @Override
    public boolean canContinueToUse() {
        boolean stillValid = this.mob.level().getBlockState(this.doorPos).is(BlockTags.WOODEN_DOORS);
        return stillValid && this.breakTime <= this.getDoorBreakTime() && !this.isOpen() && this.doorPos.closerToCenterThan(this.mob.position(), 2.0D) && this.isValidDifficulty(this.mob.level().getDifficulty());
    }
}
