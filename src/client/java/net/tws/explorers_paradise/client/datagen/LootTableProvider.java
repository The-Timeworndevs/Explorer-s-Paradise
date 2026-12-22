package net.tws.explorers_paradise.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

import static net.tws.explorers_paradise.client.datagen.LootTables.*;
import static net.tws.explorers_paradise.common.init.ExPaBlocks.*;

public class LootTableProvider extends FabricBlockLootSubProvider {
    public LootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        for (Block block : DROPS_SELF) {
            dropSelf(block);
        }

        for (Block block : SLABS) {
            add(block, createSlabItemTable(block));
        }

        createDoorTable(PINE_DOOR);
    }
}
