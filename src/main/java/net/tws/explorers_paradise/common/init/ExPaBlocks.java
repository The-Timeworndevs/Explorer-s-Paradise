package net.tws.explorers_paradise.common.init;

import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.tws.explorers_paradise.Main;
import net.tws.explorers_paradise.common.block.ExPaBlockSetType;
import net.tws.explorers_paradise.common.block.ExPaWoodType;

import java.util.function.Function;

public class ExPaBlocks {

    //Pine Set
    public static final Block PINE_LOG = registerBlock("pine_log", (properties) -> new RotatedPillarBlock(properties
            .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.WOOD : MapColor.PODZOL)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_WOOD = registerBlock("pine_wood", (properties) -> new RotatedPillarBlock(properties
            .mapColor(MapColor.PODZOL)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_LEAVES = registerBlock("pine_leaves", (properties) -> new LeavesBlock(AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.GRASS)
            .noOcclusion()
            .isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor(Blocks::never)
    ));

    public static final Block STRIPPED_PINE_LOG = registerBlock("stripped_pine_log", (properties) -> new RotatedPillarBlock(properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block STRIPPED_PINE_WOOD = registerBlock("stripped_pine_wood", (properties) -> new RotatedPillarBlock(properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_PLANKS = registerBlock("pine_planks", (properties) -> new Block(properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_STAIRS = registerBlock("pine_stairs", (properties) -> new StairBlock(PINE_PLANKS.defaultBlockState(), properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_SLAB = registerBlock("pine_slab", (properties) -> new SlabBlock(properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_FENCE = registerBlock("pine_fence", (properties) -> new FenceBlock(properties
            .mapColor(MapColor.WOOD)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
    ));

    public static final Block PINE_FENCE_GATE = registerBlock("pine_fence_gate", (properties) -> new FenceGateBlock(ExPaWoodType.PINE, properties
            .mapColor(MapColor.WOOD)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .ignitedByLava()
    ));

    public static final Block PINE_DOOR = registerBlock("pine_door", (properties) -> new DoorBlock(ExPaBlockSetType.PINE, properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
    ));

    public static final Block PINE_TRAPDOOR = registerBlock("pine_trapdoor", (properties) -> new TrapDoorBlock(ExPaBlockSetType.PINE, properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0F)
            .noOcclusion()
            .isValidSpawn(Blocks::never)
            .ignitedByLava()
    ));

    public static final Block PINE_PRESSURE_PLATE = registerBlock("pine_pressure_plate", (properties) -> new PressurePlateBlock(ExPaBlockSetType.PINE, properties
            .mapColor(MapColor.WOOD)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollision()
            .strength(0.5F)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
    ));

    public static final Block PINE_BUTTON = registerBlock("pine_button", (properties) -> new ButtonBlock(ExPaBlockSetType.PINE, 30, properties
            .noCollision()
            .strength(0.5F)
            .pushReaction(PushReaction.POPPED)
    ));


    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Main.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Main.MOD_ID, name), toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Main.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Main.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Main.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Main.MOD_ID, name)))));
    }

    public static void init() {
        Main.LOGGER.info("Registering Blocks");

    }
}
