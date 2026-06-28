package ua.zeros.softwind.server.levelgen.pools;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.LegacySinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class LimitedPoolElement extends LegacySinglePoolElement {
    public static final Codec<LimitedPoolElement> CODEC = RecordCodecBuilder.create((instance) -> {
        return instance.group(
                templateCodec(),
                processorsCodec(),
                projectionCodec(),
                Codec.intRange(0, 100).fieldOf("place_limit").forGetter(LimitedPoolElement::getPlaceLimit),
                Codec.intRange(0, 10).optionalFieldOf("depth_multiplier", 1).forGetter(LimitedPoolElement::getPlaceLimit)
        ).apply(instance, LimitedPoolElement::new);
    });

    private final int placeLimit;
    private final int placeDepthLimitMultiplier;

    protected LimitedPoolElement(Either<ResourceLocation, StructureTemplate> structureTemplateEither, Holder<StructureProcessorList> listHolder, StructureTemplatePool.Projection projection, int placeLimit, int placeDepthLimitMultiplier) {
        super(structureTemplateEither, listHolder, projection);
        this.placeDepthLimitMultiplier = placeDepthLimitMultiplier;
        this.placeLimit = placeLimit;
    }

    public int getPlaceLimit() {
        return this.placeLimit;
    }

    public int getPlaceDepthLimitMultiplier() {
        return this.placeDepthLimitMultiplier;
    }

    public ResourceLocation getLocation() {
        return this.template.orThrow();
    }
}
