package com.Harbinger.Spore.FoliageOptimization;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**Holds a list of blocks and their converted counterparts in a convenient place.
 * Not to be confused with {@link FoliageRuleset}.
 * <p>See: {@link ConversionJsonReloadListener}</p>*/
public class ConversionRuleset {
    private static final Logger log = LoggerFactory.getLogger(ConversionRuleset.class);

    /**Manager class to hold all registered rulesets
     * and help ensure that all {@link LooseReference}s are properly up to date whenever a json reload fires.
     * <p>See: {@link LooseReference}, {@link ConversionJsonReloadListener}</p>*/
    public static class Manager{


        /**Clears out the current array of rulesets and step the iteration counter to keep track of reloads
         *<P>Should ONLY be invoked whenever a json reload occurs, or else all loose references will return null
         *due to an empy array and no valid matches</P>*/
        public static void clearAndStepIteration(){
            clean();
            iteration++;
        }

        /**Helper method to clear out the array of rulesets for json reloads*/
        public static void clean(){
            cursor = 0;
            Arrays.fill(rulesets, null);
        }
        /**A package-private variable keeping rough track of the current json reload iteration.
         * Used solely by {@link LooseReference}s to lazily refresh their references as needed.
         * <p>See: {@link Manager#currentIteration()}, {@link LooseReference}</p>*/
        static int iteration = 0;
        /**Retrieves the value of the package-private {@link Manager#iteration} variable.
         * Keeps rough track of the current json reload iteration
         * @return the current json reload iteration, used mainly by {@link LooseReference}s to ensure accurate references*/
        public static int currentIteration(){return iteration;}

        /**Next valid empty index in the {@link Manager#rulesets} array. Is also effectively the amount of entries of the array.
         * <p>Package-private.</p>*/
        static int cursor = 0;
        /**All of the currently searchable rulesets. This array is cleared frequently whenever the conversion jsons reload.
         * <p>See: {@link ConversionJsonReloadListener}, {@link Manager#find(String)}</p>*/
        public static ConversionRuleset[] rulesets = new ConversionRuleset[0];

        /** Retrieves the ruleset with a matching name, or {@code null} if not present
         * @param name the name of the ruleset to search for
         * @return the ruleset with a matching name*/
        public static @Nullable ConversionRuleset find(String name){
            for (ConversionRuleset ruleset : rulesets) if (ruleset.name.equals(name)) return ruleset;
            return null;
        }

        /**Returns the numerical index of the ruleset with the supplied name, or {@code -1} if not present
         * @param name the name of the ruleset to search for
         * @return the numerical index of the ruleset with the supplied name, or {@code -1} if not present
         */
        public static int indexOf(String name){
            for (int i = 0; i < rulesets.length; i++) if (rulesets[i].name.equals(name)) return i;
            return -1;
        }

        /**Adds the supplied ruleset to the {@link Manager#rulesets} array, merging it with any rulesets with identical names if present
         * @param ruleset the ruleset to add and possibly merge*/
        public static void add(ConversionRuleset ruleset){
            if (cursor > 0){
                int i = indexOf(ruleset.name);
                if (i > -1){
                    rulesets[i] = merge(ruleset, rulesets[i]);
                }
            }
            else {
                if (cursor == rulesets.length) {
                    ConversionRuleset[] newArray = new ConversionRuleset[cursor + 1];
                    System.arraycopy(rulesets, 0, newArray, 0, cursor);
                    rulesets = newArray;
                }
                rulesets[cursor++] = ruleset;
            }
        }

        /**Removes the ruleset at the supplied index, shifting all values above it down
         * @param index the index to remove*/
        public static void remove(int index){
            if (index < 0 || index >= cursor) return;
            System.arraycopy(rulesets, index + 1, rulesets, index, (cursor - index));
            cursor--;
        }
    }

    /**Creates a loose, lazy reference to a named ruleset. Loose references are stable between json reloads
     * <p>See: {@link LooseReference}, {@link ConversionJsonReloadListener}</p>
     * @param name the name of the ruleset the resulting loose reference references
     * @return a new {@link LooseReference} of the supplied named ruleset*/
    public static LooseReference loose(String name){
        return new LooseReference(name);
    }
    /**A loose, lazy reference to a given ruleset (by name), stable between conversion reloads.*/
    public static class LooseReference {
        public LooseReference(String name){
            this.rulesetName = name;
            this.lastIteration = -1;
        }
        /**The name of the ruleset this reference points towards.*/
        public String rulesetName;
        /**The last iteration this ruleset was updated.*/
        public int lastIteration;

