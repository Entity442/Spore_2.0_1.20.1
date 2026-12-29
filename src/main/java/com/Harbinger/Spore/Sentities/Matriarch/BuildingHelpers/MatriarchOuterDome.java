package com.Harbinger.Spore.Sentities.Matriarch.BuildingHelpers;

import com.Harbinger.Spore.Core.Sblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class MatriarchOuterDome {
    private static final RandomSource random = RandomSource.create();
    private static final int radius = 128;
    private static final int thickness = 5;
    private static final int size = 2 * radius + 1;   // 257

    private static final double shellOuter = radius + (thickness / 2d);
    private static final double shellInner = radius - (thickness / 2d);
    private static final double bandSize = (shellOuter - shellInner) / 3d;
    private static final double coreOuter = shellOuter - bandSize;
    private static final double coreInner = shellInner + bandSize;


    private BitSet buildableHardening;
    private BitSet buildableBiomass;

    private static final List<BlockState> STATES_STALK = List.of(Sblocks.FUNGAL_SHELL.get().defaultBlockState(),Sblocks.MYCELIUM_BLOCK.get().defaultBlockState());
    private final List<BlockPos> STALK_POSITIONS = new ArrayList<>();
    private final List<BlockPos> SPIRAL = new ArrayList<>();
    public MatriarchOuterDome() {}


    private static int encode(int dx, int dy, int dz) {
        return ((dx + radius) * size + (dy + radius)) * size + (dz + radius);
    }

    private static BlockPos decode(int encoded, BlockPos center) {
        int z = encoded % size - radius;
        encoded /= size;
        int y = encoded % size - radius;
        encoded /= size;
        int x = encoded - radius;
        return center.offset(x, y, z);
    }

    private static int classify(int dx, int dy, int dz) {
        double distance = Mth.sqrt((float) ((double) dx * dx + (double) dy * dy + (double) dz * dz));
        if (distance > coreOuter && distance <= shellOuter) return 1;
        if (distance > coreInner && distance <= coreOuter) return 2;
        if (distance > shellInner && distance <= coreInner) return 1;
        return 0;
    }

    public void recalculateOuterDomeEmpty(BlockPos pos, Level level) {
        BitSet outer = new BitSet(size * size * size);
        BitSet inner = new BitSet(size * size * size);

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    double distSq = (double) dx * dx + (double) dy * dy + (double) dz * dz;
                    if (distSq > shellOuter * shellOuter || distSq < shellInner * shellInner) {
                        continue;
                    }
                    int kind = classify(dx, dy, dz);
                    if (kind == 0) continue;

                    BlockPos worldPos = pos.offset(dx, dy, dz);
                    BlockState state = level.getBlockState(worldPos);
                    boolean occupied = state.isSolidRender(level, worldPos) || state.is(Blocks.BARRIER);
                    if (occupied) continue;

                    int key = encode(dx, dy, dz);
                    if (kind == 1) outer.set(key);
                    else inner.set(key);
                }
            }
        }
        this.buildableHardening = outer;
        this.buildableBiomass = inner;
        pruneInvalid(buildableHardening, pos, level);
        pruneInvalid(buildableBiomass, pos, level);
    }
    public boolean isInitiated(){return buildableHardening == null || buildableBiomass == null;}


    private void pruneInvalid(BitSet set, BlockPos center, Level level) {
        for (int key = set.nextSetBit(0); key >= 0; key = set.nextSetBit(key + 1)) {
            BlockPos worldPos = decode(key, center);
            if (!isAttached(level,worldPos)) {
                set.clear(key);
            }
        }
    }

    private boolean isAttached(Level level,BlockPos blockpos){
        for(Direction direction : Direction.values()){
            BlockState state = level.getBlockState(blockpos.relative(direction));
            if(!state.isAir()){
                return true;
            }
        }
        return false;
    }

    public BlockPos[] toBlockPosArray(BitSet set, BlockPos center) {
        if (set == null || center == null) return new BlockPos[0];
        BlockPos[] result = new BlockPos[set.cardinality()];
        int i = 0;
        for (int key = set.nextSetBit(0); key >= 0; key = set.nextSetBit(key + 1)) {
            result[i++] = decode(key, center);
        }
        return result;
    }
    public BlockPos[] getHardeningPositions(BlockPos center) {
        return toBlockPosArray(buildableHardening, center);
    }
    public BlockPos[] getBiomassPositions(BlockPos center) {
        return toBlockPosArray(buildableBiomass, center);
    }

    public void removeInnerPosition(BlockPos pos, BlockPos core) {
        removeAt(pos, core, buildableBiomass);
    }

    public void removeOuterPosition(BlockPos pos, BlockPos core) {
        removeAt(pos, core, buildableHardening);
    }

    private void removeAt(BlockPos pos, BlockPos core, BitSet set) {
        if (set == null || core == null) return;
        int dx = pos.getX() - core.getX();
        int dy = pos.getY() - core.getY();
        int dz = pos.getZ() - core.getZ();
        if (Math.abs(dx) > radius || Math.abs(dy) > radius || Math.abs(dz) > radius) return;
        int bit = encode(dx, dy, dz);
        set.clear(bit);
    }

    public void build(BlockPos center, Level level){
        buildHardBiomass(center,level);
        buildCasing(center,level);
    }
    protected void buildHardBiomass(BlockPos center,Level level){
        List<BlockPos> toRemove = new ArrayList<>();
        BlockPos[] positions = getBiomassPositions(center);
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.1){
                level.setBlock(blockPos, Sblocks.CALCIFIED_BIOMASS_BLOCK.get().defaultBlockState(),2);
                toRemove.add(blockPos);
            }
        }
        for (BlockPos pos : toRemove){
            removeInnerPosition(pos,center);
        }
    }

    protected void buildCasing(BlockPos center,Level level){
        List<BlockPos> toRemove = new ArrayList<>();
        BlockPos[] positions = getHardeningPositions(center);
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.1){
                level.setBlock(blockPos,Sblocks.FUNGAL_SHELL.get().defaultBlockState(),2);
                toRemove.add(blockPos);
                if (Math.random() < 0.005){
                    STALK_POSITIONS.add(blockPos);
                }
                if (Math.random() < 0.005){
                    int val = blockPos.getY() - center.getY();
                    val = Math.abs(val);
                    if (val > 75 && val < 85){
                        SPIRAL.add(blockPos);
                    }
                }
            }
        }
        for (BlockPos pos : toRemove){
            removeOuterPosition(pos,center);
        }
    }

    protected void generateDownwardSpiral(BlockPos center, Level level, int height, double startRadius, double endRadius,
                                        double rotations, int thickness, Block block) {
        List<BlockPos> poses = new ArrayList<>();
        int steps = height * 4; // resolution: 4 steps per block of height
        double radiusStep = (endRadius - startRadius) / steps;
        double angleStep = (rotations * 2 * Math.PI) / steps;
        double heightStep = (double) height / steps;

        for (int s = 0; s <= steps; s++) {
            double angle = s * angleStep;
            double radius = startRadius + s * radiusStep;
            double y = -s * heightStep; // negative to go downward

            // Center point of this spiral step
            double cx = Math.cos(angle) * radius;
            double cz = Math.sin(angle) * radius;

            int t = Math.max(1, thickness);
            for (int dx = -t; dx <= t; dx++) {
                for (int dy = -t; dy <= t; dy++) {
                    for (int dz = -t; dz <= t; dz++) {
                        if (dx*dx + dy*dy + dz*dz > t*t) continue;

                        BlockPos blockpos = center.offset(
                                (int) Math.round(cx) + dx,
                                (int) Math.round(y) + dy,
                                (int) Math.round(cz) + dz
                        );

                        BlockState blockstate = level.getBlockState(blockpos);
                        if (!blockstate.isSolidRender(level, blockpos)
                                && !blockstate.is(Blocks.BARRIER)) {
                            level.setBlock(blockpos, block.defaultBlockState(), 2);
                            poses.add(blockpos);
                        }
                    }
                }
            }
        }
        for (BlockPos pos : poses){
            boolean above = level.getBlockState(pos.above()).isAir();
            boolean below = level.getBlockState(pos.below()).isAir();
            if (above && Math.random() < 0.3){
                level.setBlock(pos.above(), Sblocks.GROWTH_MYCELIUM.get().defaultBlockState(), 2);
            }
            if (below && Math.random() < 0.3){
                level.setBlock(pos.above(), Sblocks.GLOWSHROOM.get().defaultBlockState(), 2);
            }
        }
    }
    public void placeStalks(Level level){
        if (STALK_POSITIONS.isEmpty()){
            return;
        }
        for (BlockPos pos : STALK_POSITIONS){
            createFungalStalks(pos,level,random.nextInt(12,36));
        }
        STALK_POSITIONS.clear();
    }
    public void placeSpiral(Level level){
        if (SPIRAL.isEmpty()){
            return;
        }
        for (BlockPos pos : SPIRAL){
            generateDownwardSpiral(pos,level,random.nextInt(8,32),random.nextInt(4,9),random.nextInt(4,7),random.nextInt(6,13),2,Sblocks.MYCELIUM_BLOCK.get());
        }
        SPIRAL.clear();
    }

    protected void createFungalStalks(BlockPos pos,Level level,int count){
        List<BlockPos> poses = new ArrayList<>();
        for (int i = 0; i <= count;i++){
            BlockState state = STATES_STALK.get(random.nextInt(STATES_STALK.size()));
            int randomX = random.nextInt(-1,1);
            int randomZ = random.nextInt(-1,1);
            BlockPos blockPos = pos.offset(randomX,i,randomZ);
            if (i % 2 == 0){
                if (level.getBlockState(blockPos).isAir()){
                    level.setBlock(blockPos,state,3);
                }
                if (level.getBlockState(blockPos.above()).isAir()){
                    level.setBlock(blockPos.above(),state,3);
                }
            }
            if (level.getBlockState(blockPos).isAir()){
                level.setBlock(blockPos,state,3);
                poses.add(blockPos);
            }
        }
        for (BlockPos e : poses){
            boolean above = level.getBlockState(e.above()).isAir();
            if (above && Math.random() < 0.3 && level.getBlockState(e).isSolidRender(level,e)){
                level.setBlock(e.above(), Sblocks.GROWTH_MYCELIUM.get().defaultBlockState(), 3);
            }
        }
    }
}