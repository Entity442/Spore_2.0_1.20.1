package com.Harbinger.Spore.FoliageOptimization;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.dimension.DimensionType;

import javax.annotation.Nullable;
import java.util.Arrays;


public class LiveConversionArea {
    //ToDo: later, implement NBT saving for better performance when loading a world

    public LiveConversionArea(Level level, ConversionRuleset.LooseReference ruleset, int x, int y, int z,
                              int radius, double chance, int reeval,
                              boolean sphere){
        this.level = level; this.random = level.random; //Set level variables
        //maxWorld has +minWorld because dimT.height is zero-context
        // so if the minY is a negative value, it is equal to maxY - minY
        // (E.G. maxY for overworld is 320 but dimT.height() = 384
        // because minY = -64, so height + minY = 384 + -64 = 320)
        DimensionType dimT = level.dimensionType();
        minWorld = dimT.minY();
        maxWorld = dimT.height() + minWorld;
        /**/
        //Set argument variables...
        this.x = x; this.y = y; this.z = z;
        this.radiusX = radius; this.radiusY = radius; this.radiusZ = radius;
        this.chance = chance;
        this.evalAt = reeval;
        //This constructor only accepts ONE argument for the size of the area (for all three axis),
        // so we can choose if it creates a sphere or not
        this.sphere = sphere;

        this.ruleset = ruleset;

        //Computing the "minor" and "major" coordinates
        int minorX = x - radiusX, minorZ = z - radiusZ;
        int majorX = x + radiusX, majorZ = z + radiusZ;
        this.minorX = minorX; this.minorY = clampWorldY(y - radiusY); this.minorZ = minorZ;
        //Finding the chunk coordinates
        minorX >>= 4; minorZ >>= 4;
        majorX >>= 4; majorZ >>= 4;
        int diffX = (majorX - minorX) + 1, diffZ = (majorZ - minorZ) + 1; //How many chunks we span for X and Z
        chunkArray = new LevelChunk[diffX * diffZ]; //Create our LevelChunk cache (a flattened 2d array)
        chunkCountZ = diffZ; //The width of chunks along the Z axis (used to convert 2d coordinates into array indexes)

        //Compute the diameter
        int diameter = (radius * 2) + 1;
        //Create our word cache (remember! We are using one bit per block, and longs contain 64 bits)
        booleanCache = new long[((diameter * diameter * diameter) / 64) + 1];
        preEval = true; //Set the preEval flag so we can properly fill the cache first cycle
    }
    public LiveConversionArea(Level level, ConversionRuleset.LooseReference ruleset, int x, int y, int z,
                              int radiusX, int radiusY, int radiusZ,
                              double chance, int reeval){
        this.level = level; random = level.random; //Set level variables
        //maxWorld has +minWorld because dimT.height is zero-context
        // so if the minY is a negative value, it is equal to maxY - minY
        // (E.G. maxY for overworld is 320 but dimT.height() = 384
        // because minY = -64, so height + minY = 384 + -64 = 320)
        DimensionType dimT = level.dimensionType();
        minWorld = dimT.minY();
        maxWorld = dimT.height() + minWorld;
        /**/
        //Set argument variables...
        this.x = x; this.y = y; this.z = z;
        this.radiusX = radiusX; this.radiusY = radiusY; this.radiusZ = radiusZ;
        this.chance = chance;
        this.evalAt = reeval;
        //Because this constructor allows different axis sizes for [X,Y,Z], we can NOT set the conversion area to a sphere
        // (or oval) because idfk how to program that.
        this.sphere = false;

        this.ruleset = ruleset;

        //Computing the "minor" and "major" coordinates
        int minorX = x - radiusX, minorZ = z - radiusZ;
        int majorX = x + radiusX, majorZ = z + radiusZ;
        this.minorX = minorX; this.minorY = y - radiusY; this.minorZ = minorZ;
        //Finding the chunk coordinates
        minorX >>= 4; minorZ >>= 4;
        majorX >>= 4; majorZ >>= 4;
        int diffX = (majorX - minorX) + 1, diffZ = (majorZ - minorZ) + 1; //How many chunks we span for X and Z
        chunkArray = new LevelChunk[diffX * diffZ]; //Create our LevelChunk cache (a flattened 2d array)
        chunkCountZ = diffZ; //The width of chunks along the Z axis (used to convert 2d coordinates into array indexes)

        //Compute the diameters
        int diameterX = (radiusX * 2) + 1,
                diameterY = (radiusY * 2) + 1,
                diameterZ = (radiusZ * 2) + 1;
        //Create our word cache (remember! We are using one bit per block, and longs contain 64 bits)
        booleanCache = new long[((diameterX * diameterY * diameterZ) / 64) + 1];
        preEval = true; //Set the preEval flag so we can properly fill the cache first cycle
    }

