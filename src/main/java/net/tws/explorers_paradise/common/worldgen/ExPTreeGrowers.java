package net.tws.explorers_paradise.common.worldgen;

import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.tws.explorers_paradise.ExplorersParadise;

import java.util.Optional;

public class ExPTreeGrowers {

    public static final TreeGrower BROWN_SPRUCE = new TreeGrower(ExplorersParadise.MODID + ":brown_spruce", Optional.empty(), Optional.of(ExPConfiguredFeatures.BROWN_SPRUCE_KEY), Optional.empty());
    public static final TreeGrower YELLOW_BIRCH = new TreeGrower(ExplorersParadise.MODID + ":yellow_birch", Optional.empty(), Optional.of(ExPConfiguredFeatures.YELLOW_BIRCH_KEY), Optional.of(ExPConfiguredFeatures.YELLOW_BIRCH_BEES_KEY));
    public static final TreeGrower ORANGE_OAK = new TreeGrower(ExplorersParadise.MODID + ":orange_oak", 0.1F, Optional.empty(), Optional.empty(), Optional.of(ExPConfiguredFeatures.ORANGE_OAK_KEY), Optional.of(ExPConfiguredFeatures.FANCY_ORANGE_OAK_KEY), Optional.of(ExPConfiguredFeatures.ORANGE_OAK_BEES_KEY), Optional.of(ExPConfiguredFeatures.FANCY_ORANGE_OAK_BEES_KEY));
    public static final TreeGrower RED_OAK = new TreeGrower(ExplorersParadise.MODID + ":red_oak", 0.1F, Optional.empty(), Optional.empty(), Optional.of(ExPConfiguredFeatures.RED_OAK_KEY), Optional.of(ExPConfiguredFeatures.FANCY_RED_OAK_KEY), Optional.of(ExPConfiguredFeatures.RED_OAK_BEES_KEY), Optional.of(ExPConfiguredFeatures.FANCY_RED_OAK_BEES_KEY));

}
