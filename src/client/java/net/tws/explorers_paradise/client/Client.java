package net.tws.explorers_paradise.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.world.level.block.state.BlockState;
import net.tws.explorers_paradise.common.init.ExPaBlocks;

import java.util.List;

public class Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockColorRegistry.register(List.of(BlockTintSources.foliage()), ExPaBlocks.PINE_LEAVES);
	}
}