        /**The {@code @Nullable} ruleset instance, for lazy computation. Protected to prevent accidental direct access.
         * <p>See: {@link LooseReference#get()}</p>*/
        @Nullable protected ConversionRuleset ruleset;

        /**Returns the referenced ruleset this loose reference points towards, or {@code null} if this reference is invalid.
         * Lazily computes the ruleset if null or last computation was during a previous json reload iteration
         * <p>See: {@link ConversionJsonReloadListener}</p>
         * @return the referenced ruleset this loose reference points towards, or {@code null} if this reference is invalid
         */
        public @Nullable ConversionRuleset get(){
            if (Manager.iteration != lastIteration || ruleset == null){
                lastIteration = Manager.iteration;
                ruleset = Manager.find(rulesetName);
            }
            return ruleset;
        }

        /**Forcibly validates the current reference, relocating the referenced ruleset and returning {@code true} if not null
         * @return {@code true} if this loose reference is still valid, otherwise {@code false}*/
        public boolean validateReference(){
            lastIteration = Manager.iteration;
            ruleset = Manager.find(rulesetName);
            return ruleset != null;
        }
    }

    /**Creates a new ruleset from the supplied values.
     * Will throw a warning message if the {@code blocks} argument does not have the same length as {@code blockStates}
     * @param blocks a list of all {@link BlockLike}s that this ruleset has valid converted forms.
     *               Indexes are synced between it and {@code blockStates}, the same index in one will retrieve the associated index of the other
     * @param blockStates a list of all {@link BlockState}s of converted blocks this ruleset has.
     *                    Indexes are synced between it and {@code blocks}, the same index in one will retrieve the associated index of the other
     * @param name the name of this ruleset, allows for it to be searched for and retrieved by name*/
    public ConversionRuleset(BlockLike<?>[] blocks, BlockState[] blockStates, String name) {
        this.blocks = blocks; this.converted = blockStates;
        this.name = name;
        count = blocks.length;
        if (count != blockStates.length){
            log.warn("[RULESET] WARNING! Created a ruleset with an INCONSISTENT amount of conversions! This may cause an error to be thrown. Values: {}", this);
        }
    }

    /**
     * Parses the supplied list of string values into a usable {@link ConversionRuleset}
     * @param values the list of strings (typically retrieved from config)
     * @param rulesetName the name to assign to the ruleset
     * @return the newly created {@link ConversionRuleset} parsed from the values
     */
    public static ConversionRuleset parseAllFromStringList(List<? extends String> values, String rulesetName){
        log.debug("[CONVERSION HANDLER] Parsing all values from config...");

        int expected = values.size(); //How many values we EXPECT to parse...
        //Initializing our arrays...
        BlockLike<?>[] blocksByID_delta = new BlockLike[expected]; /**/
        BlockState[] converted_delta = new BlockState[expected]; /**/
        int index = -1; //Assigning an index (this will be used to figure out how many values were properly parsed)
        for (String string : values) {
            //Cycle through the values and check for the | regex
            if (string.contains("|")) {
                //then split on that regex
                String[] split = string.split("\\|");
                ResourceLocation converted = ResourceLocation.tryParse(split[1]);
                //^^ try to parse the 2nd half into a usable resource location
                if (converted != null) {
                    BlockLike<?> bLike = parseBlockLikeFromString(split[0]);

                    //Grab our resultant blockstate and validate that everything else is a-okay
                    Optional<Holder.Reference<Block>> optConv = ForgeRegistries.BLOCKS.getDelegate(converted);
                    if (bLike == null || optConv.isEmpty())
                        log.error("[CONVERSION HANDLER] FAILED TO PARSE NECESSARY DATA FROM [{}]", string);
                    else{
                        //if everything's chill, put our parsed values into the array and continue
                        index++;
                        blocksByID_delta[index] = bLike;
                        converted_delta[index] = optConv.get().get().defaultBlockState();
                    }
                } else log.error("[CONVERSION HANDLER] FAILED TO PARSE END RESULT: {}", split[1]);
            } else log.error("[CONVERSION HANDLER] INVALID VALUE FOR PARSING: {}", string);
        }
        int count; //How many ACTUALLY got parsed (pretty sure this is just for the println lines but like it's not needed...)
        BlockLike<?>[] blocks = new BlockLike<?>[(count = ++index)];
        BlockState[] converted = new BlockState[index];
        //Shave off any dead space from any failed parses (could be improved with an if-statement but meh.)
        System.arraycopy(blocksByID_delta, 0, blocks, 0, index);
        System.arraycopy(converted_delta, 0, converted, 0, index);

        log.debug("[CONVERSION HANDLER] Parsed [{}] values out of an expected total of [{}]", count, expected);
        log.debug("[CONVERSION HANDLER] blocks {}, converted {}", Arrays.toString(blocks), Arrays.toString(converted));
        return new ConversionRuleset(blocks, converted, rulesetName);
    }

