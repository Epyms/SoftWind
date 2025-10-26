package ua.zeros.softwind.server.sync;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@SuppressWarnings("deprecation")
public record CarriedEntity(EntityType<? extends Entity> entityType, CompoundTag entityNbt, UUID entityUUID) {

    public static CarriedEntity create(EntityType<? extends Entity> entityType, CompoundTag entityNbt, UUID entityUUID) {
        return new CarriedEntity(entityType, entityNbt, entityUUID);
    }

    public static void write(@NotNull FriendlyByteBuf buf, CarriedEntity carriedEntity) {
        buf.writeInt(BuiltInRegistries.ENTITY_TYPE.getId(carriedEntity.entityType));
        buf.writeNbt(carriedEntity.entityNbt);
        buf.writeUUID(carriedEntity.entityUUID);
    }

    public static @NotNull CarriedEntity read(FriendlyByteBuf buf) {
        return new CarriedEntity(BuiltInRegistries.ENTITY_TYPE.byId(buf.readInt()), buf.readNbt(), buf.readUUID());
    }
}
