package com.Harbinger.Spore.Sentities.Matriarch.BuildingHelpers;

import com.Harbinger.Spore.Core.Sblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class MatriarchFloor {
    private static final RandomSource random = RandomSource.create();
    private static final int FLOOR_RADIUS = 128;
    private static final int FLOOR_DEPTH = 3;
    private static final int FLOOR_SIZE = 2 * FLOOR_RADIUS + 1;
    private static final int FLOOR_Y_OFFSET = 0;
    private BitSet buildableBiomass;
    private final List<Block> floorBlocks = List.of(
            Sblocks.ROOTED_MYCELIUM.get(),
            Sblocks.ROOTED_BIOMASS.get()
    );

    public MatriarchFloor() {}

    private static int encode2D(int dx, int dz) {
        return (dx + FLOOR_RADIUS) * FLOOR_SIZE + (dz + FLOOR_RADIUS);
    }

    private static BlockPos decode2D(int key, BlockPos center, int yOffset) {
        int dz = key % FLOOR_SIZE - FLOOR_RADIUS;
        int dx = key / FLOOR_SIZE - FLOOR_RADIUS;
        return center.offset(dx, -yOffset, dz);
    }

    protected boolean discShape(int dx, int dz, int distSq, int radiusSq) {
        return distSq <= radiusSq;
    }

    public void cleanAndRecalculateFloorPositions(BlockPos pos, Level level) {
        BitSet bits = new BitSet(FLOOR_SIZE * FLOOR_SIZE);
        final int radiusSq = FLOOR_RADIUS * FLOOR_RADIUS;

        for (int dx = -FLOOR_RADIUS; dx <= FLOOR_RADIUS; dx++) {
            for (int dz = -FLOOR_RADIUS; dz <= FLOOR_RADIUS; dz++) {
                int distSq = dx * dx + dz * dz;
                if (distSq > radiusSq) continue;
                if (!discShape(dx, dz, distSq, radiusSq)) continue;

                for (int y = 0; y < FLOOR_DEPTH; y++) {
                    BlockPos blockpos = pos.offset(dx, -y, dz);
                    BlockState blockstate = level.getBlockState(blockpos);
                    if (floorBlocks.contains(blockstate.getBlock()) || blockstate.is(Blocks.BARRIER)) {
                        continue;
                    }
                    double hardness = blockstate.getDestroySpeed(level, blockpos);
                    if (hardness > -1 && hardness < 10) {
                        bits.set(encode2D(dx, dz));
                        break;
                    }
                }
            }
        }
        this.buildableBiomass = bits;
    }

    public boolean isInitiated(){return buildableBiomass == null;}

    public BlockPos[] toBlockPosArray(BitSet set, BlockPos center) {
        if (set == null || center == null) return new BlockPos[0];
        BlockPos[] result = new BlockPos[set.cardinality()];
        int i = 0;
        for (int key = set.nextSetBit(0); key >= 0; key = set.nextSetBit(key + 1)) {
            result[i++] = decode2D(key, center, FLOOR_Y_OFFSET);
        }
        return result;
    }

    public BlockPos[] getBiomassPositions(BlockPos center) {
        return toBlockPosArray(buildableBiomass, center);
    }

    public void removeInnerPosition(BlockPos pos, BlockPos core) {
        removeAt(pos, core, buildableBiomass);
    }

    private void removeAt(BlockPos pos, BlockPos core, BitSet set) {
        if (set == null || core == null) return;
        int dx = pos.getX() - core.getX();
        int dz = pos.getZ() - core.getZ();
        if (Math.abs(dx) > FLOOR_RADIUS || Math.abs(dz) > FLOOR_RADIUS) return;
        set.clear(encode2D(dx, dz));
    }

    public void build(BlockPos center, Level level) {
        buildHardBiomass(center, level);
    }

    protected void buildHardBiomass(BlockPos center, Level level) {
        List<BlockPos> toRemove = new ArrayList<>();
        BlockPos[] positions = getBiomassPositions(center);
        for (BlockPos blockPos : positions) {
            if (random.nextFloat() < 0.1f) {
                level.setBlock(blockPos,
                        floorBlocks.get(random.nextInt(floorBlocks.size())).defaultBlockState(), 2);
                toRemove.add(blockPos);
            }
        }
        for (BlockPos pos : toRemove) {
            removeInnerPosition(pos, center);
        }
    }

}