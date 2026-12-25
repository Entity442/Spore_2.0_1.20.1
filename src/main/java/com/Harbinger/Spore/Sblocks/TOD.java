package com.Harbinger.Spore.Sblocks;

import com.Harbinger.Spore.Core.SblockEntities;
import com.Harbinger.Spore.Core.Sitems;
import com.Harbinger.Spore.SBlockEntities.TodBEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public class TOD extends BaseEntityBlock {
    public static final EnumProperty<TOD_PART> PART = EnumProperty.create("part", TOD_PART.class);
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public TOD() {
        super(Properties.of().sound(SoundType.STONE).strength(6f, 20f));
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(PART, TOD_PART.CENTER));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getValue(PART) == TOD_PART.CENTER) {
            return new TodBEntity(blockPos, blockState);
        }
        return null;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(world, pos);
        return box(0.1, 0, 0.1, 15.9, 16, 15.9).move(offset.x, offset.y, offset.z);
    }

    @javax.annotation.Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTicker(level, type, SblockEntities.TOD.get());
    }

    @javax.annotation.Nullable
    protected static <T extends BlockEntity> BlockEntityTicker<T> createTicker(Level level, BlockEntityType<T> type, BlockEntityType<? extends TodBEntity> blockEntityType) {
        return level.isClientSide
                ? createTickerHelper(type, blockEntityType, TodBEntity::clientTick)
                : createTickerHelper(type, blockEntityType, TodBEntity::serverTick);
    }

    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART);
    }

    private static BlockPos rotateOffset(int dx, int dy, int dz, Direction facing) {
        return switch (facing) {
            case EAST  -> new BlockPos(-dz, dy, dx);
            case SOUTH -> new BlockPos(-dx, dy, -dz);
            case WEST  -> new BlockPos(dz, dy, -dx);
            default    -> new BlockPos(dx, dy, dz);
        };
    }

    private static TOD_PART partFromOffset(int dx, int dy, int dz) {
        return TOD_PART.fromOffset(dx, dy, dz);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            @Nullable LivingEntity placer, ItemStack stack) {
        if (level.isClientSide) return;
        if (state.getValue(PART) != TOD_PART.CENTER) return;

        Direction facing = state.getValue(FACING);
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = 0; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dy == 0 && dz == 0) continue;
                    BlockPos target = pos.offset(rotateOffset(dx, dy, dz, facing));
                    level.setBlock(target, this.defaultBlockState()
                            .setValue(FACING, facing)
                            .setValue(PART, partFromOffset(dx, dy, dz)), 3);
                }
            }
        }
    }

    @Nullable
    private BlockPos findCenter(Level level, BlockPos pos, BlockState state) {
        if (state.getValue(PART) == TOD_PART.CENTER) return pos;

        Direction facing = state.getValue(FACING);
        int[] local = state.getValue(PART).offset();
        BlockPos delta = rotateOffset(-local[0], -local[1], -local[2], facing);
        BlockPos center = pos.offset(delta);

        BlockState centerState = level.getBlockState(center);
        if (centerState.getBlock() == this && centerState.getValue(PART) == TOD_PART.CENTER) {
            return center;
        }
        return null;
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos,
                         BlockState newState, boolean isMoving) {
        if (level.isClientSide) return;
        if (state.getBlock() != newState.getBlock()) {
            BlockPos center = findCenter(level, pos, state);
            if (center != null) {
                Direction facing = state.getValue(FACING);
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = 0; dy <= 1; dy++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            BlockPos target = center.offset(rotateOffset(dx, dy, dz, facing));
                            if (level.getBlockState(target).getBlock() == this) {
                                level.setBlock(target, Blocks.AIR.defaultBlockState(), 2);
                            }
                        }
                    }
                }
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }


    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos center = context.getClickedPos().above();
        Direction facing = context.getHorizontalDirection().getOpposite();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = 0; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dy == 0 && dz == 0) continue;
                    BlockPos checkPos = center.offset(rotateOffset(dx, dy, dz, facing));
                    if (!level.getBlockState(checkPos).canBeReplaced(context)) {
                        return null;
                    }
                }
            }
        }
        return this.defaultBlockState()
                .setValue(FACING, facing)
                .setValue(PART, TOD_PART.CENTER);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand, BlockHitResult hit) {
        BlockPos center = findCenter(level, pos, state);
        if (center == null) {
            return InteractionResult.PASS;
        }
        BlockEntity be = level.getBlockEntity(center);
        if (be instanceof TodBEntity tod) {
            return tod.onUse(player, hand, hit);
        }
        return InteractionResult.PASS;
    }
    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        return List.of(new ItemStack(Sitems.TOD.get()));
    }
    public enum TOD_PART implements StringRepresentable {
        CORNER_NW("corner_nw"), EDGE_N("edge_n"), CORNER_NE("corner_ne"),
        EDGE_W("edge_w"), CENTER("center"), EDGE_E("edge_e"),
        CORNER_SW("corner_sw"), EDGE_S("edge_s"), CORNER_SE("corner_se"),

        CORNER_NWU("corner_nwu"), EDGE_NU("edge_nu"), CORNER_NEU("corner_neu"),
        EDGE_WU("edge_wu"), CENTER_U("center_u"), EDGE_EU("edge_eu"),
        CORNER_SWU("corner_swu"), EDGE_SU("edge_su"), CORNER_SEU("corner_seu");

        private final String name;

        TOD_PART(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }

        public int[] offset() {
            return switch (this) {
                case CORNER_NW  -> new int[]{-1, 0, -1};
                case EDGE_N     -> new int[]{ 0, 0, -1};
                case CORNER_NE  -> new int[]{ 1, 0, -1};
                case EDGE_W     -> new int[]{-1, 0,  0};
                case CENTER     -> new int[]{ 0, 0,  0};
                case EDGE_E     -> new int[]{ 1, 0,  0};
                case CORNER_SW  -> new int[]{-1, 0,  1};
                case EDGE_S     -> new int[]{ 0, 0,  1};
                case CORNER_SE  -> new int[]{ 1, 0,  1};

                case CORNER_NWU -> new int[]{-1, 1, -1};
                case EDGE_NU    -> new int[]{ 0, 1, -1};
                case CORNER_NEU -> new int[]{ 1, 1, -1};
                case EDGE_WU    -> new int[]{-1, 1,  0};
                case CENTER_U   -> new int[]{ 0, 1,  0};
                case EDGE_EU    -> new int[]{ 1, 1,  0};
                case CORNER_SWU -> new int[]{-1, 1,  1};
                case EDGE_SU    -> new int[]{ 0, 1,  1};
                case CORNER_SEU -> new int[]{ 1, 1,  1};
            };
        }

        public static TOD_PART fromOffset(int dx, int dy, int dz) {
            for (TOD_PART part : values()) {
                int[] o = part.offset();
                if (o[0] == dx && o[1] == dy && o[2] == dz) return part;
            }
            throw new IllegalArgumentException("Invalid offset: " + dx + "," + dy + "," + dz);
        }
    }
}