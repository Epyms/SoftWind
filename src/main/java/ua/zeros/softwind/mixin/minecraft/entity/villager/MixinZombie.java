package ua.zeros.softwind.mixin.minecraft.entity.villager;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.interfaces.VillagerVariant;

// Передає варіант кольору вовни селянина зомбі селянину
@Mixin(Zombie.class)
public class MixinZombie {

    @Inject(method = "killedEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/ZombieVillager;setVillagerXp(I)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    public void killedEntity(ServerLevel p_219160_, LivingEntity p_219161_, CallbackInfoReturnable<Boolean> cir, boolean flag, Villager villager, ZombieVillager zombievillager) {
        if (villager instanceof VillagerVariant villagerWoolVariant && zombievillager instanceof VillagerVariant zombieWoolVariant) {
            zombieWoolVariant.softwind$setVillagerWoolVariant(villagerWoolVariant.softwind$getVillagerWoolVariant());
            zombieWoolVariant.softwind$setVillagerProfessionVariant(villagerWoolVariant.softwind$getVillagerProfessionVariant());
        }
    }
}