    /**Merges the two supplied rulesets into one.
     * The result adopts the name from the first argument
     * @param priority the first ruleset to merge. Its values are transferred to the same index in the final result.
     *                 Additionally, the final ruleset name of the result is the same as the name for this argument
     * @param c1 the second ruleset to merge. Its values are offset and put at the end of the new ruleset
     * @return a new ruleset with both of their fields merged into one.
     * The result copies the name of the first argument*/
    public static ConversionRuleset merge(ConversionRuleset priority, @Nullable ConversionRuleset c1){
        if (c1 == null) return priority;

        String priorityName = priority.name;
        int newSize = priority.count + c1.count;

        BlockLike<?>[] mergedBlocks = new BlockLike[newSize];
        BlockState[] mergedConverted = new BlockState[newSize];
        System.arraycopy(priority.blocks, 0, mergedBlocks, 0, priority.count);
        System.arraycopy(priority.converted, 0, mergedConverted, 0, priority.count);
        System.arraycopy(c1.blocks, 0, mergedBlocks, priority.count, (newSize - priority.count));
        System.arraycopy(c1.converted, 0, mergedConverted, priority.count, (newSize - priority.count));

        return new ConversionRuleset(mergedBlocks, mergedConverted, priorityName);
    }

    /**Name of the ruleset.*/
    public String name;
    /**The amount of valid conversions this ruleset contains.*/
    public int count;
    /**A list of all {@link BlockLike}s this ruleset had converted forms of.
     * Indexes synced with {@link ConversionRuleset#converted}.*/
    public BlockLike<?>[] blocks;
    /**A list of all {@link BlockState}s of the converted forms this ruleset has.
     * Indexes synced with {@link ConversionRuleset#blocks}.*/
    public BlockState[] converted;

    /**
     * Retrieves the converted blockstate for the given block, if present
     * @param block the block type to convert
     * @return the converted blockstate, if present
     */
    public @Nullable BlockState getConverted(Block block){
        for (int i = 0; i < count; i++){
            if (blocks[i].compare(block)) return converted[i];
        }
        return null;
    }
    /**
     * Checks if the given block has a converted form
     * @param block the block to check for conversion
     * @return {@code true} if there is an associated conversion, {@code false} otherwise
     */
    public boolean hasConvertedForm(Block block){
        for (int i = 0; i < count; i++){
            if (blocks[i].compare(block)) return true;
        }
        return false;
    }

    /**
     * Wrapper class that allows for multiple different types of entries to count as an infectable block.
     * Akin to {@link net.minecraft.world.level.ItemLike}.
     * @param <B> the specific class this wrapper handles.
     */
    public static abstract class BlockLike<B>{
        protected BlockLike(B element){this.element = element;}
        /**The specific element this wrapper holds, for comparison.*/
        protected B element;
        /**
         * Compares the {@link BlockLike#element} to the supplied argument to determine if they are the same block
         * @param b the block to compare the element against
         * @return {@code true} if the argument and the element are the same block
         */
        abstract boolean compare(Block b);
    }

    /**Subclass of {@link BlockLike}, holds a single block instance.*/
    public static class SingletonBlock extends BlockLike<Block>{
        public SingletonBlock(Block element) {super(element);}
        @Override boolean compare(Block b) {return element.equals(b);}

