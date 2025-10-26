package ua.zeros.softwind.utils;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.*;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;

public class FixItemModel {
    public static List<BlockElement> createSideElements(SpriteContents spriteContents, String name, int p_111664_) {
        float f = (float)spriteContents.width();
        float f1 = (float)spriteContents.height();
        List<BlockElement> list = Lists.newArrayList();

        for(FixItemModel.Span itemmodelgenerator$span : getSpans(spriteContents)) {
            float f2 = 0.0F;
            float f3 = 0.0F;
            float f4 = 0.0F;
            float f5 = 0.0F;
            float f6 = 0.0F;
            float f7 = 0.0F;
            float f8 = 0.0F;
            float f9 = 0.0F;
            float f10 = 16.0F / f;
            float f11 = 16.0F / f1;
            float f12 = (float)itemmodelgenerator$span.getMin();
            float f13 = (float)itemmodelgenerator$span.getMax();
            float f14 = (float)itemmodelgenerator$span.getAnchor();
            FixItemModel.SpanFacing itemmodelgenerator$spanfacing = itemmodelgenerator$span.getFacing();
            switch (itemmodelgenerator$spanfacing) {
                case UP:
                    f6 = f12;
                    f2 = f12;
                    f4 = f7 = f13 + 1.0F;
                    f8 = f14;
                    f3 = f14;
                    f5 = f14;
                    f9 = f14 + 1.0F;
                    break;
                case DOWN:
                    f8 = f14;
                    f9 = f14 + 1.0F;
                    f6 = f12;
                    f2 = f12;
                    f4 = f7 = f13 + 1.0F;
                    f3 = f14 + 1.0F;
                    f5 = f14 + 1.0F;
                    break;
                case LEFT:
                    f6 = f14;
                    f2 = f14;
                    f4 = f14;
                    f7 = f14 + 1.0F;
                    f9 = f12;
                    f3 = f12;
                    f5 = f8 = f13 + 1.0F;
                    break;
                case RIGHT:
                    f6 = f14;
                    f7 = f14 + 1.0F;
                    f2 = f14 + 1.0F;
                    f4 = f14 + 1.0F;
                    f9 = f12;
                    f3 = f12;
                    f5 = f8 = f13 + 1.0F;
            }

            f2 *= f10;
            f4 *= f10;
            f3 *= f11;
            f5 *= f11;
            f3 = 16.0F - f3;
            f5 = 16.0F - f5;
            f6 *= f10;
            f7 *= f10;
            f8 *= f11;
            f9 *= f11;
            Map<Direction, BlockElementFace> map = Maps.newHashMap();
            map.put(itemmodelgenerator$spanfacing.getDirection(), new BlockElementFace(null, p_111664_, name, new BlockFaceUV(new float[]{f6, f8, f7, f9}, 0)));
            switch (itemmodelgenerator$spanfacing) {
                case UP:
                    list.add(new BlockElement(new Vector3f(f2 - 0.002F, f3 - 0.0002F, 7.498F), new Vector3f(f4 + 0.002F, f3 - 0.0002F, 8.502F), map, null, true));
                    break;
                case DOWN:
                    list.add(new BlockElement(new Vector3f(f2 - 0.002F, f5 + 0.0002F, 7.498F), new Vector3f(f4 + 0.002F, f5 + 0.0002F, 8.502F), map, null, true));
                    break;
                case LEFT:
                    list.add(new BlockElement(new Vector3f(f2 - 0.0002F, f3 + 0.002F, 7.498F), new Vector3f(f2 - 0.002F, f5 - 0.002F, 8.502F), map, null, true));
                    break;
                case RIGHT:
                    list.add(new BlockElement(new Vector3f(f4 + 0.0002F, f3 + 0.002F, 7.498F), new Vector3f(f4 + 0.0002F, f5 - 0.002F, 8.502F), map, null, true));
            }
        }

        return list;
    }


