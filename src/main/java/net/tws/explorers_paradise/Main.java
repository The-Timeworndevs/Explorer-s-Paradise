package net.tws.explorers_paradise;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.tws.explorers_paradise.common.init.ExPaBlocks;
import net.tws.explorers_paradise.common.init.ExPaItems;
import net.tws.explorers_paradise.common.init.ExPaTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ModInitializer {
	public static final String MOD_ID = "explorers_paradise";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Loading Explorer's Paradise...");
		ExPaBlocks.init();
		LOGGER.info("Registered Blocks Successfully!");
		ExPaItems.init();
		LOGGER.info("Registered Items Successfully!");
		ExPaTabs.init();
		LOGGER.info("Registered Tabs Successfuly!");
		LOGGER.info("Loaded successfully! Happy travels!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