    public int x, y, z;
    public int minorX, minorY, minorZ;
    public int radiusX, radiusY, radiusZ;
    public double chance;

    public boolean sphere;

    public RandomSource random;

    public ConversionRuleset.LooseReference ruleset;

    public Level level;
    public LevelChunk activeChunk;
    public LevelChunkSection activeSection;
    public void replaceLevel(Level newLevel){
        this.level = newLevel;
        this.random = level.random;
        DimensionType dimT = level.dimensionType();
        minWorld = dimT.minY();
        maxWorld = dimT.height() + minWorld;
        Arrays.fill(chunkArray, null);
    }
    public void adjustBounds(int x, int y, int z, int radiusX, int radiusY, int radiusZ,
                             boolean alsoReplaceLevel, @Nullable Level level){
        int oldX = this.x, oldY = this.y, oldZ = this.z;
        if (oldX == x && oldY == y && oldZ == z) return;
        this.x = x; this.y = y; this.z = z;

        if (alsoReplaceLevel) replaceLevel(level);

        this.sphere = false;

        int minorX = x - radiusX, minorZ = z - radiusZ;
        int majorX = x + radiusX, majorZ = z + radiusZ;
        this.minorX = minorX; this.minorY = clampWorldY(y - radiusY); this.minorZ = minorZ;
        minorX >>= 4; minorZ >>= 4;
        majorX >>= 4; majorZ >>= 4;
        int diffX = (majorX - minorX) + 1, diffZ = (majorZ - minorZ) + 1;
        chunkArray = new LevelChunk[diffX * diffZ];
        chunkCountZ = diffZ;

        int diameterX = (radiusX * 2) + 1,
                diameterY = (radiusY * 2) + 1,
                diameterZ = (radiusZ * 2) + 1;
        booleanCache = new long[((diameterX * diameterY * diameterZ) / 64) + 1];
        preEval = true;
    }
    public void adjustBounds(int x, int y, int z, int radius, boolean sphere,
                             boolean alsoReplaceLevel, @Nullable Level level){
        int oldX = this.x, oldY = this.y, oldZ = this.z;
        if (oldX == x && oldY == y && oldZ == z) return;
        this.x = x; this.y = y; this.z = z;

        if (alsoReplaceLevel) replaceLevel(level);

        this.sphere = sphere;

        int minorX = x - radiusX, minorZ = z - radiusZ;
        int majorX = x + radiusX, majorZ = z + radiusZ;
        this.minorX = minorX; this.minorY = clampWorldY(y - radiusY); this.minorZ = minorZ;
        minorX >>= 4; minorZ >>= 4;
        majorX >>= 4; majorZ >>= 4;
        int diffX = (majorX - minorX) + 1, diffZ = (majorZ - minorZ) + 1;
        chunkArray = new LevelChunk[diffX * diffZ];
        chunkCountZ = diffZ;

        int diameter = (radius * 2) + 1;
        booleanCache = new long[((diameter * diameter * diameter) / 64) + 1];
        preEval = true;
    }

