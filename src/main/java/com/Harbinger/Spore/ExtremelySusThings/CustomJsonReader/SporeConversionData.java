package com.Harbinger.Spore.ExtremelySusThings.CustomJsonReader;

import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.stringtemplate.v4.ST;

import java.util.HashMap;
import java.util.Map;

public final class SporeConversionData {

    private static final Map<String, String> BLOCK_CONVERSIONS = new HashMap<>();
    private static final Map<TagKey<Block>, String> TAG_CONVERSIONS = new HashMap<>();

    public static void clear() {
        BLOCK_CONVERSIONS.clear();
        TAG_CONVERSIONS.clear();
    }

    public static void addBlock(String from, String to) {
        BLOCK_CONVERSIONS.put(from, to);
    }

    public static void addTag(TagKey<Block> tag, String to) {
        TAG_CONVERSIONS.put(tag, to);
    }

    public static Map<String,String> getBlockConversions(){return BLOCK_CONVERSIONS;}
    public static Map<TagKey<Block>, String> getTagConversions(){return TAG_CONVERSIONS;}

}
