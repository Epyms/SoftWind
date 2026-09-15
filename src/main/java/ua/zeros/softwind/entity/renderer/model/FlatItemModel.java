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
import java.util.*;

/// Створює пласкі моделі для предметів на основі простих ванільних
@SuppressWarnings("deprecation")
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class FlatItemModel implements BakedModel {
    private final TextureAtlasSprite textureAtlasSprite;
    private final ItemOverrides bakedModelOverrides;
    private final List<SpriteData> sprites;
    private List<BakedQuad> bakedQuads;

    record SpriteData(TextureAtlasSprite textureAtlasSprite, int tintIndex) {}

    public FlatItemModel(BakedModel model) {
        this.sprites = this.getAllTextureAtlasSpriteList(model);
        this.textureAtlasSprite = model.getParticleIcon();
        this.bakedModelOverrides = new FlatItemOverrides(model.getOverrides());
    }

    private List<SpriteData> getAllTextureAtlasSpriteList(BakedModel model) {
        List<SpriteData> spritesDataList = new ArrayList<>();
        Set<TextureAtlasSprite> set = new HashSet<>();

        for (BakedQuad quad : model.getQuads(null, null, RandomSource.create())) {
            TextureAtlasSprite sprite = quad.getSprite();
            if (!set.contains(sprite)) {
                spritesDataList.add(new SpriteData(sprite, quad.getTintIndex()));
                set.add(sprite);
            }
        }

        return spritesDataList;
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState blockState, @Nullable Direction direction, RandomSource randomSource) {
        // Відмальовувати тільки коли напрям null, бо інакше площина буде накладатися для кожного напряму
        // так працює ванільний рендер minecraft, він у циклі отримує getQuads для кожного можливого напряму
        // через що відбувалося накладання площин одна на одну
        if (direction != null) return Collections.emptyList();
        if (this.bakedQuads != null) return this.bakedQuads;

        FaceBakery bakery = new FaceBakery();

        List<BakedQuad> quads = new ArrayList<>(this.sprites.size() * 2);

        for (int i = 0, j = 0; i < this.sprites.size(); i++, j += 2) {
            SpriteData sprite = this.sprites.get(i);

            // задня сторона
            BlockElementFace face = new BlockElementFace(Direction.NORTH, sprite.tintIndex, "", new BlockFaceUV(new float[]{16, 0, 0, 16}, 0));
            BakedQuad bakedQuad = bakery.bakeQuad(
                    new Vector3f(4, 4, 7.99F - 0.01F * i),
                    new Vector3f(12, 12, 7.9F),
                    face,
                    sprite.textureAtlasSprite,
                    Direction.NORTH,
                    BlockModelRotation.X0_Y0,
                    null,
                    true,
                    sprite.textureAtlasSprite.atlasLocation()
            );

            // передня сторона
            BlockElementFace face2 = new BlockElementFace(Direction.NORTH.getOpposite(), sprite.tintIndex, "", new BlockFaceUV(new float[]{0, 0, 16, 16}, 0));
            BakedQuad bakedQuad2 = bakery.bakeQuad(
                    new Vector3f(4, 4, 8.01F + 0.01F * i),
                    new Vector3f(12, 12, 8.1F),
                    face2,
                    sprite.textureAtlasSprite,
                    Direction.NORTH.getOpposite(),
                    BlockModelRotation.X0_Y0,
                    null,
                    true,
                    sprite.textureAtlasSprite.atlasLocation()
            );

            quads.add(j, bakedQuad);
            quads.add(j + 1, bakedQuad2);
        }

        this.bakedQuads = quads;
        return quads;
    }

//    @Override
//    public List<RenderType> getRenderTypes(ItemStack itemStack, boolean fabulous) {
////        return List.of(RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS));
//        return List.of(RenderType.solid());
//    }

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
        return this.bakedModelOverrides;
    }
}
