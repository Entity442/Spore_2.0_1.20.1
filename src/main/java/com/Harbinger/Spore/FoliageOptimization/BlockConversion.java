package com.Harbinger.Spore.FoliageOptimization;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sblocks;
import com.Harbinger.Spore.ExtremelySusThings.CustomJsonReader.SporeConversionData;
import com.Harbinger.Spore.Sblocks.Branch;
import com.Harbinger.Spore.Sblocks.GenericFoliageBlock;
import com.Harbinger.Spore.Sentities.SpecialPlacers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class BlockConversion {
    private static final TagKey<Block> ORE_TAG =
            TagKey.create(Registries.BLOCK, new ResourceLocation("forge:ores"));

    private static final Map<String, String> conversionMap = new HashMap<>();
    private static final Map<String, BlockState> polishedConversionMap = new HashMap<>();
    private static final Map<TagKey<Block>, BlockState> blockTagConversions = new HashMap<>();


    private boolean dirty = true;

    private BitSet blocksToBeConverted;
    private BitSet blocksToBeConvertedTag;
    private BitSet grassToBeConverted;
    private BitSet logsToBeConverted;

    private BlockPos position = BlockPos.ZERO;
    private int radius = 16;

    private final RandomSource random = RandomSource.create();

    // Scan cursors for time-sliced placement
    private int cursorBlocks = 0;
    private int cursorTag = 0;
    private int cursorGrass = 0;
    private int cursorLogs = 0;

    // ------------------------------------------------------------------
    // Flags
    // ------------------------------------------------------------------

    public void setDirty(boolean value) { dirty = value; }
    public boolean getDirty() { return dirty; }

    // ------------------------------------------------------------------
    // Area / scan
    // ------------------------------------------------------------------

    public void updateArea(BlockPos pos, Level level, int range) {
        if (level.isClientSide) return;

        boolean centerChanged = !pos.equals(position);
        boolean radiusChanged = range != radius;

        this.position = pos;
        this.radius = Mth.clamp(range, 1, radius);

        if (centerChanged || radiusChanged || dirty) {
            recalculate(level);
        }
        setDirty(false);
    }
    private int getSize(){
        return 2 * radius + 1;
    }
    private void recalculate(Level level) {
        if (radius <= 0) return;
        int SIZE = getSize();
        BitSet blocks = new BitSet(SIZE * SIZE * SIZE);
        BitSet tag = new BitSet(SIZE * SIZE * SIZE);
        BitSet grass = new BitSet(SIZE * SIZE * SIZE);
        BitSet logs = new BitSet(SIZE * SIZE * SIZE);

        int radiusSq = radius * radius;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dy * dy + dz * dz > radiusSq) continue;

                    BlockPos worldPos = position.offset(dx, dy, dz);
                    int key = encode(dx, dy, dz);

                    BlockState state = level.getBlockState(worldPos);
                    if (state.isAir()) continue;

                    // 1. Grass / small plants / crops -> grassToBeConverted
                    if (state.getBlock() instanceof BushBlock
                            && !(state.getBlock() instanceof GenericFoliageBlock)) {
                        grass.set(key);
                        continue;
                    }
                    if (state.getBlock() instanceof CropBlock) {
                        grass.set(key);
                        continue;
                    }

                    // 2. Logs -> logsToBeConverted
                    if (state.is(BlockTags.LOGS)) {
                        logs.set(key);
                        continue;
                    }

                    // 3. Tagged conversions (ores, planks, stairs, ...) -> tag set
                    if (containedInTags(state, getTagConversion())) {
                        tag.set(key);
                        continue;
                    }

                    // 4. Visible-to-air blocks in the string conversion map
                    ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
                    String idStr = id.toString();
                    if (getConversionMap().containsKey(idStr) && hasAirNeighbor(level, worldPos)) {
                        blocks.set(key);
                    }
                }
            }
        }

        this.blocksToBeConverted = blocks;
        this.blocksToBeConvertedTag = tag;
        this.grassToBeConverted = grass;
        this.logsToBeConverted = logs;

        this.cursorBlocks = blocks.nextSetBit(0);
        this.cursorTag = tag.nextSetBit(0);
        this.cursorGrass = grass.nextSetBit(0);
        this.cursorLogs = logs.nextSetBit(0);
    }

    /** True if at least one of the 6 face neighbors is non-solid-render (i.e. exposed to air/void). */
    private boolean hasAirNeighbor(Level level, BlockPos pos) {
        for (Direction dir : Direction.values()) {
            BlockPos neighbor = pos.relative(dir);
            if (!level.getBlockState(neighbor).isSolidRender(level, neighbor)) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------
    // Encoding
    // ------------------------------------------------------------------

    private  int encode(int dx, int dy, int dz) {
        int SIZE = getSize();
        return ((dx + radius) * SIZE + (dy + radius)) * SIZE + (dz + radius);
    }

    private  BlockPos decode(int key, BlockPos center) {
        int SIZE = getSize();
        int z = key % SIZE - radius;
        key /= SIZE;
        int y = key % SIZE - radius;
        key /= SIZE;
        int x = key - radius;
        return center.offset(x, y, z);
    }

    // ------------------------------------------------------------------
    // Per-tick placement (time-sliced)
    // ------------------------------------------------------------------

    public int placeBlock(Level level, int budget) {
        if (radius <= 0 || position.equals(BlockPos.ZERO)) return 0;
        int placed = 0;

        placed += drain(level, blocksToBeConverted, 0, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, blocksToBeConvertedTag, 1, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, grassToBeConverted, 2, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, logsToBeConverted, 3, budget - placed);
        return placed;
    }
    public int placeBlock(Level level, int budget, SpecialPlacers placers) {
        if (radius <= 0 || position.equals(BlockPos.ZERO)) return 0;
        int placed = 0;

        placed += drain(level, blocksToBeConverted, 0, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, blocksToBeConvertedTag, 1, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, grassToBeConverted, 2, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, logsToBeConverted, 3, budget - placed);
        return placed;
    }

    private int drain(Level level, BitSet set, int type, int budget) {
        if (set == null || budget <= 0 || set.isEmpty()) return 0;
        int placed = 0;
        int cursor = getCursor(type);

        while (placed < budget) {
            int key = set.nextSetBit(cursor);
            if (key < 0) break;
            cursor = key + 1;

            BlockPos worldPos = decode(key, position);
            BlockState state = level.getBlockState(worldPos);

            switch (type) {
                case 0 -> {
                    if (Math.random() > 0.1) continue;
                    String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
                    BlockState target = getPolishedConversionMap().get(id);
                    if (target != null) {
                        placed = placed + convertPlace(level, worldPos, target,false);
                    }
                }
                case 1 -> {
                    if (Math.random() > 0.2) continue;
                    BlockState target = findTagConversion(state);
                    if (target != null) {
                        placed = placed + convertPlace(level, worldPos, target,true);
                    }
                }
                case 2 -> {
                    if (Math.random() > 0.35) continue;
                    if (state.getBlock() instanceof BushBlock || state.getBlock() instanceof CropBlock) {
                        placed = placed + placeGrass(level, worldPos);
                    }
                }
                case 3 -> {
                    if (Math.random() > 0.5) continue;
                    if (state.is(BlockTags.LOGS)) {
                        placed = placed + convertWoodAndBranch(level, worldPos, state);
                    }
                }
            }
            set.clear(key);
        }
        setCursor(type, cursor);
        return placed;
    }

    private BlockState findTagConversion(BlockState state) {
        for (Map.Entry<TagKey<Block>, BlockState> entry : getTagConversion().entrySet()) {
            if (state.is(entry.getKey())) return entry.getValue();
        }
        return null;
    }

    private int getCursor(int type) {
        return switch (type) {
            case 0 -> cursorBlocks;
            case 1 -> cursorTag;
            case 2 -> cursorGrass;
            case 3 -> cursorLogs;
            default -> 0;
        };
    }

    private void setCursor(int type, int value) {
        switch (type) {
            case 0 -> cursorBlocks = value;
            case 1 -> cursorTag = value;
            case 2 -> cursorGrass = value;
            case 3 -> cursorLogs = value;
        }
    }

    // ------------------------------------------------------------------
    // Existing conversion routines (kept)
    // ------------------------------------------------------------------

    public int convertWoodAndBranch(Level level, BlockPos blockpos, BlockState state) {
        BlockState _bs = Sblocks.ROTTEN_LOG.get().defaultBlockState();
        for (Map.Entry<Property<?>, Comparable<?>> entry : state.getValues().entrySet()) {
            Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
            if (_property != null && _bs.getValue(_property) != null)
                try {
                    _bs = _bs.setValue(_property, (Comparable) entry.getValue());
                } catch (Exception e) {
                }
        }
        level.setBlock(blockpos, _bs, 2);

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos pos = blockpos.relative(direction);
            BlockState blockState = level.getBlockState(pos);
            if (blockState.getBlock() instanceof LeavesBlock && Math.random() > 0.25) {
                BlockState branch = Sblocks.ROTTEN_BRANCH.get().defaultBlockState();
                level.setBlock(pos, branch.setValue(Branch.FACING, direction), 2);
            }
        }
        return 1;
    }

    public int placeGrass(Level level, BlockPos blockpos) {
        BlockState state = level.getBlockState(blockpos);
        if (state.getBlock() instanceof CropBlock) {
            state = Sblocks.ROTTEN_CROPS.get().defaultBlockState();
        } else if (state.is(Blocks.GRASS)) {
            state = Sblocks.ROTTEN_GRASS.get().defaultBlockState();
        } else if (state.is(Blocks.FERN)) {
            state = Sblocks.ROTTEN_FERN.get().defaultBlockState();
        } else {
            state = Math.random() < 0.5f
                    ? Sblocks.ROTTEN_BUSH.get().defaultBlockState()
                    : Sblocks.GROWTHS_BIG.get().defaultBlockState();
        }
        level.setBlock(blockpos, state, 2);
        return 1;
    }

    public int convertPlace(Level level, BlockPos blockpos, BlockState state,boolean tag) {
        if (tag && Math.random() < 0.3f) {
            FallingBlockEntity.fall(level, blockpos, state);
            return 1;
        }
        BlockState ew = level.getBlockState(blockpos);
        for (Map.Entry<Property<?>, Comparable<?>> entry : ew.getValues().entrySet()) {
            Property _property = state.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
            if (_property != null && state.getValue(_property) != null)
                try {
                    state = state.setValue(_property, (Comparable) entry.getValue());
                } catch (Exception e) {
                }
        }
        level.setBlock(blockpos, state, 2);
        return 1;
    }

    // ------------------------------------------------------------------
    // Data maps (unchanged)
    // ------------------------------------------------------------------

    public boolean containedInTags(BlockState block, Map<TagKey<Block>, BlockState> value) {
        for (TagKey<Block> tagKey : value.keySet()) {
            if (block.is(tagKey)) return true;
        }
        return false;
    }

    public Map<TagKey<Block>, BlockState> getTagConversion() {
        if (blockTagConversions.isEmpty()) {
            blockTagConversions.put(ORE_TAG, Sblocks.DEPLETED_ORE.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_STAIRS, Sblocks.ROTTEN_STAIR.get().defaultBlockState());
            blockTagConversions.put(BlockTags.PLANKS, Sblocks.ROTTEN_PLANKS.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_SLABS, Sblocks.ROTTEN_SLAB.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_DOORS, Sblocks.ROTTEN_SCRAPS.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_TRAPDOORS, Sblocks.ROTTEN_SCRAPS.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_FENCES, Sblocks.ROTTEN_SCRAPS.get().defaultBlockState());
            blockTagConversions.put(BlockTags.WOODEN_PRESSURE_PLATES, Sblocks.ROTTEN_SCRAPS.get().defaultBlockState());

            Map<TagKey<Block>, String> values = SporeConversionData.getTagConversions();
            for (Map.Entry<TagKey<Block>, String> entry : values.entrySet()) {
                Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(entry.getValue()));
                if (block != null) {
                    blockTagConversions.put(entry.getKey(), block.defaultBlockState());
                }
            }
        }
        return blockTagConversions;
    }

    public Map<String, String> getConversionMap() {
        if (conversionMap.isEmpty()) {
            for (String str : SConfig.DATAGEN.block_infection.get()) {
                String[] split = str.split("\\|");
                if (split.length >= 2) conversionMap.put(split[0], split[1]);
            }
            conversionMap.put("minecraft:pumpkin", "spore:rotten_pumpkin");
            conversionMap.put("minecraft:carved_pumpkin", "spore:rotten_pumpkin");
            conversionMap.put("minecraft:melon", "spore:rotten_melon");
            conversionMap.putAll(SporeConversionData.getBlockConversions());
        }
        return conversionMap;
    }

    public Map<String, BlockState> getPolishedConversionMap() {
        if (polishedConversionMap.isEmpty()) {
            for (String key : getConversionMap().keySet()) {
                Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(getConversionMap().get(key)));
                if (block != null) {
                    polishedConversionMap.put(key, block.defaultBlockState());
                }
            }
        }
        return polishedConversionMap;
    }
}