package net.tws.explorers_paradise.common;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tws.explorers_paradise.ExplorersParadise;
import net.tws.explorers_paradise.common.blocks.*;
import net.tws.explorers_paradise.common.worldgen.ExPTreeGrowers;

public class ExPBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ExplorersParadise.MODID);

    //Boolean to prevent suffocation
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return false;
    }

    //Block Registries

    //Vanilla Block Variants
    public static final DeferredBlock<FlammableLeavesBlock> BROWN_SPRUCE_LEAVES = BLOCKS.register("brown_spruce_leaves", ()-> new FlammableLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(0.2f).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ExPBlocks::never).sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).isRedstoneConductor(ExPBlocks::never)));
    public static final DeferredBlock<SaplingBlock> BROWN_SPRUCE_SAPLING = BLOCKS.register("brown_spruce_sapling", ()-> new SaplingBlock(ExPTreeGrowers.BROWN_SPRUCE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)));
    public static final DeferredBlock<FlammableLeavesBlock> YELLOW_BIRCH_LEAVES = BLOCKS.register("yellow_birch_leaves", ()-> new FlammableLeavesBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.YELLOW).strength(0.2f).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ExPBlocks::never).sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).isRedstoneConductor(ExPBlocks::never)));
    public static final DeferredBlock<SaplingBlock> YELLOW_BIRCH_SAPLING = BLOCKS.register("yellow_birch_sapling", ()-> new SaplingBlock(ExPTreeGrowers.YELLOW_BIRCH, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
    public static final DeferredBlock<FlammableLeavesBlock> ORANGE_OAK_LEAVES = BLOCKS.register("orange_oak_leaves", ()-> new FlammableLeavesBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.ORANGE).strength(0.2f).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ExPBlocks::never).sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).isRedstoneConductor(ExPBlocks::never)));
    public static final DeferredBlock<SaplingBlock> ORANGE_OAK_SAPLING = BLOCKS.register("orange_oak_sapling", ()-> new SaplingBlock(ExPTreeGrowers.ORANGE_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<FlammableLeavesBlock> RED_OAK_LEAVES = BLOCKS.register("red_oak_leaves", ()-> new FlammableLeavesBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.RED).strength(0.2f).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ExPBlocks::never).sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).isRedstoneConductor(ExPBlocks::never)));
    public static final DeferredBlock<SaplingBlock> RED_OAK_SAPLING = BLOCKS.register("red_oak_sapling", ()-> new SaplingBlock(ExPTreeGrowers.RED_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    //Custom Wood Types

    //Pine Set
    public static final DeferredBlock<FlammableLeavesBlock> PINE_LEAVES = BLOCKS.register("pine_leaves", ()-> new FlammableLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2f).randomTicks().noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ExPBlocks::never).sound(SoundType.CHERRY_LEAVES).pushReaction(PushReaction.DESTROY).isRedstoneConductor(ExPBlocks::never)));
    public static final DeferredBlock<FlammableLogBlock> PINE_LOG = BLOCKS.register("pine_log", () -> new FlammableLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(2.0f).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammableLogBlock> PINE_WOOD = BLOCKS.register("pine_wood", () -> new FlammableLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(2.0f).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammableLogBlock> STRIPPED_PINE_LOG = BLOCKS.register("stripped_pine_log", () -> new FlammableLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0f).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammableLogBlock> STRIPPED_PINE_WOOD = BLOCKS.register("stripped_pine_wood", () -> new FlammableLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0f).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammablePlanksBlock> PINE_PLANKS = BLOCKS.register("pine_planks", () -> new FlammablePlanksBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammableStairsBlock> PINE_STAIRS = BLOCKS.register("pine_stairs", () -> new FlammableStairsBlock(PINE_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FlammableSlabBlock> PINE_SLAB = BLOCKS.register("pine_slab", () -> new FlammableSlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FenceBlock> PINE_FENCE = BLOCKS.register("pine_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<FenceGateBlock> PINE_FENCE_GATE = BLOCKS.register("pine_fence_gate", () -> new FenceGateBlock(ExPWoodTypes.PINE, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<DoorBlock> PINE_DOOR = BLOCKS.register("pine_door", ()-> new DoorBlock(ExPBlockSetTypes.PINE, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD).noOcclusion()));
    public static final DeferredBlock<TrapDoorBlock> PINE_TRAPDOOR = BLOCKS.register("pine_trapdoor", ()-> new TrapDoorBlock(ExPBlockSetTypes.PINE, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD).noOcclusion()));
    public static final DeferredBlock<PressurePlateBlock> PINE_PRESSURE_PLATE = BLOCKS.register("pine_pressure_plate", () -> new PressurePlateBlock(ExPBlockSetTypes.PINE, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));
    public static final DeferredBlock<ButtonBlock> PINE_BUTTON = BLOCKS.register("pine_button", () -> new ButtonBlock(ExPBlockSetTypes.PINE, 30, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0F, 3.0F).instrument(NoteBlockInstrument.BASS).ignitedByLava().sound(SoundType.CHERRY_WOOD)));


    //BlockItem Registries

    //Vanilla Block Variants
    public static final DeferredItem<BlockItem> BROWN_SPRUCE_LEAVES_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("brown_spruce_leaves", BROWN_SPRUCE_LEAVES);
    public static final DeferredItem<BlockItem> BROWN_SPRUCE_SAPLING_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("brown_spruce_sapling", BROWN_SPRUCE_SAPLING);
    public static final DeferredItem<BlockItem> YELLOW_BIRCH_LEAVES_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("yellow_birch_leaves", YELLOW_BIRCH_LEAVES);
    public static final DeferredItem<BlockItem> YELLOW_BIRCH_SAPLING_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("yellow_birch_sapling", YELLOW_BIRCH_SAPLING);
    public static final DeferredItem<BlockItem> ORANGE_OAK_LEAVES_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("orange_oak_leaves", ORANGE_OAK_LEAVES);
    public static final DeferredItem<BlockItem> ORANGE_OAK_SAPLING_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("orange_oak_sapling", ORANGE_OAK_SAPLING);
    public static final DeferredItem<BlockItem> RED_OAK_LEAVES_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("red_oak_leaves", RED_OAK_LEAVES);
    public static final DeferredItem<BlockItem> RED_OAK_SAPLING_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("red_oak_sapling", RED_OAK_SAPLING);

    //Custom Wood Types
    public static final DeferredItem<BlockItem> PINE_LEAVES_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_leaves", PINE_LEAVES);
    public static final DeferredItem<BlockItem> PINE_LOG_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_log", PINE_LOG);
    public static final DeferredItem<BlockItem> PINE_WOOD_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_wood", PINE_WOOD);
    public static final DeferredItem<BlockItem> STRIPPED_PINE_LOG_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("stripped_pine_log", STRIPPED_PINE_LOG);
    public static final DeferredItem<BlockItem> STRIPPED_PINE_WOOD_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("stripped_pine_wood", STRIPPED_PINE_WOOD);
    public static final DeferredItem<BlockItem> PINE_PLANKS_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_planks", PINE_PLANKS);
    public static final DeferredItem<BlockItem> PINE_STAIRS_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_stairs", PINE_STAIRS);
    public static final DeferredItem<BlockItem> PINE_SLAB_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_slab", PINE_SLAB);
    public static final DeferredItem<BlockItem> PINE_FENCE_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_fence", PINE_FENCE);
    public static final DeferredItem<BlockItem> PINE_FENCE_GATE_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_fence_gate", PINE_FENCE_GATE);
    public static final DeferredItem<BlockItem> PINE_DOOR_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_door", PINE_DOOR);
    public static final DeferredItem<BlockItem> PINE_TRAPDOOR_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_trapdoor", PINE_TRAPDOOR);
    public static final DeferredItem<BlockItem> PINE_PRESSURE_PLATE_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_pressure_plate", PINE_PRESSURE_PLATE);
    public static final DeferredItem<BlockItem> PINE_BUTTON_ITEM = ExPItems.ITEMS.registerSimpleBlockItem("pine_button", PINE_BUTTON);

}
