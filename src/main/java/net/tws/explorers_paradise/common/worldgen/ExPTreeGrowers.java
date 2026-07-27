package net.tws.explorers_paradise.common.worldgen;

import net.minecraft.world.level.block.grower.TreeGrower;
import net.tws.explorers_paradise.ExplorersParadise;

import java.util.Optional;

public class ExPTreeGrowers {

    public static final TreeGrower BROWN_SPRUCE = new TreeGrower(ExplorersParadise.MODID + ":brown_spruce", Optional.empty(), Optional.of(ExPConfiguredFeatures.BROWN_SPRUCE_KEY), Optional.empty());
    public static final TreeGrower YELLOW_BIRCH = new TreeGrower(ExplorersParadise.MODID + ":yellow_birch", Optional.empty(), Optional.of(ExPConfiguredFeatures.YELLOW_BIRCH_KEY), Optional.empty());
}
