package ua.zeros.softwind.interfaces;

import net.minecraft.world.entity.LivingEntity;
import ua.zeros.softwind.server.sync.CarriedEntity;

import java.util.Optional;

public interface IEnderMan {
    void softwind$setCarriedEntity(LivingEntity livingEntity);
    Optional<CarriedEntity> softwind$getCarriedEntity();
}
