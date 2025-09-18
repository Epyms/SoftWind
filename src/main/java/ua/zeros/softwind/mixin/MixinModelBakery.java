package ua.zeros.softwind.mixin;

import com.google.common.collect.ImmutableMap;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.entity.ModModelBakery;

import java.util.HashMap;
import java.util.Map;

// Для додавання фейкових моделей до ванільного списку, щоб мати модель для рамки не маючи справжнього блоку
@SuppressWarnings("unused")
@Mixin(ModelBakery.class)
public class MixinModelBakery {

    @Shadow
    @Final
    private static StateDefinition<Block, BlockState> ITEM_FRAME_FAKE_DEFINITION;

    @Shadow
    private static final Map<ResourceLocation, StateDefinition<Block, BlockState>> STATIC_DEFINITIONS = softwind$getStaticDefinitions();

    @Unique
    private static Map<ResourceLocation, StateDefinition<Block, BlockState>> softwind$getStaticDefinitions() {
        Map<ResourceLocation, StateDefinition<Block, BlockState>> map = new HashMap<>();
        // Додавання ванільних моделей
        map.put(ResourceLocation.withDefaultNamespace("item_frame"), ITEM_FRAME_FAKE_DEFINITION);
        map.put(ResourceLocation.withDefaultNamespace("glow_item_frame"), ITEM_FRAME_FAKE_DEFINITION);

        // Додавання модових моделей
        ModModelBakery.STATIC_DEFINITIONS.forEach(resourceLocation -> map.put(resourceLocation, ITEM_FRAME_FAKE_DEFINITION));

        return ImmutableMap.copyOf(map);
    }
}
