package ua.zeros.softwind.entity.renderer.model;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.client.renderer.block.model.*;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@SuppressWarnings("deprecation")
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class FlatItemModel implements BakedModel {
    private final TextureAtlasSprite textureAtlasSprite;

    public FlatItemModel(BakedModel model) {
        this.textureAtlasSprite = model.getParticleIcon();
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState blockState, @Nullable Direction direction, RandomSource randomSource) {
        FaceBakery bakery = new FaceBakery();
        BlockElementFace face = new BlockElementFace(Direction.NORTH, 0, "", new BlockFaceUV(new float[]{16, 0, 0, 16}, 0));

        BakedQuad bakedQuad = bakery.bakeQuad(
                new Vector3f(4, 4, 7.9F),
                new Vector3f(12, 12, 7.9F),
                face,
                this.getParticleIcon(),
                Direction.NORTH,
                BlockModelRotation.X0_Y0,
                null,
                true,
                this.getParticleIcon().atlasLocation()
        );

        BlockElementFace face2 = new BlockElementFace(Direction.NORTH.getOpposite(), 0, "", new BlockFaceUV(new float[]{0, 0, 16, 16}, 0));
        BakedQuad bakedQuad2 = bakery.bakeQuad(
                new Vector3f(4, 4, 8.1F),
                new Vector3f(12, 12, 8.1F),
                face2,
                this.getParticleIcon(),
                Direction.NORTH.getOpposite(),
                BlockModelRotation.X0_Y0,
                null,
                true,
                this.getParticleIcon().atlasLocation()
        );

        return List.of(bakedQuad, bakedQuad2);
    }

    @Override
    public boolean useAmbientOcclusion() {
        return false;
    }

    @Override
    public boolean isGui3d() {
        return false;
    }

    @Override
    public boolean usesBlockLight() {
        return false;
    }

    @Override
    public boolean isCustomRenderer() {
        return false;
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return this.textureAtlasSprite;
    }

    @Override
    public ItemOverrides getOverrides() {
        return ItemOverrides.EMPTY;
    }
}