    public int chunkCountZ;
    public LevelChunk[] chunkArray;
    public LevelChunk getChunk(int relativeX, int relativeZ){
        int arrayIndex = (relativeX * chunkCountZ) + relativeZ;
        LevelChunk chunk = chunkArray[arrayIndex];
        if (chunk == null){
            int chunkX = (minorX >> 4) + relativeX,
                    chunkZ = (minorZ >> 4) + relativeZ;
            chunk = chunkArray[arrayIndex] = (LevelChunk)level.getChunk(chunkX, chunkZ, ChunkStatus.FULL, true);
        }
        return chunk;
    }

    public boolean preEval;
    public int evalCycle = 0;
    public int evalAt;
    long[] booleanCache;

    public void tick(){
        if (preEval) evaluateStatusOfAll();
        else {
            //We don't want to refresh the cache every cycle because that defeats the point, so we only refresh it every N cycles
            if (evalCycle++ == evalAt) evalCycle = 0;
            convertCycle();
        }
    }

    public void evaluateStatusOfAll() {
        int evalCount = 0;
        //We need to clamp the world Y so it doesn't extend out of the build limit
        int xMax = minorX + (radiusX * 2),
                yMax = clampWorldY(minorY + (radiusY * 2)), /*<--*/
                zMax = minorZ + (radiusZ * 2);

        int chunkX = 0, chunkZ;
        //Corrective-- the for loop attempts to step forward if it thinks
        // it crosses a line, but it will incorrectly jump if the minor is
        // at relative 0, so this offsets it to preemptively recorrect it
        if (minorX % 16 == 0) chunkX--;
        //Preempting the Z axis externally is impossible due to how it is nested,
        // so instead set a flag to reference in-loop
        boolean overcorrectZ = minorZ % 16 == 0;

        //Get our first word and prepare the ink [0000...0001]
        long word = booleanCache[0], ink = 1L;
        for (int cX = minorX; cX <= xMax; cX++){
            chunkZ = 0;
            if (cX % 16 == 0) chunkX++;
            activeChunk = getChunk(chunkX, chunkZ); //Set our active chunk variables...
            activeSection = getSection(minorY); /**/
            for (int cY = minorY; cY <= yMax; cY++){
                if (chunkZ != 0) {
                    //If last cycle we changed the chunk Z coordinate,
                    // reset to zero and refresh the active chunk variables...
                    chunkZ = 0;
                    activeChunk = getChunk(chunkX, chunkZ);
                    activeSection = getSection(cY);
                }
                //...otherwise, if we cross a section boundary, update JUST the section variable
                else if (cY % 16 == 0) activeSection = getSection(cY);

                for (int cZ = minorZ; cZ <= zMax; cZ++) {
                    //Look! It's that Z axis overcorrecting flag we set before! :)
                    if (overcorrectZ && cZ == minorZ) chunkZ--;
                    if (cZ % 16 == 0){
                        //If we cross Z chunk boundaries, update relevant variables...
                        chunkZ++;
                        activeChunk = getChunk(chunkX, chunkZ);
                        activeSection = getSection(cY);
                    }
                    //If we've evaluated (a multiple of) 64 blocks, write to the cache and update the current word and ink
                    if (evalCount % 64 == 0) {
                        int index = evalCount >> 6; //2^6 is 64, so this gets the effective index for the word in the cache
                        //Note that we don't want to write to the cache if we haven't actually checked anything
                        // This if block would fire on the first cycle but that would cause an out-of-bounds exception because
                        // the index would be 0, so it would attempt to access index -1
                        if (evalCount != 0) booleanCache[index - 1] = word;
                        word = booleanCache[index]; //Grab the next word in the cache...
                        ink = 1L; //...and reset the ink
                    }
                    //Check if we are within the bounds of the sphere (or if sphere is just disabled) and if the block is convertable
                    // (note that this method merely fills the cache, doesn't actually do any converting)
                    if (sphereCheck(cX, cY, cZ) && isBlockConvertible(toChunkContext(cX), toChunkContext(cY), toChunkContext(cZ))){
                        word |= ink; //Write to the active word
                    }
                    //After all of that, increment the ink (E.G. [00...01] to [00...10]) and update the eval count
                    ink <<= 1;
                    evalCount++;
                }
            }
        }

        //Finally, write the last word (the nested method only writes when it moves to the next word,
        // but as it would never reach a word after the bounds of the cache, we have to manually write the last word)
        booleanCache[evalCount >> 6] = word;
        preEval = false; //...and finally set the preEval flag to false, so this doesn't get called again
    }

