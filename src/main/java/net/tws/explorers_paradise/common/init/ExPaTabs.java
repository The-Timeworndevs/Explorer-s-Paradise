package net.tws.explorers_paradise.common.init;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.tws.explorers_paradise.Main;

import static net.tws.explorers_paradise.common.init.ExPaBlocks.*;
import static net.tws.explorers_paradise.common.init.ExPaItems.*;

public class ExPaTabs {

    public static final ResourceKey<CreativeModeTab> EXPLORERS_PARADISE_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Main.MOD_ID, "exploreres_paradise"));
    public static final CreativeModeTab EXPLORERS_PARADISE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(EXPLORERS_PARADISE))
            .title(Component.translatable("itemGroup.explorers_paradise.explorers_paradise"))
            .displayItems(((parameters, output) -> {
                output.accept(PINE_LOG);
                output.accept(PINE_WOOD);
                output.accept(PINE_LEAVES);
                output.accept(STRIPPED_PINE_LOG);
                output.accept(STRIPPED_PINE_WOOD);
                output.accept(PINE_PLANKS);
                output.accept(PINE_STAIRS);
                output.accept(PINE_SLAB);
                output.accept(PINE_FENCE);
                output.accept(PINE_FENCE_GATE);
                output.accept(PINE_DOOR);
                output.accept(PINE_TRAPDOOR);
                output.accept(PINE_PRESSURE_PLATE);
                output.accept(PINE_BUTTON);
            }))
            .build();

    public static void init() {
        Main.LOGGER.info("Registering Tabs");
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, EXPLORERS_PARADISE_TAB_KEY, EXPLORERS_PARADISE_TAB);
    }
}