    private static List<FixItemModel.Span> getSpans(SpriteContents spriteContents) {
        int i = spriteContents.width();
        int j = spriteContents.height();
        List<FixItemModel.Span> list = Lists.newArrayList();
        spriteContents.getUniqueFrames().forEach((p_173444_) -> {
            for(int k = 0; k < j; ++k) {
                for(int l = 0; l < i; ++l) {
                    boolean flag = !isTransparent(spriteContents, p_173444_, l, k, i, j);
                    checkTransition(FixItemModel.SpanFacing.UP, list, spriteContents, p_173444_, l, k, i, j, flag);
                    checkTransition(FixItemModel.SpanFacing.DOWN, list, spriteContents, p_173444_, l, k, i, j, flag);
                    checkTransition(FixItemModel.SpanFacing.LEFT, list, spriteContents, p_173444_, l, k, i, j, flag);
                    checkTransition(FixItemModel.SpanFacing.RIGHT, list, spriteContents, p_173444_, l, k, i, j, flag);
                }
            }

        });
        return list;
    }

    private static void checkTransition(FixItemModel.SpanFacing spanFacing, List<FixItemModel.Span> spanList, SpriteContents spriteContents, int p_250616_, int p_251416_, int p_249664_, int p_250174_, int p_250897_, boolean p_248773_) {
        boolean flag = isTransparent(spriteContents, p_250616_, p_251416_ + spanFacing.getXOffset(), p_249664_ + spanFacing.getYOffset(), p_250174_, p_250897_) && p_248773_;
        if (flag) {
            createOrExpandSpan(spanList, spanFacing, p_251416_, p_249664_);
        }

    }

    private static boolean isTransparent(SpriteContents spriteContents, int p_250692_, int p_251914_, int p_252343_, int p_250258_, int p_248997_) {
//        return p_251914_ >= 0 && p_252343_ >= 0 && p_251914_ < p_250258_ && p_252343_ < p_248997_ ? spriteContents.isTransparent(p_250692_, p_251914_, p_252343_) : true;
        return p_251914_ < 0 || p_252343_ < 0 || p_251914_ >= p_250258_ || p_252343_ >= p_248997_ || spriteContents.isTransparent(p_250692_, p_251914_, p_252343_);
    }

    private static void createOrExpandSpan(List<FixItemModel.Span> spanList, FixItemModel.SpanFacing spanFacing, int p_111668_, int p_111669_) {
        FixItemModel.Span itemmodelgenerator$span = null;

        for(FixItemModel.Span itemmodelgenerator$span1 : spanList) {
            if (itemmodelgenerator$span1.getFacing() == spanFacing) {
                int i = spanFacing.isHorizontal() ? p_111669_ : p_111668_;
                if (itemmodelgenerator$span1.getAnchor() == i) {
                    itemmodelgenerator$span = itemmodelgenerator$span1;
                    break;
                }
            }
        }

        int j = spanFacing.isHorizontal() ? p_111669_ : p_111668_;
        int k = spanFacing.isHorizontal() ? p_111668_ : p_111669_;
        if (itemmodelgenerator$span == null) {
            spanList.add(new FixItemModel.Span(spanFacing, k, j));
        } else {
            itemmodelgenerator$span.expand(k);
        }

    }

    @OnlyIn(Dist.CLIENT)
    public static class Span {
        private final FixItemModel.SpanFacing facing;
        private int min;
        private int max;
        private final int anchor;

        public Span(FixItemModel.SpanFacing spanFacing, int min, int anchor) {
            this.facing = spanFacing;
            this.min = min;
            this.max = min;
            this.anchor = anchor;
        }

        public void expand(int p_111685_) {
            if (p_111685_ < this.min) {
                this.min = p_111685_;
            } else if (p_111685_ > this.max) {
                this.max = p_111685_;
            }

        }

        public FixItemModel.SpanFacing getFacing() {
            return this.facing;
        }

        public int getMin() {
            return this.min;
        }

        public int getMax() {
            return this.max;
        }

        public int getAnchor() {
            return this.anchor;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public enum SpanFacing {
        UP(Direction.UP, 0, -1),
        DOWN(Direction.DOWN, 0, 1),
        LEFT(Direction.EAST, -1, 0),
        RIGHT(Direction.WEST, 1, 0);

        private final Direction direction;
        private final int xOffset;
        private final int yOffset;

        SpanFacing(Direction direction, int xOffset, int yOffset) {
            this.direction = direction;
            this.xOffset = xOffset;
            this.yOffset = yOffset;
        }

        public Direction getDirection() {
            return this.direction;
        }

        public int getXOffset() {
            return this.xOffset;
        }

        public int getYOffset() {
            return this.yOffset;
        }

        boolean isHorizontal() {
            return this == DOWN || this == UP;
        }
    }

}