        @Override public String toString() {
            ResourceLocation resource = ForgeRegistries.BLOCKS.getKey(element);
            return "SingletonBlock[" + (resource != null ? resource : "{INVALID}") + "]";
        }
    }
    /**Subclass of {@link BlockLike}, holds a block tag.*/
    public static class BlockTag extends BlockLike<TagKey<Block>>{
        public BlockTag(TagKey<Block> element) {super(element);}
        @Override boolean compare(Block b) {return b.defaultBlockState().is(element);}

        @Override public String toString() {return "BlockTag[#" + element.location() + "]";}
    }
    /**Subclass of {@link BlockLike}, holds a set of blocks.
     * <p>Note that the base {@link BlockLike#element} is always {@code null}.*/
    public static class BlockSet extends BlockLike<BlockLike<?>>{
        public BlockSet(BlockLike<?> ... elements) {
            super(null);
            this.elements = elements;
        }

        /**An array of all valid elements to compare against the {@link BlockLike#compare(Block)} argument.
         * <p>Note that the base {@link BlockLike#element} is always {@code null}.</p>*/
        public BlockLike<?>[] elements;
        @Override boolean compare(Block b) {
            for (BlockLike<?> b1 : elements) if (b1.compare(b)) return true;
            return false;
        }

        @Override public String toString() {
            StringBuilder builder = new StringBuilder("BlockSet[");
            for (BlockLike<?> b : elements){
                builder.append(b).append(", ");
            }
            builder.setLength(builder.length() - 2);
            builder.append("]");
            return builder.toString();
        }
    }

    /**Parses a new block-like from the supplied string. Syntax include:
     * <p>"mod_id:block|mod_id:block" for a singleton block-like, holds a simple block to block conversion</p>
     * "#mod_id:tag|mod_id:block" for a tag block-like, holds a reference to a block tag
     * <p>"({entry1}, {entry2}, ..., {entryN})|mod_id:block" for a set blocklike, holds a list of valid block-like entries</p>
     * @param s the string to parse a block-like from
     * @return a new relevant block-like parsed from the string, or {@code null} if the string is invalid*/
    public static @Nullable BlockLike<?> parseBlockLikeFromString(String s){
        //If our 'base' string is wrapped in between paratheses, this means it's a BlockSet
        if (s.startsWith("(") && s.endsWith(")")){
            int length = s.length();
            s = s.substring(1, length - 1);
            String[] bSetStrings = s.split(", ");

            BlockLike<?>[] parsedBlocks = new BlockLike[bSetStrings.length];
            int valid = 0;
            for (String bSetString : bSetStrings) {
                BlockLike<?> result = ConversionRuleset.parseBlockLikeFromString(bSetString);
                if (result != null) parsedBlocks[valid++] = result;
            }
            //Shortening the array to only be as large as all valid parsed entries, to avoid dead space
            BlockLike<?>[] delta = new BlockLike[valid];
            System.arraycopy(parsedBlocks, 0, delta, 0, valid);
            return new BlockSet(delta);
        }
        //If our string starts with #, then it is a tag-- parse as so.
        // (Note that this wont raise an error if the tag doesn't exist)
        else if (s.startsWith("#")){
            ResourceLocation resource = ResourceLocation.tryParse(s.substring(1));
            TagKey<Block> tag;
            if (resource != null){
                tag = TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), resource);
                return new BlockTag(tag);
            }
        }
        //If it's neither, assume it's just a single block
        else{
            ResourceLocation resource = ResourceLocation.tryParse(s);
            if (resource != null) {
                Optional<Holder.Reference<Block>> opt = ForgeRegistries.BLOCKS.getDelegate(resource);
                if (opt.isPresent()){
                    return new SingletonBlock(opt.get().get());
                }
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("ConversionRuleset(\"" + name + "\"){");
        builder.append(count).append("}[");
        int countB = blocks.length, countC = converted.length;
        for (int i = 0; i < count; i++){
            if (i != 0) builder.append(", ");
            String block = "{EMPTY}"; String state = "{EMPTY}";
            if (i < countB) block = blocks[i].toString();
            if (i < countC){
                ResourceLocation rL = ForgeRegistries.BLOCKS.getKey(converted[i].getBlock());
                if (rL != null) state = rL.toString();
            }
            builder.append(block).append("|").append(state);
        }
        builder.append("]");
        return builder.toString();
    }
}
