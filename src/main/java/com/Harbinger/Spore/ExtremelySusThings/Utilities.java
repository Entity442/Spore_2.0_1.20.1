package com.Harbinger.Spore.ExtremelySusThings;

import com.Harbinger.Spore.Core.SAttributes;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sblocks;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.TrueCalamity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Utilities {
    public static void explodeCircle(ServerLevel level, Entity owner, BlockPos pos, double range, float damage,double blockHardness,Predicate<Entity> predicate) {
        explodeCircle(level,owner,pos,range,damage, ParticleTypes.EXPLOSION_EMITTER,false,blockHardness,predicate);
    }

    public static void explodeCircle(ServerLevel level, Entity owner, BlockPos pos, double range, float damage, ParticleOptions particleTypes, boolean dropItems,double blockHardness,Predicate<Entity> predicate){
        for(int i = 0; i <= 2*range; ++i) {
            for(int j = 0; j <= 2*range; ++j) {
                for(int k = 0; k <= 2*range; ++k) {
                    double distance = Mth.sqrt((float) ((i-range)*(i-range) + (j-range)*(j-range) + (k-range)*(k-range)));
                    if (Math.abs(i) != 2 || Math.abs(j) != 2 || Math.abs(k) != 2) {
                        if (distance<range+(0.5)){
                            BlockPos blockpos = pos.offset( i-(int)range,j-(int)range,k-(int)range);
                            RandomSource source = RandomSource.create();
                            BlockState state = level.getBlockState(blockpos);
                            double hardness = state.getDestroySpeed(level,blockpos);
                            boolean works = hardness <= 1 || Math.random() < (1 - (hardness * 0.2));
                            if (works && (hardness <= blockHardness && hardness >=0) && net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(level, owner)){
                                level.removeBlock(blockpos,dropItems);
                                if (Math.random() < 0.3){
                                    float value = source.nextFloat() * 0.05f;
                                    level.sendParticles(particleTypes,blockpos.getX(),blockpos.getY(),blockpos.getZ(),1,value,0,value,1);
                                }
                            }
                          }}}}}
        AABB searchbox = AABB.ofSize(new Vec3(pos.getX(), pos.getY(), pos.getZ()), range*2, range*2, range*2);
        List<Entity> entities = level.getEntities(owner,searchbox, predicate);
        for (Entity entity : entities){
            entity.hurt(level.damageSources().mobAttack((LivingEntity) owner),damage);
        }
        level.playSound(null,pos, SoundEvents.GENERIC_EXPLODE, SoundSource.BLOCKS);
    }
    public static void convertBlocks(ServerLevel level, Entity owner, BlockPos pos, double range, BlockState state){
        for(int i = 0; i <= 2*range; ++i) {
            for(int j = 0; j <= 2*range; ++j) {
                for(int k = 0; k <= 2*range; ++k) {
                    double distance = Mth.sqrt((float) ((i-range)*(i-range) + (j-range)*(j-range) + (k-range)*(k-range)));
                    if (Math.abs(i) != 2 || Math.abs(j) != 2 || Math.abs(k) != 2) {
                        if (distance<range+(0.5)){
                            BlockPos blockpos = pos.offset( i-(int)range,j-(int)range,k-(int)range);
                            if (net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(level, owner) && Math.random() < 0.2f){
                                if (level.getBlockState(blockpos).isAir() && level.getBlockState(blockpos.below()).isSolidRender(level,blockpos)){
                                    level.setBlock(blockpos,state,3);
                                }
                            }
                        }}}}}
    }
    public static void spreadBile(ServerLevel level, Entity owner, BlockPos pos, double range){
        for(int i = 0; i <= 2*range; ++i) {
            for(int j = 0; j <= 2*range; ++j) {
                for(int k = 0; k <= 2*range; ++k) {
                    double distance = Mth.sqrt((float) ((i-range)*(i-range) + (j-range)*(j-range) + (k-range)*(k-range)));
                    if (Math.abs(i) != 2 || Math.abs(j) != 2 || Math.abs(k) != 2) {
                        if (distance<range+(0.5)){
                            BlockPos blockpos = pos.offset( i-(int)range,j-(int)range,k-(int)range);
                            if (net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(level, owner) && Math.random() < 0.3){
                                if (level.getBlockState(blockpos).isAir() && level.getBlockState(blockpos.below()).isSolidRender(level,blockpos)){
                                    Block block = Sblocks.BILE.get();
                                    level.setBlock(blockpos, block.defaultBlockState().setValue(LiquidBlock.LEVEL,8),3);
                                    level.updateNeighborsAt(blockpos, block);
                                }
                            }
                        }}}}}
    }

    public static final Predicate<LivingEntity> TARGET_SELECTOR_PREDICATE = (entity) -> {
        if (entity instanceof UtilityEntity || entity instanceof TrueCalamity){
            return false;
        }else if ((entity instanceof AbstractFish || entity instanceof Animal) && !SConfig.SERVER.at_an.get()){
            return false;
        }else if (!SConfig.SERVER.blacklist.get().isEmpty()){
            for(String string : SConfig.SERVER.blacklist.get()){
                if (string.endsWith(":") && entity.getEncodeId() != null){
                    String[] mod = string.split(":");
                    String[] iterations = entity.getEncodeId().split(":");
                    if (Objects.equals(mod[0], iterations[0])){
                        return false;
                    }
                }
            }
            return !SConfig.SERVER.blacklist.get().contains(entity.getEncodeId());
        }
        return true;
    };
    public static BooleanCache<LivingEntity> TARGET_SELECTOR = new BooleanCache<>(8, TARGET_SELECTOR_PREDICATE);

    public static List<Item> helmetList(){
        List<Item> values = new ArrayList<>();
        for (String string : SConfig.SERVER.gas_masks.get()){
            Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(string));
            if (item != null){
                values.add(item);
            }
        }
        return values;
    }
    public static List<Item> helmetMentalList(){
        List<Item> values = new ArrayList<>();
        for (String string : SConfig.SERVER.mental_masks.get()){
            Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(string));
            if (item != null){
                values.add(item);
            }
        }
        return values;
    }

    public static final TagKey<Block> biomass = Objects.requireNonNull(ForgeRegistries.BLOCKS.tags()).getTag(BlockTags.create(new ResourceLocation("spore:biomass_to_membrane"))).getKey();

    public static Vec3 generatePositionAway(Vec3 origin, double distance) {
        Random random = new Random();
        double theta = random.nextDouble() * 2 * Math.PI; // Random angle around the z-axis (0 to 2π)
        double phi = Math.acos(2 * random.nextDouble() - 1); // Random angle from the z-axis (0 to π)
        // Convert spherical coordinates to Cartesian coordinates for the offset
        double offsetX = Math.sin(phi) * Math.cos(theta) * distance;
        double offsetY = Math.sin(phi) * Math.sin(theta) * distance;
        double offsetZ = Math.cos(phi) * distance;
        // Generate the new position
        return new Vec3(origin.x + offsetX, origin.y + offsetY,origin.z + offsetZ);
    }
    public static Vec3 generatePositionAwayCY(Vec3 origin, double distance) {
        Random random = new Random();
        double theta = random.nextDouble() * 2 * Math.PI; // Random angle around the z-axis (0 to 2π)
        double phi = Math.acos(2 * random.nextDouble() - 1); // Random angle from the z-axis (0 to π)
        double offsetX = Math.sin(phi) * Math.cos(theta) * distance;
        double offsetZ = Math.cos(phi) * distance;
        return new Vec3(origin.x + offsetX, origin.y,origin.z + offsetZ);
    }

    public static List<Item> getItemsFromTag(String namespace, String tagName) {
        TagKey<Item> tagKey = TagKey.create(BuiltInRegistries.ITEM.key(), new ResourceLocation(namespace, tagName));
        return BuiltInRegistries.ITEM.getTag(tagKey)
                .map(holderSet -> holderSet.stream().map(Holder::value).collect(Collectors.toList()))
                .orElse(List.of());  // Return an empty list if no items are found
    }
    public static List<Block> getBlocksFromTag(TagKey<Block> tagKey) {
        return BuiltInRegistries.BLOCK.getTag(tagKey)
                .map(holderSet -> holderSet.stream().map(Holder::value).collect(Collectors.toList()))
                .orElse(List.of());
    }

    public static void doCustomModifiersAfterEffects(LivingEntity attacker, LivingEntity victim) {
        if (attacker == null || victim == null) return;

        AttributeInstance corrosion = attacker.getAttribute(SAttributes.CORROSIVES.get());
        if (corrosion != null && corrosion.getValue() >= 1) {
            int level = (int) corrosion.getValue() - 1;
            victim.addEffect(new MobEffectInstance(Seffects.CORROSION.get(), 300, level), attacker);
        }

        AttributeInstance toxic = attacker.getAttribute(SAttributes.TOXICITY.get());
        if (toxic != null && toxic.getValue() >= 1) {
            int level = (int) toxic.getValue() - 1;
            victim.addEffect(new MobEffectInstance(MobEffects.POISON, 400, level), attacker);
            if (level >= 5){
                victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 400, level - 5), attacker);
            }
        }

        AttributeInstance local = attacker.getAttribute(SAttributes.LOCALIZATION.get());
        if (local != null && local.getValue() >= 1) {
            int level = (int) local.getValue() - 1;
            victim.addEffect(new MobEffectInstance(Seffects.MARKER.get(), 600, level), attacker);
        }

        AttributeInstance grind = attacker.getAttribute(SAttributes.GRINDING.get());
        if (grind != null && grind.getValue() >= 1) {
            double level = grind.getValue();
            victim.getArmorSlots().forEach(itemStack -> {
                itemStack.setDamageValue(itemStack.getDamageValue() + (int) (10 * level));
            });
        }
    }

    public static int mixColors(Map<Integer, Float> colorsAndWeights) {
        float totalWeight = 0f;
        float r = 0f;
        float g = 0f;
        float b = 0f;

        for (Map.Entry<Integer, Float> entry : colorsAndWeights.entrySet()) {
            int color = entry.getKey();
            float weight = entry.getValue();

            r += ((color >> 16) & 0xFF) * weight;
            g += ((color >> 8) & 0xFF) * weight;
            b += (color & 0xFF) * weight;

            totalWeight += weight;
        }

        if (totalWeight == 0) {
            return 0xFFFFFF; // default to white if no colors
        }

        r /= totalWeight;
        g /= totalWeight;
        b /= totalWeight;

        int finalColor = ((int) r << 16) | ((int) g << 8) | (int) b;
        return finalColor;
    }
}
