package ua.zeros.softwind.data.worldgen.features.treedecorators;

import com.mojang.datafixers.Products;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.worldgen.features.SwTreeDecoratorType;

// Кастомний декоратор дерева ліанами, у якому можна вказати блок ліан якиму відбувається декорування
@SuppressWarnings({"deprecation", "CodeBlock2Expr"})
public class CustomLeaveVineDecorator extends TreeDecorator {
    public static final Codec<CustomLeaveVineDecorator> CODEC = RecordCodecBuilder.create((instance) -> resourceLoaderParts(instance).apply(instance, CustomLeaveVineDecorator::new) );

    protected static <P extends CustomLeaveVineDecorator> Products.P2<RecordCodecBuilder.Mu<P>, Float, Block> resourceLoaderParts(RecordCodecBuilder.Instance<P> pInstance) {
        return pInstance.group(
                Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter((instance) -> instance.probability),
                Codec.STRING.fieldOf("block").xmap((blockID) -> {
                    return BuiltInRegistries.BLOCK.get(ResourceLocation.parse(blockID));
                }, (vineBlock) -> {
                    return BuiltInRegistries.BLOCK.getKey(vineBlock).toString();
                }).forGetter((instance) -> instance.vineBlock)
        );
    }

    public final float probability;
    public final Block vineBlock;

    public CustomLeaveVineDecorator(float probability, Block vineBlock) {
        this.probability = probability;
        this.vineBlock = vineBlock;
    }

    protected @NotNull TreeDecoratorType<?> type() { return SwTreeDecoratorType.CUSTOM_VINE_DECORATOR.get(); }

    @Override
    public void place(TreeDecorator.Context context) {
        RandomSource randomsource = context.random();
        context.leaves().forEach((p_226035_) -> {
            if (randomsource.nextFloat() < this.probability) {
                BlockPos blockpos = p_226035_.west();
                if (context.isAir(blockpos)) {
                    addHangingVine(blockpos, VineBlock.EAST, this.vineBlock, context);
                }
            }

            if (randomsource.nextFloat() < this.probability) {
                BlockPos blockpos1 = p_226035_.east();
                if (context.isAir(blockpos1)) {
                    addHangingVine(blockpos1, VineBlock.WEST, this.vineBlock, context);
                }
            }

            if (randomsource.nextFloat() < this.probability) {
                BlockPos blockpos2 = p_226035_.north();
                if (context.isAir(blockpos2)) {
                    addHangingVine(blockpos2, VineBlock.SOUTH, this.vineBlock, context);
                }
            }

            if (randomsource.nextFloat() < this.probability) {
                BlockPos blockpos3 = p_226035_.south();
                if (context.isAir(blockpos3)) {
                    addHangingVine(blockpos3, VineBlock.NORTH, this.vineBlock, context);
                }
            }

        });
    }

    private static void addHangingVine(BlockPos blockPos, BooleanProperty booleanProperty, Block vineBlock, TreeDecorator.Context context) {
        context.setBlock(blockPos, vineBlock.defaultBlockState().setValue(booleanProperty, true));

        int i = 4;

        for(BlockPos blockpos = blockPos.below(); context.isAir(blockpos) && i > 0; --i) {
            context.setBlock(blockpos, vineBlock.defaultBlockState().setValue(booleanProperty, true));
            blockpos = blockpos.below();
        }
    }
}
