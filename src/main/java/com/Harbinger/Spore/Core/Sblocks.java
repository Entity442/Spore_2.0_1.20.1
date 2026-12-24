package com.Harbinger.Spore.Core;

import com.Harbinger.Spore.Sblocks.*;
import com.Harbinger.Spore.Sblocks.Lights.BrokenHalogenLight;
import com.Harbinger.Spore.Sblocks.Lights.BrokenHalogenLightOn;
import com.Harbinger.Spore.Sblocks.Lights.HalogenLight;
import com.Harbinger.Spore.Sblocks.Lights.HalogenLightOn;
import com.Harbinger.Spore.Spore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Sblocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Spore.MODID);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
    public static final RegistryObject<Block> ACID = BLOCKS.register("acid", Acid::new);
    public static final RegistryObject<Block> TAR = BLOCKS.register("tar", Tar::new);
    public static final RegistryObject<Block> CONTAINER = BLOCKS.register("container", Container::new);
    public static final RegistryObject<Block> LAB_BLOCK = BLOCKS.register("lab_block", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(6f, 20f)));
    public static final RegistryObject<Block> LAB_BLOCK1 = BLOCKS.register("lab_block1", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(6f, 20f)));
    public static final RegistryObject<Block> LAB_BLOCK2 = BLOCKS.register("lab_block2", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(6f, 20f)));
    public static final RegistryObject<Block> LAB_BLOCK3 = BLOCKS.register("lab_block3", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(6f, 20f)));
    public static final RegistryObject<Block> LAB_SLAB = BLOCKS.register("lab_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(Sblocks.LAB_BLOCK.get())));
    public static final RegistryObject<Block> LAB_SLAB1 = BLOCKS.register("lab_slab1", () -> new SlabBlock(BlockBehaviour.Properties.copy(Sblocks.LAB_BLOCK1.get())));
    public static final RegistryObject<Block> LAB_SLAB2 = BLOCKS.register("lab_slab2", () -> new SlabBlock(BlockBehaviour.Properties.copy(Sblocks.LAB_BLOCK2.get())));
    public static final RegistryObject<Block> LAB_SLAB3 = BLOCKS.register("lab_slab3", () -> new SlabBlock(BlockBehaviour.Properties.copy(Sblocks.LAB_BLOCK3.get())));

    public static final RegistryObject<Block> LAB_STAIR = BLOCKS.register("lab_stair", () -> new StairBlock(()-> LAB_BLOCK.get().defaultBlockState(),BlockBehaviour.Properties.copy(Sblocks.LAB_BLOCK.get())));
    public static final RegistryObject<Block> IRON_LADDER = BLOCKS.register("iron_ladder", () -> new IronLadderBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(2f, 4f).noOcclusion().sound(SoundType.METAL)));
    public static final RegistryObject<Block> VENT_PLATE = BLOCKS.register("vent_plate", VentPlateBlock::new);
    public static final RegistryObject<Block> RUSTED_VENT_PLATE = BLOCKS.register("rusted_vent_plate", VentPlateBlock::new);
    public static final RegistryObject<Block> VENT_DOOR = BLOCKS.register("vent_door",() -> new TrapDoorBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(2f, 4f).noOcclusion().sound(SoundType.METAL), BlockSetType.STONE));
    public static final RegistryObject<Block> CDU = BLOCKS.register("cdu", CDUBlock::new);
    public static final RegistryObject<Block> ZOAHOLIC = BLOCKS.register("zoaholic", ZoaholicBlock::new);
    public static final RegistryObject<Block> TOD = BLOCKS.register("tod", TOD::new);
    public static final RegistryObject<Block> INCUBATOR = BLOCKS.register("incubator", IncubatorBlock::new);
    public static final RegistryObject<Block> SURGERY_TABLE = BLOCKS.register("surgery_table", SurgeryTableBlock::new);
    public static final RegistryObject<Block> CABINET = BLOCKS.register("cabinet", Cabinet::new);

    public static final RegistryObject<Block> REINFORCED_DOOR = BLOCKS.register("reinforced_door",() -> new DoorBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(20f, 1200.0F).noOcclusion().sound(SoundType.METAL).noParticlesOnBreak(), BlockSetType.IRON));
    public static final RegistryObject<Block> RUSTED_REINFORCED_DOOR = BLOCKS.register("rusted_reinforced_door",() -> new DoorBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(10f, 600.0F).noOcclusion().sound(SoundType.METAL).noParticlesOnBreak(), BlockSetType.IRON));
    public static final RegistryObject<Block> FROZEN_REINFORCED_DOOR = BLOCKS.register("frozen_reinforced_door",() -> new DoorBlock(BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(15f, 800.0F).noOcclusion().sound(SoundType.METAL).noParticlesOnBreak(), BlockSetType.IRON));


    public static final RegistryObject<Block> GROWTHS_BIG = BLOCKS.register("growths_big", () -> new GenericFoliageBlock( BlockBehaviour.Properties.of().sound(SoundType.CROP).strength(0f, 0f).noCollission().noOcclusion().sound(SoundType.CROP)));
    public static final RegistryObject<Block> GROWTHS_SMALL = BLOCKS.register("growths_small", () -> new GenericFoliageBlock( BlockBehaviour.Properties.of().strength(0f, 0f).noCollission().noOcclusion().sound(SoundType.CROP)));
    public static final RegistryObject<Block> FUNGAL_STEM_SAPLING = BLOCKS.register("fungal_stem_sapling", FungalSaplings::new);
    public static final RegistryObject<Block> BLOOM_G = BLOCKS.register("blomfung", HangingPlant::new);
    public static final RegistryObject<Block> BLOOM_GG = BLOCKS.register("bloomfung2", HangingPlantBub::new);
    public static final RegistryObject<Block> FUNGAL_STEM = BLOCKS.register("fungal_stem", FungalStem::new);
    public static final RegistryObject<Block> UNDERWATER_FUNGAL_STEM = BLOCKS.register("underwater_fungal_stem", UnderWaterFungalStem::new);
    public static final RegistryObject<Block> HANGING_FUNGAL_STEM = BLOCKS.register("hanging_fungal_stem", HangingStem::new);
    public static final RegistryObject<Block> FUNGAL_STEM_TOP = BLOCKS.register("fungal_stem_top", FungalStemTop::new);
    public static final RegistryObject<Block> UNDERWATER_FUNGAL_STEM_TOP = BLOCKS.register("underwater_fungal_stem_top", UnderWaterFungusTop::new);
    public static final RegistryObject<Block> FUNGAL_ROOTS = BLOCKS.register("fungal_roots", HangingRoots::new);
    public static final RegistryObject<Block> ACIDIC_SACK = BLOCKS.register("acidic_sack", FallingAcidSack::new);
    public static final RegistryObject<Block> HAND = BLOCKS.register("hand", Hand::new);
    public static final RegistryObject<Block> LUNGS = BLOCKS.register("lungs", CancerLungs::new);
    public static final RegistryObject<Block> GLOWSHROOM = BLOCKS.register("glowshroom", HangingGlowShroom::new);
    public static final RegistryObject<Block> GROWTH_MYCELIUM = BLOCKS.register("growth_mycelium", () -> new GenericFoliageBlock( BlockBehaviour.Properties.of().sound(SoundType.CROP).strength(0f, 0f).noCollission().noOcclusion().sound(SoundType.CROP)
            .lightLevel(s -> 2).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true)));
    public static final RegistryObject<Block> WALL_GROWTHS = BLOCKS.register("wall_growths", WallFolliage::new);
    public static final RegistryObject<Block> WALL_GROWTHS_BIG = BLOCKS.register("wall_growths_big", WallFolliage::new);
    public static final RegistryObject<Block> WALL_GROWTHS_FLESHY = BLOCKS.register("wall_growths_fleshy", WallFolliage::new);
    public static final RegistryObject<Block> VOCALS = BLOCKS.register("vocals", WallVocalsBlock::new);
    public static final RegistryObject<Block> MYCELIUM_VEINS = BLOCKS.register("mycelium_veins", MyceliumVeins::new);
    public static final RegistryObject<Block> BIOMASS_BULB = BLOCKS.register("biomass_bulb", BiomassBulb::new);
    public static final RegistryObject<Block> EXPLODING_LUMP = BLOCKS.register("exploding_lump", ExplodingLump::new);
    public static final RegistryObject<Block> POISONING_LUMP = BLOCKS.register("poisoning_lump", CorrosiveDrownedLump::new);

    public static final RegistryObject<Block> INFESTED_DIRT = BLOCKS.register("infested_dirt", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.COARSE_DIRT)));
    public static final RegistryObject<Block> INFESTED_STONE = BLOCKS.register("infested_stone", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.STONE)));
    public static final RegistryObject<Block> INFESTED_NETHERRACK = BLOCKS.register("infested_netherrack", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.NETHERRACK)));
    public static final RegistryObject<Block> INFESTED_SOUL_SAND = BLOCKS.register("infested_soul_sand", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.SOUL_SAND)));
    public static final RegistryObject<Block> INFESTED_END_STONE = BLOCKS.register("infested_end_stone", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.END_STONE)));
    public static final RegistryObject<Block> INFESTED_SAND = BLOCKS.register("infested_sand", () -> new SelectableFallingBlock(BlockBehaviour.Properties.copy(Blocks.SAND)));
    public static final RegistryObject<Block> INFESTED_GRAVEL = BLOCKS.register("infested_gravel", () -> new SelectableFallingBlock(BlockBehaviour.Properties.copy(Blocks.GRAVEL)));
    public static final RegistryObject<Block> INFESTED_DEEPSLATE = BLOCKS.register("infested_deepslate", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE)));
    public static final RegistryObject<Block> INFESTED_RED_SAND = BLOCKS.register("infested_red_sand", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.RED_SAND)));
    public static final RegistryObject<Block> INFESTED_CLAY = BLOCKS.register("infested_clay", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.CLAY)));
    public static final RegistryObject<Block> INFESTED_COBBLESTONE = BLOCKS.register("infested_cobblestone", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.COBBLESTONE)));
    public static final RegistryObject<Block> INFESTED_COBBLED_DEEPSLATE = BLOCKS.register("infested_cobbled_deepslate", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.COBBLED_DEEPSLATE)));
    public static final RegistryObject<Block> INFESTED_STONE_BRICKS = BLOCKS.register("infested_stone_bricks", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS)));
    public static final RegistryObject<Block> INFESTED_BRICKS = BLOCKS.register("infested_bricks", () -> new SelectableBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> INFESTED_LABORATORY_BLOCK = BLOCKS.register("infested_laboratory_block", () -> new SelectableBlock(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 10f)));
    public static final RegistryObject<Block> INFESTED_LABORATORY_BLOCK1 = BLOCKS.register("infested_laboratory_block1", () -> new SelectableBlock(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 10f)));
    public static final RegistryObject<Block> INFESTED_LABORATORY_BLOCK2 = BLOCKS.register("infested_laboratory_block2", () -> new SelectableBlock(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 10f)));
    public static final RegistryObject<Block> INFESTED_LABORATORY_BLOCK3 = BLOCKS.register("infested_laboratory_block3", () -> new SelectableBlock(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 10f)));
    public static final RegistryObject<Block> OVERGROWN_SPAWNER = BLOCKS.register("overgrown_spawner", OvergrownSpawner::new);
    public static final RegistryObject<Block> BRAIN_REMNANTS = BLOCKS.register("brain_remnants", BrainRemnants::new);
    public static final RegistryObject<Block> OUTPOST_WATCHER = BLOCKS.register("outpost_watcher", OutpostWatcher::new);
    public static final RegistryObject<Block> SKULL_SOUP = BLOCKS.register("skull_soup", SkullSoupBlock::new);
    public static final RegistryObject<Block> HEART_PIE = BLOCKS.register("heart_pie", HeartPie::new);
    public static final RegistryObject<Block> COOKED_TORSO = BLOCKS.register("cooked_torso", CookedTorsoBlock::new);

    public static final RegistryObject<Block> ROTTEN_LOG = BLOCKS.register("rotten_log", () -> new FlamableRotatingBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).sound(SoundType.WOOD).randomTicks()));
    public static final RegistryObject<Block> ROTTEN_PLANKS = BLOCKS.register("rotten_planks", () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> ROTTEN_STAIR = BLOCKS.register("rotten_stair", () -> new StairBlock(Sblocks.ROTTEN_PLANKS.get().defaultBlockState(),BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> ROTTEN_SLAB = BLOCKS.register("rotten_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> ROTTEN_SCRAPS = BLOCKS.register("rotten_scraps", WoodenScraps::new);
    public static final RegistryObject<Block> ROTTEN_BRANCH = BLOCKS.register("rotten_branch", Branch::new);
    public static final RegistryObject<Block> ROTTEN_BUSH = BLOCKS.register("rotten_bush", RottenBush::new);
    public static final RegistryObject<Block> ROTTEN_GRASS = BLOCKS.register("rotten_grass", RottenBush::new);
    public static final RegistryObject<Block> ROTTEN_FERN = BLOCKS.register("rotten_fern", RottenBush::new);
    public static final RegistryObject<Block> ROTTEN_CROPS = BLOCKS.register("rotten_crops", FungalCrops::new);
    public static final RegistryObject<Block> ROTTEN_PUMPKIN = BLOCKS.register("rotten_pumpkin", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.AZALEA).strength(1f, 1f)));
    public static final RegistryObject<Block> ROTTEN_MELON = BLOCKS.register("rotten_melon", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.AZALEA).strength(1f, 1f)));
    public static final RegistryObject<Block> DEPLETED_ORE = BLOCKS.register("depleted_ore", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 3f)));
    public static final RegistryObject<Block> DEPLETED_DEEPSLATE_ORE = BLOCKS.register("depleted_deepslate_ore", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(3f, 5f)));

    public static final RegistryObject<Block> BIOMASS_LUMP = BLOCKS.register("biomass_lump", BiomassLump::new);
    public static final RegistryObject<Block> HIVE_SPAWN = BLOCKS.register("hive_spawn", HiveSpawn::new);

    public static final RegistryObject<Block> LABORATORY_BED = BLOCKS.register("laboratory_bed", LabBedBlock::new);

    public static final RegistryObject<Block> ORGANITE = BLOCKS.register("organite", OrganiteBlock::new);
    public static final RegistryObject<Block> ROOTED_BIOMASS = BLOCKS.register("rooted_biomass", () -> new Block(BlockBehaviour.Properties.of().strength(2f,2f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> BIOMASS_BLOCK = BLOCKS.register("biomass_block", () -> new Block(BlockBehaviour.Properties.of().strength(2f,2f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> SICKEN_BIOMASS_BLOCK = BLOCKS.register("sicken_biomass_block", () -> new SickenBiomassBlock(BlockBehaviour.Properties.of().strength(4f,4f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> GASTRIC_BIOMASS = BLOCKS.register("gastric_biomass_block", () -> new GastricBiomassBlock(BlockBehaviour.Properties.of().strength(4f,4f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> CALCIFIED_BIOMASS_BLOCK = BLOCKS.register("calcified_biomass_block", () -> new Block(BlockBehaviour.Properties.of().strength(8f,20f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> MEMBRANE_BLOCK = BLOCKS.register("membrane_block", MembraneBlock::new);
    public static final RegistryObject<Block> ROOTED_MYCELIUM = BLOCKS.register("rooted_mycelium", () -> new Block(BlockBehaviour.Properties.of().strength(2f,2f).sound(SoundType.SLIME_BLOCK)));
    public static final RegistryObject<Block> FUNGAL_SHELL = BLOCKS.register("fungal_shell", () -> new Block(BlockBehaviour.Properties.of().strength(20f,6f).sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<Block> MYCELIUM_BLOCK = BLOCKS.register("mycelium_block", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(4f,3f).sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<Block> MYCELIUM_SLAB = BLOCKS.register("mycelium_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(Sblocks.MYCELIUM_BLOCK.get())));
    public static final RegistryObject<Block> FROST_BURNED_BIOMASS = BLOCKS.register("freeze_burned_biomass", FrozenBiomass::new);
    public static final RegistryObject<LiquidBlock> BILE = BLOCKS.register("bile", () -> new BileLiquidBlock());
    public static final RegistryObject<Block> CRUSTED_BILE = BLOCKS.register("crusted_bile", CrustedBile::new);

    public static final RegistryObject<Block> REMAINS = BLOCKS.register("remains", Remains::new);
    public static final RegistryObject<Block> WALL_REMAINS = BLOCKS.register("wall_remains", WallRemainsBlock::new);
    public static final RegistryObject<Block> FROZEN_REMAINS = BLOCKS.register("frozen_remains", FrozenRemains::new);
    public static final RegistryObject<Block> CEREBRUM_BLOCK = BLOCKS.register("cerebrum_block", Cerebrum::new);
    public static final RegistryObject<Block> INNARDS_BLOCK = BLOCKS.register("innards_block", Cerebrum::new);
    public static final RegistryObject<Block> HEART_BLOCK = BLOCKS.register("heart_block", Cerebrum::new);
    public static final RegistryObject<Block> BRAIO_BLOCK = BLOCKS.register("braio_block", Cerebrum::new);
    public static final RegistryObject<Block> DROWNED_LUMP = BLOCKS.register("drowned_lump", DrownedLump::new);
    public static final RegistryObject<Block> BILE_LUMP = BLOCKS.register("bile_lump", BileLump::new);
    public static final RegistryObject<Block> FANG_LUMP = BLOCKS.register("fang_lump", FangLump::new);
    public static final RegistryObject<Block> FUNGAL_CLAMP = BLOCKS.register("fungal_clamp", FungalClamp::new);
    public static final RegistryObject<Block> DROWNED_LIGHT = BLOCKS.register("drowned_light", DrownedShroomlight::new);

    public static final RegistryObject<Block> HALOGEN_LIGHT = BLOCKS.register("halogen_light", HalogenLight::new);
    public static final RegistryObject<Block> HALOGEN_LIGHT_ON = BLOCKS.register("halogen_light_on", HalogenLightOn::new);
    public static final RegistryObject<Block> BROKEN_HALOGEN_LIGHT = BLOCKS.register("broken_halogen_light", BrokenHalogenLight::new);
    public static final RegistryObject<Block> BROKEN_HALOGEN_LIGHT_ON = BLOCKS.register("broken_halogen_light_on", BrokenHalogenLightOn::new);
}
