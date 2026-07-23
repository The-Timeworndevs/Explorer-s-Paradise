package net.tws.explorers_paradise.common;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tws.explorers_paradise.ExplorersParadise;

public class ExPItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ExplorersParadise.MODID);

    public static final DeferredItem<Item> EXPLORERS_PARADISE = ITEMS.registerSimpleItem("explorers_paradise", new Item.Properties().food(new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f).build()));
}
