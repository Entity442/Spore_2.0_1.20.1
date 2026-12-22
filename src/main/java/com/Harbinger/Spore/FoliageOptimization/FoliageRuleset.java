package com.Harbinger.Spore.FoliageOptimization;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;

/**Holds a list of weighted randomized entries of valid foliage to be placed by {@link LiveFoliageArea}.
 * Not to be confused with {@link ConversionRuleset}.*/
public class FoliageRuleset {
    //ToDo: Eventually set up a json system for this as well
    /**A hardcoded option to register foliage. Once the system is expanded to optionally use more than 1 foliage ruleset,
     * this method might be removed.*/
    public static void registerAllNativeFoliage(){
        FoliageRuleset.DEFAULT_FOLIAGE.GROUND_STATES.add(Blocks.ACACIA_PRESSURE_PLATE.defaultBlockState(), 20);
        FoliageRuleset.DEFAULT_FOLIAGE.GROUND_STATES.add(Blocks.WARPED_PRESSURE_PLATE.defaultBlockState(), 1);

        FoliageRuleset.DEFAULT_FOLIAGE.WATER_GROUND_STATES.add(Blocks.RAIL.defaultBlockState(), 2);
        FoliageRuleset.DEFAULT_FOLIAGE.WATER_GROUND_STATES.add(Blocks.POWERED_RAIL.defaultBlockState(), 1);

        FoliageRuleset.DEFAULT_FOLIAGE.WALL_STATES.add(Blocks.LADDER.defaultBlockState(), 4);
        FoliageRuleset.DEFAULT_FOLIAGE.WATER_WALL_STATES.add(Blocks.BIRCH_WALL_SIGN.defaultBlockState(), 4);

        FoliageRuleset.DEFAULT_FOLIAGE.CEILING_STATES.add(Blocks.CAVE_VINES_PLANT.defaultBlockState(), 1);
        FoliageRuleset.DEFAULT_FOLIAGE.WATER_CEILING_STATES.add(Blocks.LANTERN.defaultBlockState(), 1);
    }

    /**The density of the foliage placed by {@link LiveFoliageArea}, as assigned by the config. Used in determining the foliage seed.*/
    public static int FOLIAGE_DENSITY;

    /**
     * Compares the XYZ position of a given block against the foliage seed and the configured density
     * to determine if it is a valid place to place foliage
     * @param x the X position of the block to check
     * @param y the Y position of the block to check
     * @param z the Z position of the block to check
     * @param seed the world seed
     * @return {@code true} if this place is valid to place foliage according to the foliage seed
     */
    public static boolean checkFoliageSeed(long x, long y, long z, long seed){
        long and = (x*x + y*y + z*z) & (seed);
        return and % 101 <= FOLIAGE_DENSITY;
    }

    /**The native amount of states hardcoded by this mod, for the default ruleset. These values may be removed later in development.*/
    public static final int
            NATIVE_GROUND_STATES = 2,
            NATIVE_WALL_STATES = 1,
            NATIVE_CEILING_STATES = 1,
            NATIVE_WATER_GROUND_STATES = 2,
            NATIVE_WATER_WALL_STATES = 1,
            NATIVE_WATER_CEILING_STATES = 1;

    /**A default static instance of a foliage ruleset. These values may be removed later in development.*/
    public static final FoliageRuleset DEFAULT_FOLIAGE = new FoliageRuleset(
            NATIVE_GROUND_STATES, NATIVE_WALL_STATES, NATIVE_CEILING_STATES,
            NATIVE_WATER_GROUND_STATES, NATIVE_WATER_WALL_STATES, NATIVE_WATER_CEILING_STATES
    );

    /**Creates a new, empty ruleset, with allocated space for each of the 6 different placement types.
     * These values are not final; you are not permanently locked to the assigned values
     * @param initGround the expected amount of GROUND foliage entries
     * @param initWall the expected amount of WALL foliage entries
     * @param initCeiling the expected amount of CEILING foliage entries
     * @param initWaterGround the expected amount of UNDERWATER GROUND foliage entries
     * @param initWaterWall the expected amount of UNDERWATER WALL foliage entries
     * @param initWaterCeiling the expected amount of UNDERWATER CEILING foliage entries
     */
    public FoliageRuleset(int initGround, int initWall, int initCeiling,
                          int initWaterGround, int initWaterWall, int initWaterCeiling){
        GROUND_STATES = new WeightedBlockStateRandomizer(initGround);
        WALL_STATES = new WeightedBlockStateRandomizer(initWall);
        CEILING_STATES = new WeightedBlockStateRandomizer(initCeiling);
        WATER_GROUND_STATES = new WeightedBlockStateRandomizer(initWaterGround);
        WATER_WALL_STATES = new WeightedBlockStateRandomizer(initWaterWall);
        WATER_CEILING_STATES = new WeightedBlockStateRandomizer(initWaterCeiling);
    }

