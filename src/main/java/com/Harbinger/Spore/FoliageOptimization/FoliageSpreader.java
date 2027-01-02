package com.Harbinger.Spore.FoliageOptimization;

import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class FoliageSpreader {

    public static final TagKey<Block> GROUND_TAG = BlockTags.create(new ResourceLocation("spore:ground_foliage"));
    public static final TagKey<Block> WALL_TAG = BlockTags.create(new ResourceLocation("spore:wall_foliage"));
    public static final TagKey<Block> CEILING_TAG = BlockTags.create(new ResourceLocation("spore:roof_foliage"));
    public static final TagKey<Block> WATER_TAG = BlockTags.create(new ResourceLocation("spore:underwater_blocks"));

    public static final List<Block> GroundBlocks = new ArrayList<>();
    public static final List<Block> WallBlocks = new ArrayList<>();
    public static final List<Block> CeilingBlocks = new ArrayList<>();
    public static final List<Block> WaterBlocks = new ArrayList<>();

    public int GROUND_FOLIAGE_DENSITY  = 35;
    public int WALL_FOLIAGE_DENSITY    = 20;
    public int CEILING_FOLIAGE_DENSITY = 10;
    public int WATER_FOLIAGE_DENSITY   = 15;

    public int counter_ground;
    public int counter_wall;
    public int counter_ceiling;
    public int counter_water;

    private BlockPos position = BlockPos.ZERO;
    private int radius = 16;
    public long seed = 0;

    private BitSet groundFoliagePositions;
    private BitSet wallFoliagePositions;
    private BitSet ceilingFoliagePositions;
    private BitSet waterFoliagePositions;
    private boolean dirty = true;

    private RandomSource rng = RandomSource.create();

    private int groundCursor = 0, wallCursor = 0, ceilingCursor = 0, waterCursor = 0;

    public FoliageSpreader() {}
    public FoliageSpreader(int ground ,int wall,int ceiling,int water) {
        GROUND_FOLIAGE_DENSITY = ground;
        WALL_FOLIAGE_DENSITY = wall;
        CEILING_FOLIAGE_DENSITY = ceiling;
        WATER_FOLIAGE_DENSITY = water;
    }

    public BlockPos getPosition() { return position; }

    public void resetCounters() {
        counter_ground = 0;
        counter_wall = 0;
        counter_ceiling = 0;
        counter_water = 0;
    }
    public void setDirty(boolean value){
        dirty = value;
    }
    public boolean getDirty(){
        return dirty;
    }


    public void updateArea(BlockPos pos, Level level, int range,
                           int ground, int wall, int ceiling, int water) {
        GROUND_FOLIAGE_DENSITY  = ground;
        WALL_FOLIAGE_DENSITY    = wall;
        CEILING_FOLIAGE_DENSITY = ceiling;
        WATER_FOLIAGE_DENSITY   = water;
        updateArea(pos, level, range);
    }

    public void updateArea(BlockPos pos, Level level, int range) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        MinecraftServer server = serverLevel.getServer();
        long worldSeed = server.getWorldData().worldGenOptions().seed();

        boolean centerChanged = !pos.equals(position);
        boolean radiusChanged = range != radius;
        boolean seedChanged = worldSeed != seed;

        this.position = pos;
        this.radius = Mth.clamp(range, 1, radius);
        this.seed = worldSeed;

        if (seedChanged) {
            this.rng = RandomSource.create(worldSeed);
        }

        resetCounters();

        if (centerChanged || radiusChanged || seedChanged) {
            recalculate(level);
        }
        setDirty(false);
    }
    private int getSize(){
        return 2 * radius + 1;
    }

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


    private void recalculate(Level level) {
        if (radius <= 0) return;
        int SIZE = getSize();
        BitSet ground  = new BitSet(SIZE * SIZE * SIZE);
        BitSet wall    = new BitSet(SIZE * SIZE * SIZE);
        BitSet ceiling = new BitSet(SIZE * SIZE * SIZE);
        BitSet water   = new BitSet(SIZE * SIZE * SIZE);

        int radiusSq = radius * radius;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int distSq = dx * dx + dy * dy + dz * dz;
                    if (distSq > radiusSq) continue;

                    BlockPos worldPos = position.offset(dx, dy, dz);
                    BlockState state = level.getBlockState(worldPos);

                    if (state.isSolidRender(level, worldPos)) {
                        BlockState above = level.getBlockState(worldPos.above());
                        if (above.isAir()) {
                            ground.set(encode(dx, dy, dz));
                            counter_ground++;
                        } else if (above.is(Blocks.WATER)) {
                            water.set(encode(dx, dy, dz));
                            counter_water++;
                        }
                    }

                    if (state.isSolidRender(level, worldPos)) {
                        BlockState below = level.getBlockState(worldPos.below());
                        if (below.isAir()) {
                            ceiling.set(encode(dx, dy, dz));
                            counter_ceiling++;
                        }
                    }


                    if (state.isSolidRender(level, worldPos)) {
                        for (Direction dir : Direction.Plane.HORIZONTAL) {
                            if (level.getBlockState(worldPos.relative(dir)).isAir()) {
                                wall.set(encode(dx, dy, dz));
                                counter_wall++;
                                break;
                            }
                        }
                    }
                }
            }
        }

        this.groundFoliagePositions  = ground;
        this.wallFoliagePositions    = wall;
        this.ceilingFoliagePositions = ceiling;
        this.waterFoliagePositions   = water;

        this.groundCursor  = ground.nextSetBit(0);
        this.wallCursor    = wall.nextSetBit(0);
        this.ceilingCursor = ceiling.nextSetBit(0);
        this.waterCursor   = water.nextSetBit(0);
    }


    public int placeFoliage(Level level, int budget) {
        if (radius <= 0 || position == null || position.equals(BlockPos.ZERO)) {
            return 0;
        }
        int placed = 0;

        placed += drain(level, groundFoliagePositions, 0, GROUND_FOLIAGE_DENSITY, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, wallFoliagePositions, 1, WALL_FOLIAGE_DENSITY, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, ceilingFoliagePositions, 2, CEILING_FOLIAGE_DENSITY, budget - placed);
        if (placed >= budget) return placed;
        placed += drain(level, waterFoliagePositions, 3, WATER_FOLIAGE_DENSITY, budget - placed);
        return placed;
    }

    private int drain(Level level, BitSet set, int type, int density, int budget) {
        if (set == null || budget <= 0 || set.isEmpty()) return 0;
        int placed = 0;
        int cursor = nextCursor(type);

        while (placed < budget) {
            int key = set.nextSetBit(cursor);
            if (key < 0) break;
            cursor = key + 1;

            if (densityRoll(key, density)) {
                BlockPos worldPos = decode(key, position);
                if (placeAt(worldPos, level, type)) {
                    placed++;
                }
            }
            set.clear(key);
        }
        setCursor(type, cursor);
        return placed;
    }

    private boolean densityRoll(int key, int density) {
        long h = mix(seed, key);
        int roll = (int) Math.floorMod(h, 100L);
        return roll < density;
    }

    private static long mix(long seed, int key) {
        long x = seed ^ (key * 0x9E3779B97F4A7C15L);
        x ^= (x >>> 30);
        x *= 0xBF58476D1CE4E5B9L;
        x ^= (x >>> 27);
        x *= 0x94D049BB133111EBL;
        x ^= (x >>> 31);
        return x;
    }

    private boolean placeAt(BlockPos pos, Level level, int type) {
        return switch (type) {
            case 0 -> placeGroundFoliage(pos, level);
            case 1 -> placeWallFoliage(pos, level);
            case 2 -> placeHangingFoliage(pos, level);
            case 3 -> placeWaterFoliage(pos, level);
            default -> false;
        };
    }


    private boolean placeGroundFoliage(BlockPos pos, Level level) {
        if (Math.random() > 0.1){
            return false;
        }
        BlockPos target = pos.above();
        BlockState existing = level.getBlockState(target);
        if (!existing.isAir()) return false;
        List<Block> blocks = getGroundBlocks();
        if (blocks.isEmpty()) return false;
        Block block = blocks.get(rng.nextInt(blocks.size()));
        level.setBlock(target, block.defaultBlockState(), 2);
        return true;
    }

    private boolean placeWaterFoliage(BlockPos pos, Level level) {
        if (Math.random() > 0.1){
            return false;
        }
        BlockPos target = pos.above();
        if (!level.getBlockState(target).is(Blocks.WATER)) return false;
        List<Block> blocks = getWaterBlocks();
        if (blocks.isEmpty()) return false;
        Block block = blocks.get(rng.nextInt(blocks.size()));
        BlockState state = block.defaultBlockState();
        if (block.getStateDefinition().getProperty("waterlogged") instanceof BooleanProperty property) {
            state = state.setValue(property, true);
        }
        level.setBlock(target, state, 2);
        return true;
    }

    private boolean placeHangingFoliage(BlockPos pos, Level level) {
        if (Math.random() > 0.1){
            return false;
        }
        BlockPos target = pos.below();
        if (!level.getBlockState(target).isAir()) return false;
        List<Block> blocks = getCeilingBlocks();
        if (blocks.isEmpty()) return false;
        Block block = blocks.get(rng.nextInt(blocks.size()));
        BlockState state = block.defaultBlockState();
        if (block.getStateDefinition().getProperty("hanging") instanceof BooleanProperty property) {
            state = state.setValue(property, true);
        }
        level.setBlock(target, state, 2);
        return true;
    }

    private boolean placeWallFoliage(BlockPos pos, Level level) {
        List<Block> blocks = getWallBlocks();
        if (blocks.isEmpty()) return false;
        Block block = blocks.get(rng.nextInt(blocks.size()));
        var facingProp = block.getStateDefinition().getProperty("facing");
        if (!(facingProp instanceof net.minecraft.world.level.block.state.properties.DirectionProperty dirProp)) {
            return false;
        }
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            if (Math.random() > 0.25){
                continue;
            }
            BlockPos neighbor = pos.relative(dir);
            if (level.getBlockState(neighbor).isAir()) {
                BlockState state = block.defaultBlockState().setValue(dirProp, dir);
                level.setBlock(neighbor, state, 2);
                return true;
            }
        }
        return false;
    }


    private int nextCursor(int type) {
        return switch (type) {
            case 0 -> groundCursor;
            case 1 -> wallCursor;
            case 2 -> ceilingCursor;
            case 3 -> waterCursor;
            default -> 0;
        };
    }

    private void setCursor(int type, int value) {
        switch (type) {
            case 0 -> groundCursor = value;
            case 1 -> wallCursor = value;
            case 2 -> ceilingCursor = value;
            case 3 -> waterCursor = value;
        }
    }


    public List<Block> getGroundBlocks() {
        if (GroundBlocks.isEmpty()) GroundBlocks.addAll(Utilities.getBlocksFromTag(GROUND_TAG));
        return GroundBlocks;
    }
    public List<Block> getWallBlocks() {
        if (WallBlocks.isEmpty()) WallBlocks.addAll(Utilities.getBlocksFromTag(WALL_TAG));
        return WallBlocks;
    }
    public List<Block> getCeilingBlocks() {
        if (CeilingBlocks.isEmpty()) CeilingBlocks.addAll(Utilities.getBlocksFromTag(CEILING_TAG));
        return CeilingBlocks;
    }
    public List<Block> getWaterBlocks() {
        if (WaterBlocks.isEmpty()) WaterBlocks.addAll(Utilities.getBlocksFromTag(WATER_TAG));
        return WaterBlocks;
    }
}