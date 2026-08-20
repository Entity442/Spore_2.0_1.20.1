package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Spore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Collection;

@Mod.EventBusSubscriber
public class MatriarchEventsReader {
    public static final TagKey<EntityType<?>> INFECTED = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(Spore.MODID,"fungus_entities"));
    static int tick = 0;
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            tick++;
            MatriarchDataStorage.tickTesting();
            if (tick % 40 == 0){
                MatriarchDataStorage.tickNeurons();
                MatriarchDataStorage.tickSynapses();
            }
        }
    }
    @SubscribeEvent
    public static void EffectReader(MobEffectEvent.Applicable event){
        MobEffectInstance instance = event.getEffectInstance();
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null){
            if (instance.getEffect().isBeneficial() && event.getEntity().getType().is(INFECTED)){
                environment.rewardSupportMobs();
            }
            if (!instance.getEffect().isBeneficial() && Utilities.TARGET_SELECTOR.Test(event.getEntity())){
                environment.rewardToxicMobs();
            }
        }
    }
    @SubscribeEvent
    public static void ProjectileReader(ProjectileImpactEvent event) {
        Entity living = event.getEntity();
        if (living == null){
            return;
        }
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null && living.getType().is(INFECTED)){
            environment.rewardRangedMobs();
        }
    }
    @SubscribeEvent
    public static void DamageReader(LivingDamageEvent event) {
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null){
            Entity attacker = event.getSource().getEntity();
            LivingEntity victim = event.getEntity();
            if (event.getSource().is(DamageTypes.ON_FIRE) && Utilities.TARGET_SELECTOR.Test(victim)){
                environment.rewardFireMobs();
            }
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
                environment.rewardMob(living,0.15f);
            }
            if (victim.getType().is(INFECTED)){
                environment.punishMob(victim,0.1f);
            }
        }
    }
    @SubscribeEvent
    public static void DeathReader(LivingDeathEvent event) {
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        if (environment != null){
            Entity attacker = event.getSource().getEntity();
            LivingEntity victim = event.getEntity();
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED)){
                environment.rewardMob(living,0.2f);
                environment.rewardUnusualMobs();
                environment.finishTesting();
            }
            if (victim.getType().is(INFECTED)){
                environment.punishMob(victim,0.4f);
            }
        }
    }
    public static MatriarchExperimentingEnvironment isExperimentingArea(BlockPos pos){
        Collection<MatriarchExperimentingEnvironment> environments = MatriarchDataStorage.getExperimentingEnvironmentMap();
        if (environments.isEmpty()){
            return null;
        }else {
            for (MatriarchExperimentingEnvironment environment : environments){
                int x = Math.abs(pos.getX()) - Math.abs(environment.getBlockPos().getX());
                int z = Math.abs(pos.getZ()) - Math.abs(environment.getBlockPos().getZ());
                if (Math.abs(x) <= 48 && Math.abs(z) <= 48){
                    return environment;
                }
            }
        }

        return null;
    }
}