    public void convertCycle() {
        //Are we gonna reevaluate invalidated blocks this cycle?
        boolean reeval = evalCycle == evalAt;
        if (!reeval){
            //If the cache is ENTIRELY empty AND we aren't reevaluating the cache, just don't even bother.
            boolean flag = true;
            for (long w : booleanCache) {
                if (w != 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) return;
        }

        //Amount of blocks we've evaluated so far,
        // used to keep track of bit/word index in the cache
        int evalCount = 0;
        //We need to clamp the world Y so it doesn't extend out of the build limit
        int xMax = minorX + (radiusX * 2),
                yMax = clampWorldY(minorY + (radiusY * 2)), /**/
                zMax = minorZ + (radiusZ * 2);

        int chunkX = 0, chunkZ;
        //Corrective-- the for loop attempts to step forward if it thinks
        // it crosses a line, but it will incorrectly jump if the minor is
        // at relative 0, so this offsets it to preemptively recorrect it
        if (minorX % 16 == 0) chunkX--;
        //Preempting the Z axis externally is impossible due to how it is nested,
        // so instead set a flag to reference in-loop
        boolean overcorrectZ = minorZ % 16 == 0;

        //Define and access the first "word" in the cache,
        // as well as the "ink" to use when read/writing
        long word = booleanCache[0], ink = 1L;
        for (int cX = minorX; cX <= xMax; cX++){
            chunkZ = 0; //Set chunkZ to 0 every cycle
            //if we have crossed a chunk border, update the x relative
            if (cX % 16 == 0) chunkX++;
            //Update both active chunk references
            // this could probably be improved with an if check
            // to only reassign if we cross any chunk...
            activeChunk = getChunk(chunkX, chunkZ); /**/
            activeSection = getSection(minorY); /**/
            for (int cY = minorY; cY <= yMax; cY++){
                //^^ cycle up Y axis, vv then reassign evaluated section if we cross
                if (chunkZ != 0) {
                    chunkZ = 0;
                    activeChunk = getChunk(chunkX, chunkZ);
                    activeSection = getSection(cY);
                } else if (cY % 16 == 0) activeSection = getSection(cY);
                for (int cZ = minorZ; cZ <= zMax; cZ++) {
                    //^^ cycle up Z axis, vv preemptively correct axis if needed
                    if (overcorrectZ && cZ == minorZ) chunkZ--;
                    //If we cross chunk boundaries along the Z axis...
                    if (cZ % 16 == 0){
                        //...update all relevant variables
                        chunkZ++;
                        activeChunk = getChunk(chunkX, chunkZ);
                        activeSection = getSection(cY);
                    }
                    //If we've evaluated an entire word
                    if (evalCount % 64 == 0) {
                        //get the index of the next word
                        int index = evalCount >> 6;
                        //store the previously written to word in the cache
                        // (if statement to prevent accessing index -1)
                        if (evalCount != 0) booleanCache[index - 1] = word;
                        word = booleanCache[index]; //Grab the new word...
                        ink = 1L; //...and reset the ink
                    }
                    //If our wanted bit (as defined by the mask) is 1, AND it meets rng...
                    if ((word & ink) != 0){
                        //(Random chance check is NOT merged with the bit check
                        // because we don't want to reeval this block
                        // if it doesn't get converted just because of random chance)
                        if (chance == 1 || random.nextDouble() <= chance) {
                            convertBlock(cX, cY, cZ); //...convert the block...
                            word &= ~ink; //...and update the cache
                        }
                    } else /*...otherwise,*/ if (reeval && sphereCheck(cX, cY, cZ)
                            && isBlockConvertible(toChunkContext(cX), toChunkContext(cY), toChunkContext(cZ))){
                        //^^ check if we are reevaluating this cycle ("reeval")
                        // and if this block is convertible, update the cache if so
                        word |= ink;
                    }
                    ink <<= 1; //Finally, "step" the ink
                    evalCount++; //and update the evaluation count
                }
            }
        }
        //Don't forget to update the last cache word!
        // the method to update the cache is invoked within the for statement
        // whenever we cross a threshold, so we need to manually update the last cache word
        booleanCache[evalCount >> 6] = word;
    }

    public boolean sphereCheck(int worldX, int worldY, int worldZ){
        if (sphere){
            double sqrX, sqrY, sqrZ;
            sqrX = x - worldX; sqrY = y - worldY; sqrZ = z - worldZ;
            sqrX *= sqrX; sqrY *= sqrY; sqrZ *= sqrZ;
            return !(Math.sqrt(sqrX + sqrY + sqrZ) > radiusX);
        }
        return true;
    }
    public boolean isBlockConvertible(int relX, int relY, int relZ){
        BlockState bState = activeSection.getBlockState(relX, relY, relZ);
        if (bState.isAir()) return false;
        else {
            ConversionRuleset ruleset1 = ruleset.get();
            if (ruleset1 == null) return false;
            return ruleset1.hasConvertedForm(bState.getBlock());
        }
    }
    public void convertBlock(int worldX, int worldY, int worldZ){
        int relX = toChunkContext(worldX),
                relY = toChunkContext(worldY),
                relZ = toChunkContext(worldZ);
        BlockState oldState = activeSection.getBlockState(relX, relY, relZ);
        Block block = oldState.getBlock();
        BlockState bState;

        ConversionRuleset ruleset1 = ruleset.get();
        if (ruleset1 != null && (bState = ruleset1.getConverted(block)) != null) {
            BlockPos pos;
            level.setBlock(pos = new BlockPos(worldX, worldY, worldZ), bState, 3);
            level.setBlocksDirty(pos, bState, bState);
            //level.markAndNotifyBlock(temp, activeChunk, bState, bState, 3, 0);
            additionalConversionEffects(pos, relX, relY, relZ, oldState, bState);
        }
    }

    public void additionalConversionEffects(BlockPos bPos, int relX, int relY, int relZ, BlockState oldState, BlockState newState){}

    public static int toChunkContext(int coordinate){
        int remainder = coordinate % 16;
        return remainder + (remainder < 0 ? 16:0);
    }
    //If we try to use a Y value that is outside the build limit, it will crash! We need to clamp our stored values to prevent that.
    public int minWorld, maxWorld;
    public int clampWorldY(int worldY){
        if (worldY < minWorld) return minWorld;
        else if (worldY > maxWorld) return maxWorld;
        return worldY;
    }
    public LevelChunkSection getSection(int worldY){
        return activeChunk.getSection(activeChunk.getSectionIndex(worldY));
    }
    public static String parseLongToBinary(long value, boolean space8){
        String parse = Long.toBinaryString(value);
        int length = parse.length();
        StringBuilder builder = new StringBuilder();
        while (length++ < 64) builder.append("0");
        builder.append(parse);
        if (space8){
            length -= 9;
            for (; length > 0; length -= 8) builder.insert(length, " ");
        }
        return builder.toString();
    }
    private static String bitArrayToString(long[] bits){
        StringBuilder builder = new StringBuilder("[");
        for (long word : bits){
            builder.append(parseLongToBinary(word, true))
                    .append(", ");
        }
        builder.setLength(builder.length() - 2);
        return builder.append("]").toString();
    }
}
