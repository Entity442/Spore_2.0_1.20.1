package com.Harbinger.Spore.FoliageOptimization;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**Manages all json reloads for the data-driven block conversion.*/
public class ConversionJsonReloadListener extends SimpleJsonResourceReloadListener {
    private static final Logger log = LoggerFactory.getLogger(ConversionJsonReloadListener.class);

    /**Creates a new reload listener unique to your mod, searching in the directory (data/{*}/{mod_id}_conversion_rulesets)
     * @param modID the mod id this reload listener is for. Determines the specific directory to search for valid jsons*/
    public ConversionJsonReloadListener(String modID) {
        super(new Gson(), modID + "_conversion_rulesets");
    }

    /**A static instance of the config string values.
     * Rejoining a world breaks things because it tries to reaccess the config before its properly loaded,
     * so we have to make a static instance here.*/
    public static List<? extends String> configValue;
    @Override
    protected void apply(@NotNull Map<ResourceLocation, JsonElement> jsons,
                         @NotNull ResourceManager resourceManager,
                         @NotNull ProfilerFiller profiler) {
        //Clear out the manager, step the iteration count
        ConversionRuleset.Manager.clearAndStepIteration();
        //And then parse the values from the config
        ConversionRuleset.Manager.add(ConversionRuleset.parseAllFromStringList(configValue, "server_config"));

        //Iterate through all json files
        for (JsonElement element : jsons.values()){
            JsonObject jFile = element.getAsJsonObject();

            //The ruleset this file applies to
            String targetRuleset = jFile.get("ruleset").getAsString();
            JsonArray values = jFile.getAsJsonArray("values");

            //Count the amount of expected entries
            // this isn't very clean, I don't like iterating through the json array twice, but whatever.
            int expectedCount = 0;
            for (JsonElement j : values) expectedCount += j.getAsJsonObject().getAsJsonArray("blocks").size();

            //Arrays to hold our parsed values
            ConversionRuleset.BlockLike<?>[] bases = new ConversionRuleset.BlockLike[expectedCount]; /**/
            BlockState[] convertedStates = new BlockState[expectedCount]; /**/
            //The cursor, effectively the next open index
            int cursor = -1;
            for (JsonElement element1 : values){
                JsonObject jObj = element1.getAsJsonObject();
                //Find the converted end result
                String converted = jObj.get("converted").getAsString();
                ResourceLocation convertedResource = ResourceLocation.tryParse(converted);
                if (convertedResource == null){
                    //Uh oh! not a valid resource location...
                    log.error("[CONVERSION HANDLER-- JSON] FAILED to parse resource location [{}] for 'converted'", converted);
                    continue;
                }
                //Finally get the reference to the converted block
                Optional<Holder.Reference<Block>> optConv = ForgeRegistries.BLOCKS.getDelegate(convertedResource);
                if (optConv.isEmpty()) log.error("[CONVERSION HANDLER-- JSON] Could not find the associated block for the resource location [{}]!", convertedResource);
                else {
                    //json array of all of our string values for the blocks that can be converted
                    JsonArray baseValues = jObj.getAsJsonArray("blocks");
                    for (JsonElement jElementEntry : baseValues) {
                        String stringEntry = jElementEntry.getAsString();
                        //Defer all work to this super sexy helper method
                        ConversionRuleset.BlockLike<?> bLike = ConversionRuleset.parseBlockLikeFromString(stringEntry);
                        if (bLike != null) {
                            //After validating the blocklike, step the cursor, and assign our values to the arrays
                            cursor++;
                            bases[cursor] = bLike;
                            convertedStates[cursor] = optConv.get().get().defaultBlockState();
                        } else log.error("[CONVERSION HANDLER-- JSON] FAILED to parse a valid BlockLike from string value [{}]", stringEntry);
                    }
                }
            }
            //Finally, shave off any empty indexes at the end
            // (could be improved with an if check to prevent this step if all parses were correct, but meh.)
            ConversionRuleset.BlockLike<?>[] bases_delta = new ConversionRuleset.BlockLike[++cursor]; /**/
            BlockState[] convertedStates_delta = new BlockState[cursor]; /**/
            System.arraycopy(bases, 0, bases_delta, 0, cursor); /**/
            System.arraycopy(convertedStates, 0, convertedStates_delta, 0, cursor); /**/

            //Finally, create and add our new ruleset! the add method here will automatically merge rulesets with the same name
            ConversionRuleset.Manager.add(new ConversionRuleset(bases_delta, convertedStates_delta, targetRuleset));
        }
    }
}
