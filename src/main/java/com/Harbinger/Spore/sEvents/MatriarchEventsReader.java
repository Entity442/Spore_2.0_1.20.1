package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Spore;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Mod.EventBusSubscriber
public class MatriarchEventsReader {
    public static final TagKey<EntityType<?>> INFECTED = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("spore:fungus_entities"));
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
            MobEffect effect = instance.getEffect();
            if (effect.isBeneficial() && event.getEntity().getType().is(INFECTED)){
                environment.rewardSupportMobs();
            }
            if (!effect.isBeneficial() && Utilities.TARGET_SELECTOR.Test(event.getEntity())){
                environment.rewardToxicMobs();
                if (Math.random() < 0.2){
                    if (effect.equals(Seffects.CORROSION.get())){
                        environment.setEffectIds("spore:corrosives");
                    }
                    if (effect.equals(Seffects.MARKER.get())){
                        environment.setEffectIds("spore:localization");
                    }
                    if (effect.equals(MobEffects.POISON)){
                        environment.setEffectIds("spore:toxicity");
                    }
                }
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
            if (Math.random() < 0.5){
                environment.setEffectIds("spore:ballistic");
            }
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
                if (wearsArmor(victim)){
                    environment.setEffectIds("spore:grinding");
                }else if (victim.getArmorValue() > 10){
                    environment.setEffectIds("spore:laceration");
                }
            }
            if (victim.getType().is(INFECTED)){
                environment.punishMob(victim,0.1f);
                if (event.getAmount() > 10 && Math.random() < 0.2){
                    environment.setEffectIds("spore:rejuvenation");
                }
            }
        }
    }
    public static boolean wearsArmor(LivingEntity living){
        for (ItemStack slot : living.getArmorSlots()){
            if (slot.getItem() instanceof ArmorItem){
                return true;
            }
        }
        return false;
    }
    @SubscribeEvent
    public static void DeathReader(LivingDeathEvent event) {
        MatriarchExperimentingEnvironment environment = isExperimentingArea(event.getEntity().getOnPos());
        LivingEntity victim = event.getEntity();
        if (environment != null){
            Entity attacker = event.getSource().getEntity();
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED) && Objects.equals(victim.getEncodeId(), environment.getEntityIds())){
                environment.rewardMob(living,0.2f);
                if (Math.random() < 0.2){
                    environment.rewardUnusualMobs();
                }
                environment.lowerSampleSize();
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
    @SubscribeEvent
    public static void Command(RegisterCommandsEvent event){
        event.getDispatcher().register(Commands.literal(Spore.MODID+":read_matriarch")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (entity instanceof Player player){
                        for(NeocortexNeuron neuron : MatriarchDataStorage.getNeurologicRequests()){
                            player.displayClientMessage(Component.literal("U"),false);
                            player.displayClientMessage(Component.literal(neuron.getUuid().toString()),false);
                            player.displayClientMessage(Component.literal(neuron.getPriority()+" Priority"),false);
                            player.displayClientMessage(Component.literal(neuron.getLife()+" Life"),false);
                        }
                        for(NeocortexSynapse neuron : MatriarchDataStorage.getSynapticRequests()){
                            player.displayClientMessage(Component.literal("00000000000000000000000000000"),false);
                            player.displayClientMessage(Component.literal(neuron.getUuid().toString()),false);
                            player.displayClientMessage(Component.literal("Horde size "+neuron.getHordeSize()),false);
                            player.displayClientMessage(Component.literal("entity Id "+neuron.getEntityId()),false);
                            player.displayClientMessage(Component.literal("Main Parent "+neuron.getPrimariParent()),false);
                            player.displayClientMessage(Component.literal("Second Parent "+neuron.getSecondaryParent()),false);
                            for(String s : neuron.getEffectiveMobs()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                            player.displayClientMessage(Component.literal("____________"),false);
                            for(String s : neuron.getEffectiveOrganoids()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                            player.displayClientMessage(Component.literal("____________"),false);
                            for(String s : neuron.getEffectiveAttributes()){
                                player.displayClientMessage(Component.literal(s),false);
                            }
                        }
                        player.displayClientMessage(Component.literal("........................................"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getNeurologicRequests().size()+" Neurons"),false);
                        player.displayClientMessage(Component.literal(MatriarchDataStorage.getSynapticRequests().size()+" Synapses"),false);

                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID+":create_test_area")
                .executes(arguments -> {
                    ServerLevel world = arguments.getSource().getLevel();
                    Entity entity = arguments.getSource().getEntity();
                    if (entity == null)
                        entity = FakePlayerFactory.getMinecraft(world);
                    if (!(entity instanceof Player player)){
                        return 1;
                    }
                    RandomSource randomSource = RandomSource.create();
                    List<Entity> entityList = world.getEntities(entity,entity.getBoundingBox().inflate(3));
                    if (entityList.isEmpty()){
                        player.displayClientMessage(Component.literal("Error in finding nearby mobs"),false);
                        return 1;
                    }
                    Entity e = entityList.get(randomSource.nextInt(entityList.size()));
                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(world);
                    dataStorage.addNewExperimentArea(new MatriarchExperimentingEnvironment(world.dimension(),e.getOnPos(),e.getEncodeId()));
                    player.displayClientMessage(Component.literal("Creating testing Area "),false);
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID+":lobotomize")
                .executes(arguments -> {
                    MatriarchDataStorage.clearData();
                    return 1;
                }).requires(s -> s.hasPermission(1)));
    }
}
