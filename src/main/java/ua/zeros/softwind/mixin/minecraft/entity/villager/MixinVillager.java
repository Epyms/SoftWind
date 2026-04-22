package ua.zeros.softwind.mixin.minecraft.entity.villager;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;
import ua.zeros.softwind.registries.ProfessionVisualsType;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

// Додає варіант текстури з іншим кольором вовни та варіантами текстури професії
@Mixin(Villager.class)
public abstract class MixinVillager extends Entity implements VillagerVariant {

    @Shadow
    public abstract VillagerData getVillagerData();

    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<VillagerSkinColorVariant> SKIN_VARIANT = SynchedEntityData.defineId(Villager.class, ModEntityDataSerializers.VILLAGER_SKIN_VARIANT);
    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<ProfessionVisualsType> PROFESSION_VISUAL = SynchedEntityData.defineId(Villager.class, ModEntityDataSerializers.VILLAGER_PROFESSION_VISUAL);

    public MixinVillager(EntityType<?> entityType, Level level) { super(entityType, level); }

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/npc/VillagerType;)V", at = @At("RETURN"))
    public void constructor(EntityType<? extends Villager>  entityType, Level level, VillagerType villagerType, CallbackInfo ci) {
        if (!level.isClientSide()) {
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.getRandomVariant());
            this.getEntityData().set(PROFESSION_VISUAL, ProfessionVisualsType.EMPTY.get());
        }
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SKIN_VARIANT, VillagerSkinColorVariant.WHITE);
        this.entityData.define(PROFESSION_VISUAL, ProfessionVisualsType.EMPTY.get());
    }

    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putString("skin_color_variant", this.getEntityData().get(SKIN_VARIANT).toString());

        ResourceLocation professionVisualId = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getKey(this.getEntityData().get(PROFESSION_VISUAL));
        if (professionVisualId != null) compoundTag.putString("profession_visual", professionVisualId.toString());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("skin_color_variant"))
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.byName(compoundTag.getString("skin_color_variant")));

        if (compoundTag.contains("profession_visual")) {
            ProfessionVisualsType visuals = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getValue(ResourceLocation.parse(compoundTag.getString("profession_visual")));
            if (visuals != null) this.getEntityData().set(PROFESSION_VISUAL, visuals);
        }
    }

    // Додає створення випадкового візуального вигляду для професії селянина, якщо це нова професія
    @Inject(method = "setVillagerData", at = @At("HEAD"))
    public void setVillagerData(VillagerData villagerdata, CallbackInfo ci) {
        VillagerProfession villagerProfession = villagerdata.getProfession();
        if (this.getVillagerData().getProfession() != villagerProfession || this.sw$getVillagerProfessionVisual() == ProfessionVisualsType.EMPTY.get()) {
            this.sw$setVillagerProfessionVisual(ProfessionVisualsType.getRandomVisuals(villagerProfession, ((Villager)(Object)this).getRandom()));
        }
    }

    @Unique @Override
    public void sw$setVillagerWoolVariant(VillagerSkinColorVariant variant) {
        this.getEntityData().set(SKIN_VARIANT, variant);
    }

    @Unique @Override
    public VillagerSkinColorVariant sw$getVillagerWoolVariant() {
        return this.getEntityData().get(SKIN_VARIANT);
    }

    @Unique @Override
    public ProfessionVisualsType sw$getVillagerProfessionVisual() {
        return this.getEntityData().get(PROFESSION_VISUAL);
    }

    @Unique @Override
    public void sw$setVillagerProfessionVisual(ProfessionVisualsType visuals) {
        this.getEntityData().set(PROFESSION_VISUAL, visuals);
    }
}
