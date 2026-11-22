package com.Harbinger.Spore.Sentities.Matriarch;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public final class SummonPlacement {

    private static final int MAX_VERTICAL_SCAN = 6;
    private static final int MAX_HORIZONTAL_RETRIES = 8;

    private SummonPlacement() {}

    @Nullable
    public static BlockPos findSafeSpawn(
            ServerLevel level,
            BlockPos origin,
            int ringIdx,
            int ringSize,
            double minRadius,
            double maxRadius,
            RandomSource random
    ) {
        if (ringSize <= 0) ringSize = 1;

        double baseAngle = 2 * Math.PI * ringIdx / ringSize;

        for (int attempt = 0; attempt < MAX_HORIZONTAL_RETRIES; attempt++) {
            double angle = baseAngle + (attempt * 0.61803398875);
            double radius = minRadius + random.nextDouble() * (maxRadius - minRadius);

            int dx = Mth.floor(Math.cos(angle) * radius);
            int dz = Mth.floor(Math.sin(angle) * radius);

            BlockPos candidate = resolveColumn(level, origin.offset(dx, 0, dz));
            if (candidate != null && isSpawnable(level, candidate)) {
                return candidate;
            }
        }

        BlockPos fallback = resolveColumn(level, origin);
        return (fallback != null && isSpawnable(level, fallback)) ? fallback : null;
    }


    @Nullable
    private static BlockPos resolveColumn(ServerLevel level, BlockPos column) {
        for (int dy = 0; dy <= MAX_VERTICAL_SCAN; dy++) {
            BlockPos down = column.below(dy);
            if (isFloor(level, down) && isClear(level, down.above())) {
                return down.above();
            }
        }
        for (int dy = 1; dy <= MAX_VERTICAL_SCAN; dy++) {
            BlockPos up = column.above(dy);
            if (isFloor(level, up.below()) && isClear(level, up)) {
                return up;
            }
        }
        return null;
    }

    private static boolean isFloor(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isSolidRender(level, pos)
                && !state.getFluidState().is(Fluids.LAVA)
                && !state.getFluidState().is(Fluids.WATER);
    }

    private static boolean isClear(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isAir() || state.canBeReplaced();
    }
    private static boolean checkTheGround(BlockPos pos,Level level){
        for (int i = 0;i < 3;i++){
            BlockState state = level.getBlockState(pos.below(i));
            if (state.getDestroySpeed(level,pos.below(i)) > 4){
                return false;
            }
        }
        return true;
    }
    private static boolean isSpawnable(ServerLevel level, BlockPos pos) {
        if (!level.isInWorldBounds(pos)) return false;
        if (!isClear(level, pos)) return false;
        if (!isClear(level, pos.above())) return false;
        if (!checkTheGround(pos,level)) return false;
        BlockState below = level.getBlockState(pos.below());
        return !below.getFluidState().is(Fluids.LAVA);
    }

    public static Vec3 centerOf(BlockPos pos) {
        return new Vec3(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
    }
}