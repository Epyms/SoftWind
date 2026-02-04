package ua.zeros.softwind.interfaces;

import net.minecraft.world.item.Item;
import ua.zeros.softwind.entity.renderer.model.FlatItemModel;

public interface IModelManager {
    FlatItemModel sw$getFlatItemModel(Item item);
}
