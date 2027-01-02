package com.Harbinger.Spore.Sitems;


import com.Harbinger.Spore.FoliageOptimization.BlockConversion;
import com.Harbinger.Spore.FoliageOptimization.FoliageSpreader;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FungalBonemeal extends BaseItem {
    private final static RandomSource random = RandomSource.create();
    private final BlockConversion conversion = new BlockConversion();
    private final FoliageSpreader spreader = new FoliageSpreader(16,16,16,16);
    public FungalBonemeal() {
        super(new Properties());
    }

    public int[] getArea(int modifier){
        return new int[]{modifier * 3,modifier * 2,modifier,modifier * 2};
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof MushroomBlock mushroomBlock && level instanceof ServerLevel serverLevel){
            mushroomBlock.performBonemeal(serverLevel,random,pos,state);
        }else {
            int range = 7;
            int[] values = getArea(range);
            spreader.updateArea(pos,level,range,values[0],values[1],values[2],values[3]);
            spreader.placeFoliage(level,range * 4);
            conversion.updateArea(pos,level,range);
            conversion.placeBlock(level,range * 3);
        }
        stack.shrink(1);
        return InteractionResult.SUCCESS;
    }
}
