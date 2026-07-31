package net.tws.explorers_paradise.common.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.tws.explorers_paradise.ExplorersParadise;
import net.tws.explorers_paradise.common.ExPBlocks;

import java.util.List;
import java.util.OptionalInt;

public class ExPConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> BROWN_SPRUCE_KEY = registerKey("brown_spruce");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_BIRCH_KEY = registerKey("yellow_birch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_BIRCH_BEES_KEY = registerKey("yellow_birch_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_OAK_KEY = registerKey("orange_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_OAK_BEES_KEY = registerKey("orange_oak_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_ORANGE_OAK_KEY = registerKey("fancy_orange_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_ORANGE_OAK_BEES_KEY = registerKey("fancy_orange_oak_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_OAK_KEY = registerKey("red_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_OAK_BEES_KEY = registerKey("red_oak_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_RED_OAK_KEY = registerKey("fancy_red_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_RED_OAK_BEES_KEY = registerKey("fancy_red_oak_bees");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        register(context, BROWN_SPRUCE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.SPRUCE_LOG.defaultBlockState()), new StraightTrunkPlacer(5, 2, 1), BlockStateProvider.simple(ExPBlocks.BROWN_SPRUCE_LEAVES.get()), new SpruceFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3), ConstantInt.of(2)), new TwoLayersFeatureSize(2, 0, 2)).build());
        register(context, YELLOW_BIRCH_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.BIRCH_LOG.defaultBlockState()), new StraightTrunkPlacer(5, 2, 0), BlockStateProvider.simple(ExPBlocks.YELLOW_BIRCH_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).build());
        register(context, YELLOW_BIRCH_BEES_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.BIRCH_LOG.defaultBlockState()), new StraightTrunkPlacer(5, 2, 0), BlockStateProvider.simple(ExPBlocks.YELLOW_BIRCH_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).decorators(List.of(new BeehiveDecorator(0.002f))).build());
        register(context, ORANGE_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(ExPBlocks.ORANGE_OAK_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).build());
        register(context, ORANGE_OAK_BEES_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(ExPBlocks.ORANGE_OAK_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).decorators(List.of(new BeehiveDecorator(0.002f))).build());
        register(context, FANCY_ORANGE_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(ExPBlocks.ORANGE_OAK_LEAVES.get()), new FancyFoliagePlacer(ConstantInt.of(4), ConstantInt.of(4), 2), new TwoLayersFeatureSize(0, 0, 4, OptionalInt.of(0))).build());
        register(context, FANCY_ORANGE_OAK_BEES_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(ExPBlocks.ORANGE_OAK_LEAVES.get()), new FancyFoliagePlacer(ConstantInt.of(4), ConstantInt.of(4), 2), new TwoLayersFeatureSize(0, 0, 4, OptionalInt.of(0))).decorators(List.of(new BeehiveDecorator(0.002f))).build());
        register(context, RED_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(ExPBlocks.RED_OAK_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).build());
        register(context, RED_OAK_BEES_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(ExPBlocks.RED_OAK_LEAVES.get()), new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 0, 1)).decorators(List.of(new BeehiveDecorator(0.002f))).build());
        register(context, FANCY_RED_OAK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(ExPBlocks.RED_OAK_LEAVES.get()), new FancyFoliagePlacer(ConstantInt.of(4), ConstantInt.of(4), 2), new TwoLayersFeatureSize(0, 0, 4, OptionalInt.of(0))).build());
        register(context, FANCY_RED_OAK_BEES_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.simple(ExPBlocks.RED_OAK_LEAVES.get()), new FancyFoliagePlacer(ConstantInt.of(4), ConstantInt.of(4), 2), new TwoLayersFeatureSize(0, 0, 4, OptionalInt.of(0))).decorators(List.of(new BeehiveDecorator(0.002f))).build());

    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(ExplorersParadise.MODID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
