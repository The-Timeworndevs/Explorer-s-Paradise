package net.tws.explorers_paradise.client.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.minecraft.client.data.models.model.TextureMapping.top;
import static net.minecraft.client.data.models.model.TexturedModel.createDefault;
import static net.tws.explorers_paradise.client.datagen.Models.*;
import static net.tws.explorers_paradise.common.init.ExPaBlocks.*;
import static net.tws.explorers_paradise.common.init.ExPaItems.*;

public class ModelProvider extends FabricModelProvider {
    public ModelProvider(FabricPackOutput output) {
        super(output);
    }

    public static TextureMapping column(final Block block) {
        return (new TextureMapping()).put(TextureSlot.SIDE, getBlockTexture(block)).put(TextureSlot.END, getBlockTexture(block, "_top"));
    }

    private static void generatePillarBlockStates(@NonNull BlockModelGenerators blockModelGenerators) {
        final TexturedModel.Provider COLUMN = createDefault(ModelProvider::column, ModelTemplates.CUBE_COLUMN);
        final TexturedModel.Provider HORIZONTAL = createDefault(ModelProvider::column, ModelTemplates.CUBE_COLUMN_HORIZONTAL);

        for (Block pillar : PILLARS) {
            blockModelGenerators.createRotatedPillarWithHorizontalVariant(pillar, COLUMN, HORIZONTAL);
        }
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {

        for (Block block : BASIC_BLOCKS) {
            blockModelGenerators.createTrivialCube(block);
        }

        blockModelGenerators.woodProvider(PINE_LOG).wood(PINE_WOOD).log(PINE_LOG);
        blockModelGenerators.woodProvider(STRIPPED_PINE_LOG).wood(STRIPPED_PINE_WOOD).log(STRIPPED_PINE_LOG);

        blockModelGenerators.createTintedLeaves(PINE_LEAVES, TexturedModel.LEAVES, -3036204);

        blockModelGenerators.family(PINE_PLANKS)
                .slab(PINE_SLAB)
                .stairs(PINE_STAIRS)
                .fence(PINE_FENCE)
                .fenceGate(PINE_FENCE_GATE)
                .pressurePlate(PINE_PRESSURE_PLATE)
                .button(PINE_BUTTON);

        blockModelGenerators.createDoor(PINE_DOOR);
        blockModelGenerators.createTrapdoor(PINE_TRAPDOOR);

    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {
        for (Item item: BASIC_ITEMS) {
            itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM);
        }
    }
}