    /**One of the three "dry" weighted randomizers for ground, wall, and ceiling foliage, respectively.*/
    public final WeightedBlockStateRandomizer GROUND_STATES, WALL_STATES, CEILING_STATES;
    /**One of the three "wet" weighted randomizers for underwater ground, wall, and ceiling foliage, respectfully.*/
    public final WeightedBlockStateRandomizer WATER_GROUND_STATES, WATER_WALL_STATES, WATER_CEILING_STATES;

    /**Returns the correct {@link WeightedBlockStateRandomizer} for the given direction and wetness
     * @param supportingFace the supporting face the foliage would hypothetically be placed on;
     *                       UP for ground foliage, DOWN for ceiling, and NESW for wall
     * @param wet whether the given position is underwater or not
     * @return the correct {@link WeightedBlockStateRandomizer} for the given direction and wetness
     */
    public WeightedBlockStateRandomizer byDirectionAndWater(Direction supportingFace, boolean wet){
        return switch (supportingFace){
            case UP -> wet ? WATER_GROUND_STATES : GROUND_STATES;
            case DOWN -> wet ? WATER_CEILING_STATES : CEILING_STATES;
            default -> wet ? WATER_WALL_STATES : WALL_STATES;
        };
    }

    /**A simple randomizer for a list of {@link BlockState}s.
     * Use {@link WeightedBlockStateRandomizer#getRandom()} for a random value.*/
    public static class WeightedBlockStateRandomizer{
        /**The RNG for <b>ALL</b> of the randomizers.*/
        public static Random random = new Random();

        /**Creates a new randomizer with an initial capacity
         * @param initCapacity the initial capacity*/
        public WeightedBlockStateRandomizer(int initCapacity){
            values = new BlockState[initCapacity];
            weights = new int[initCapacity];
        }

        /**All of the valid blockstates this randomizer pulls from.*/
        public BlockState[] values;
        /**A list of all associated weights for the given blockstates at the same index in {@link WeightedBlockStateRandomizer#values}.*/
        public int[] weights;
        /**The cumulative weights of all of the values.*/
        public int cumulativeWeight = 1;
        /**The cursor at the next empty position in the arrays. Is also effectively the size of the arrays.*/
        public int cursor = 0;

        /**Grabs a random blockstate as weighted by their value; entries with a higher weight will appear more frequently
         * @return a random weighted blockstate*/
        public BlockState getRandom(){
            if (cursor <= 0) return null;
            int seed = random.nextInt(cumulativeWeight + 1);
            for (int i = 0; i < cursor; i++){
                seed -= weights[i];
                if (seed <= 0) return values[i];
            }
            return null;
        }

        /**Finds the index of the supplied value, or -1 if not present
         * @param value the blockstate to find the index of
         * @return the index of the supplied value, or -1 if not present*/
        public int find(BlockState value){
            for (int i = 0; i < cursor; i++){
                if (value.equals(values[i])) return i;
            }
            return -1;
        }

        /**Is the randomizer empty
         * @return {@code true} if the randomizer is empty, otherwise {@code false}*/
        public boolean isEmpty(){ return cursor <= 0; }

        /**Adds a new entry into the randomizer
         * @param value the new value ({@link BlockState}) to add to the randomizer
         * @param weight the associated weight of the new value*/
        public void add(BlockState value, int weight){
            if (cursor >= values.length) expandArrays();
            values[cursor] = value;
            weights[cursor] = weight;
            cumulativeWeight += weight;
            cursor++;
        }

        /**Shorthand; removes the supplied blockstate if present
         * <p>See {@link WeightedBlockStateRandomizer#remove(int)}</p>
         * @param obj the blockstate to remove*/
        public void remove(BlockState obj){remove(find(obj));}

        /**Removes the blockstate at the supplied index if within bounds, shifting all values above it down to fill in the gap
         * @param index the index to remove. Will do nothing if out of bounds*/
        public void remove(int index){
            if (index < 0 || index >= cursor) return;
            System.arraycopy(values, index + 1, values, index, values.length - index);
            int weight = weights[index];
            System.arraycopy(weights, index + 1, weights, index, weights.length - index);
            cursor--;
            cumulativeWeight -= weight;
        }

        /**Manually updates the cumulative weight of all of the values*/
        public void updateCumulative(){
            cumulativeWeight = 1;
            for (int i = 0; i < cursor; i++) cumulativeWeight += weights[i];
        }

        /**Internal method to expand all of the array sizes by one*/
        void expandArrays(){
            BlockState[] newValues = new BlockState[values.length + 1];
            int[] newWeights = new int[values.length + 1];
            System.arraycopy(values, 0, newValues, 0, values.length);
            System.arraycopy(weights, 0, newWeights, 0, values.length);
            values = newValues;
            weights = newWeights;
        }
    }
}
