package ua.zeros.softwind.mixin.minecraft.entity.villager;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.enums.VillagerSkinColorVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;
import ua.zeros.softwind.item.HatItem;
import ua.zeros.softwind.registries.ProfessionVisualsType;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

// Додає варіант текстури з іншим кольором вовни, також передає цей варіант якщо вилікувати цього зомбі селянина
@Mixin(ZombieVillager.class)
public abstract class MixinZombieVillager extends Mob implements VillagerVariant {

    @Shadow
    public abstract VillagerData getVillagerData();

    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<VillagerSkinColorVariant> SKIN_VARIANT = SynchedEntityData.defineId(ZombieVillager.class, ModEntityDataSerializers.VILLAGER_SKIN_VARIANT);
    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<ProfessionVisualsType> PROFESSION_VISUAL = SynchedEntityData.defineId(ZombieVillager.class, ModEntityDataSerializers.VILLAGER_PROFESSION_VISUAL);

    protected MixinZombieVillager(EntityType<? extends Mob> entityType, Level level) { super(entityType, level); }

    @Inject(method = "<init>", at = @At("RETURN"))
    public void constructor(EntityType<? extends ZombieVillager> entityType, Level level, CallbackInfo ci) {
        if (!level.isClientSide()) {
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.getRandomVariant());
            this.getEntityData().set(PROFESSION_VISUAL, ProfessionVisualsType.EMPTY.get());
        }
    }

    @Inject(method = "finishConversion", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/npc/Villager;setVillagerXp(I)V"), locals = LocalCapture.CAPTURE_FAILSOFT)
    private void finishConversion(ServerLevel serverLevel, CallbackInfo ci, Villager villager) {
        if (villager instanceof VillagerVariant variant) {
            variant.sw$setVillagerWoolVariant(this.getEntityData().get(SKIN_VARIANT));
            variant.sw$setVillagerProfessionVisual(this.sw$getVillagerProfessionVisual());
        }
    }

    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    public void finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance difficultyInstance, MobSpawnType mobSpawnType, SpawnGroupData spawnGroupData, CompoundTag compoundTag, CallbackInfoReturnable<SpawnGroupData> cir) {
        VillagerSkinColorVariant skinColorVariant = compoundTag != null && compoundTag.contains("skin_color_variant") ? VillagerSkinColorVariant.byName(compoundTag.getString("skin_color_variant")) : VillagerSkinColorVariant.getRandomVariant();

        ProfessionVisualsType professionVisualType = null;
        if (compoundTag != null && compoundTag.contains("profession_visual")) {
            professionVisualType = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getValue(ResourceLocation.parse(compoundTag.getString("profession_visual")));
        }

        if (professionVisualType == null) {
            professionVisualType = ProfessionVisualsType.getRandomVisuals(this.getVillagerData().getProfession(), this.random);
        }

        // одягаємо шапочку, якщо вона є у професії селянина, щоб зомбі не горів на сонці
        boolean headSlotEmpty = this.getItemBySlot(EquipmentSlot.HEAD).isEmpty();
        if (headSlotEmpty && professionVisualType.haveHat) {
            this.setItemSlot(EquipmentSlot.HEAD, HatItem.getHatStack(professionVisualType));
            this.setDropChance(EquipmentSlot.HEAD, 0.05F);
        }

        this.getEntityData().set(SKIN_VARIANT, skinColorVariant);
        this.getEntityData().set(PROFESSION_VISUAL, professionVisualType);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SKIN_VARIANT, VillagerSkinColorVariant.WHITE);
        this.entityData.define(PROFESSION_VISUAL, ProfessionVisualsType.EMPTY.get());
    }


    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putString("skin_color_variant", this.getEntityData().get(SKIN_VARIANT).toString());

        ResourceLocation professionVisualId = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getKey(this.getEntityData().get(PROFESSION_VISUAL));
        if (professionVisualId != null) {
            compoundTag.putString("profession_visual", professionVisualId.toString());
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("skin_color_variant"))
            this.getEntityData().set(SKIN_VARIANT, VillagerSkinColorVariant.byName(compoundTag.getString("skin_color_variant")));

        if (compoundTag.contains("profession_visual")) {
            ProfessionVisualsType visuals = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getValue(ResourceLocation.parse(compoundTag.getString("profession_visual")));
            if (visuals != null) this.getEntityData().set(PROFESSION_VISUAL, visuals);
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
        // Перевірка та заміна шапочки коли змінюється варіант текстури професії
        ItemStack hatStack = ((ZombieVillager) (Object)this).getItemBySlot(EquipmentSlot.HEAD);
        if (visuals.haveHat && (hatStack.isEmpty() || hatStack.getItem() instanceof HatItem)) {
            this.setItemSlot(EquipmentSlot.HEAD, HatItem.getHatStack(visuals));
        }

        this.getEntityData().set(PROFESSION_VISUAL, visuals);
    }
}
