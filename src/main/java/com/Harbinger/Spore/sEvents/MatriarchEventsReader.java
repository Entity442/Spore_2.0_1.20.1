package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Sentities.Organoids.Verwa;
import com.Harbinger.Spore.Sentities.Organoids.Womb;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.Spore;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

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
                    if (effect.equals(Seffects.CORROSION.get()) && (event.getEntity().getArmorValue() > 0 || SConfig.SERVER.corrosion.get().contains(event.getEntity().getEncodeId()))){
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
    public static void eraseData(LevelEvent.Unload event){
        MatriarchDataStorage.clearData();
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
                float effectiveness = 0.15f + (event.getAmount() * 0.05f);
                environment.rewardMob(living, effectiveness);

                if (wearsArmor(victim)){
                    environment.setEffectIds("spore:grinding");
                } else if (victim.getArmorValue() > 10){
                    environment.setEffectIds("spore:laceration");
                }
            }
            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.1f;
                environment.punishMob(victim, ineffectiveness);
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
            if (attacker instanceof LivingEntity living && living.getType().is(INFECTED) &&
                    Objects.equals(victim.getEncodeId(), environment.getEntityIds())){

                environment.rewardMob(living, 1f);

                if (Math.random() < 0.2){
                    environment.rewardUnusualMobs();
                }
                environment.lowerSampleSize();

            }

            if (victim.getType().is(INFECTED)){
                float ineffectiveness = 0.5f;
                environment.punishMob(victim, ineffectiveness);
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

        event.getDispatcher().register(Commands.literal(Spore.MODID+":lobotomize")
                .executes(arguments -> {
                    MatriarchDataStorage.clearData();
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID+":matriarch")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)){
                        return 1;
                    }
                    Level level = entity.level();
                    List<Matriarch> matriarches = level.getEntitiesOfClass(Matriarch.class,player.getBoundingBox().inflate(64));
                    for (Matriarch matriarch : matriarches){
                        player.displayClientMessage(Component.literal("........................................"),false);
                        player.displayClientMessage(Component.literal("Targets "+matriarch.getTarget()),false);
                    }
                    return 1;
                }).requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID + ":learn")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)) {
                        return 1;
                    }

                    Level level = entity.level();
                    if (!(level instanceof ServerLevel serverLevel)) {
                        return 1;
                    }

                    // Find nearby Matriarchs
                    List<LivingEntity> matriarches = serverLevel.getEntitiesOfClass(
                            LivingEntity.class,
                            player.getBoundingBox().inflate(32)
                    );

                    if (matriarches.isEmpty()) {
                        player.displayClientMessage(Component.literal("§cNo Mobs found within 32 blocks!"), false);
                        return 1;
                    }

                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
                    boolean foundMatriarch = false;

                    for (LivingEntity living : matriarches) {
                        if (!Utilities.TARGET_SELECTOR.Test(living)) {
                            continue;
                        }

                        foundMatriarch = true;
                        String entityId = living.getEncodeId();

                        if (entityId == null || entityId.isEmpty()) {
                            player.displayClientMessage(Component.literal("§cInvalid entity ID!"), false);
                            continue;
                        }

                        // Check if data exists for this entity
                        if (dataStorage.isDataForMobRecorded(entityId, null)) {
                            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(entityId,null);
                            if (synapse == null){
                                return 1;
                            }
                            int hordeSize = synapse.getHordeSize();
                            player.displayClientMessage(Component.literal(
                                    "§7Horde Size: §f" + hordeSize
                            ), false);



                            BlockPos basePos = living.blockPosition();
                            if (basePos.equals(BlockPos.ZERO)) {
                                player.displayClientMessage(Component.literal("§cMatriarch position is ZERO!"), false);
                                continue;
                            }

                            for (int e = 0; e < hordeSize; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                                if (mobs == null || mobs.length < 2) {
                                    player.displayClientMessage(Component.literal("§cInvalid mob data from decision!"), false);
                                    continue;
                                }
                                summonVerva(mobs,serverLevel,e,hordeSize,player,basePos);
                            }
                            for (int e = 0; e < hordeSize/2; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                                if (mobs == null || mobs.length < 2) {
                                    player.displayClientMessage(Component.literal("§cInvalid organoid data from decision!"), false);
                                    continue;
                                }
                                summonOrganoid(mobs,serverLevel,e,hordeSize,player,basePos);;
                            }

                            break;

                        } else {
                            // No data exists - check if test is running
                            if (dataStorage.isTestingAreaAround(entityId)) {
                                player.displayClientMessage(Component.literal(
                                        "§eTest already running for " + entityId
                                ), false);
                            } else {
                                MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(
                                        serverLevel.dimension(),
                                        living.blockPosition(),
                                        entityId
                                );
                                dataStorage.addNewExperimentArea(environment);
                                player.displayClientMessage(Component.literal(
                                        "§a✅ Created new test environment for " + entityId
                                ), false);
                            }
                        }
                    }

                    if (!foundMatriarch) {
                        player.displayClientMessage(Component.literal(
                                "§cNo valid Matriarchs found nearby!"
                        ), false);
                    }

                    return 1;
                })
                .requires(s -> s.hasPermission(1)));
        event.getDispatcher().register(Commands.literal(Spore.MODID + ":pregnant")
                .executes(arguments -> {
                    Entity entity = arguments.getSource().getEntity();
                    if (!(entity instanceof Player player)) {
                        return 1;
                    }

                    Level level = entity.level();
                    if (!(level instanceof ServerLevel serverLevel)) {
                        return 1;
                    }

                    // Find nearby Matriarchs
                    List<LivingEntity> matriarches = serverLevel.getEntitiesOfClass(
                            LivingEntity.class,
                            player.getBoundingBox().inflate(32)
                    );

                    if (matriarches.isEmpty()) {
                        player.displayClientMessage(Component.literal("§cNo Mobs found within 32 blocks!"), false);
                        return 1;
                    }

                    MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
                    boolean foundMatriarch = false;

                    for (LivingEntity living : matriarches) {
                        if (!Utilities.TARGET_SELECTOR.Test(living)) {
                            continue;
                        }

                        foundMatriarch = true;
                        String entityId = living.getEncodeId();

                        if (entityId == null || entityId.isEmpty()) {
                            player.displayClientMessage(Component.literal("§cInvalid entity ID!"), false);
                            continue;
                        }
                        if (dataStorage.isDataForMobRecorded(entityId, null)) {
                            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(entityId,null);
                            if (synapse == null){
                                return 1;
                            }
                            int hordeSize = synapse.getHordeSize();
                            List<String> ids = new ArrayList<>();
                            Womb womb = new Womb(Sentities.RECONSTRUCTOR.get(), serverLevel);
                            for (int e = 0; e < hordeSize; e++) {
                                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ATTRIBUTES);
                                if (mobs == null || mobs.length < 1) {
                                    player.displayClientMessage(Component.literal("§cInvalid mob data from decision!"), false);
                                    continue;
                                }
                                womb.addMutation(mobs[0]);
                                ids.add(mobs[0]);
                            }
                            womb.tickEmerging();
                            womb.setPos(player.getX() + 0.5, player.getY(), player.getZ() + 0.5);

                            serverLevel.addFreshEntity(womb);
                            player.displayClientMessage(Component.literal(
                                    "§7Selected Attributes: §f"
                            ), false);
                            for (String string : ids){
                                player.displayClientMessage(Component.literal("§7"+ string +" §f"),false);
                            }
                            break;

                        }
                    }

                    if (!foundMatriarch) {
                        player.displayClientMessage(Component.literal(
                                "§cNo valid Matriarchs found nearby!"
                        ), false);
                    }

                    return 1;
                })
                .requires(s -> s.hasPermission(1)));

    }

    public static void summonVerva(String[] mobs,ServerLevel serverLevel,int e,int hordeSize,Player player,BlockPos basePos){
        String mobId = mobs[0];
        int variant = Integer.parseInt(mobs[1]);

        // Create the entity
        Verwa verwa = new Verwa(Sentities.VERVA.get(), serverLevel);
        verwa.setStoredMob(mobId);
        verwa.setStoredVar(variant);
        verwa.tickEmerging();

        // ✅ Spread them around the Matriarch
        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + player.getRandom().nextDouble() * 8;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        verwa.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        // Add to world
        serverLevel.addFreshEntity(verwa);
        player.displayClientMessage(Component.literal(
                "§7Selected Mob: §f" + mobs[0] + " (Variant: " + mobs[1] + ")"
        ), false);
    }
    public static void summonOrganoid(String[] mobs,ServerLevel serverLevel,int e,int hordeSize,Player player,BlockPos basePos){
        String mobId = mobs[0];
        int variant = Integer.parseInt(mobs[1]);
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(mobId));
        if (type == null){
            return;
        }
        Entity entity = type.create(serverLevel);
        if (entity == null){
            return;
        }
        if (entity instanceof Organoid organoid){
            organoid.tickEmerging();
        }
        if (entity instanceof VariantKeeper keeper){
            keeper.setVariant(variant);
        }

        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + player.getRandom().nextDouble() * 4;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        entity.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
        serverLevel.addFreshEntity(entity);
        player.displayClientMessage(Component.literal(
                "§7Selected Mob: §f" + mobs[0] + " (Variant: " + mobs[1] + ")"
        ), false);
    }
}
