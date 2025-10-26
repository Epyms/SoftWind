package ua.zeros.softwind.mixin.minecraft.entity.villager;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.enums.VillagerProfessionVariant;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

// Додає варіант текстури з іншим кольором вовни
@Mixin(Villager.class)
public abstract class MixinVillager extends Entity implements VillagerVariant {

    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<VillagerSkinColorVariant> SKIN_VARIANT = SynchedEntityData.defineId(Villager.class, ModEntityDataSerializers.VILLAGER_SKIN_VARIANT);
    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<VillagerProfessionVariant> PROFESSION_VARIANT = SynchedEntityData.defineId(Villager.class, ModEntityDataSerializers.VILLAGER_PROFESSION_VARIANT);

    public MixinVillager(EntityType<?> entityType, Level level) { super(entityType, level); }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/npc/VillagerType;)V", at = @At("RETURN"))
    public void constructor(EntityType<? extends Villager>  entityType, Level level, VillagerType villagerType, CallbackInfo ci) {
        if (!level.isClientSide()) {
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.getRandomVariant());
            this.getEntityData().set(PROFESSION_VARIANT, VillagerProfessionVariant.getRandomVariant());
        }
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SKIN_VARIANT, VillagerSkinColorVariant.WHITE);
        this.entityData.define(PROFESSION_VARIANT, VillagerProfessionVariant.VARIANT_1);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putString("skin_color_variant", this.getEntityData().get(SKIN_VARIANT).toString());
        compoundTag.putString("profession_variant", this.getEntityData().get(PROFESSION_VARIANT).toString());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("skin_color_variant"))
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.byName(compoundTag.getString("skin_color_variant")));

        if (compoundTag.contains("profession_variant"))
            this.getEntityData().set(PROFESSION_VARIANT, VillagerProfessionVariant.byName(compoundTag.getString("profession_variant")));
    }

    @Unique @Override
    public void softwind$setVillagerWoolVariant(VillagerSkinColorVariant variant) {
        this.getEntityData().set(SKIN_VARIANT, variant);
    }

    @Unique @Override
    public VillagerSkinColorVariant softwind$getVillagerWoolVariant() {
        return this.getEntityData().get(SKIN_VARIANT);
    }

    @Unique @Override
    public VillagerProfessionVariant softwind$getVillagerProfessionVariant() {
        return this.getEntityData().get(PROFESSION_VARIANT);
    }

    @Unique @Override
    public void softwind$setVillagerProfessionVariant(VillagerProfessionVariant variant) {
        this.getEntityData().set(PROFESSION_VARIANT, variant);
    }
}
