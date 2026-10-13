package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.Decision;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.MatriarchExperimentingEnvironment;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexNeuron;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Sentities.Organoids.Verwa;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.sEvents.MatriarchEventsReader;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Matriarch extends UtilityEntity implements Enemy {
    private static final EntityDataAccessor<Float> ROTATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<BlockPos> LOOK_LOCATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.BLOCK_POS);
    protected final IkMatriarchBody matriarchBody;
    protected final IkMatriarchCoolingTendrils seg1Tentacle1;
    protected final IkMatriarchCoolingTendrils seg1Tentacle2;
    protected final IkMatriarchCoolingTendrils seg1Tentacle3;
    protected final IkMatriarchCoolingTendrils seg2Tentacle1;
    protected final IkMatriarchCoolingTendrils seg2Tentacle2;
    protected final IkMatriarchCoolingTendrils seg2Tentacle3;
    protected final IkMatriarchCoolingTendrils seg2Tentacle4;
    protected final IkMatriarchCoolingTendrils seg2Tentacle5;
    protected final IkMatriarchCoolingTendrils seg3Tentacle1;
    protected final IkMatriarchCoolingTendrils seg3Tentacle2;
    protected final IkMatriarchCoolingTendrils seg3Tentacle3;
    protected final IkMatriarchCoolingTendrils seg3Tentacle4;
    protected final IkMatriarchCoolingTendrils seg3Tentacle5;
    protected final IkMatriarchCoolingTendrils seg4Tentacle1;
    protected final IkMatriarchCoolingTendrils seg4Tentacle2;
    protected final IkMatriarchCoolingTendrils seg4Tentacle3;
    private final MatriarchMultipart[] parts;
    public final List<MatriarchMultipart> tempList = new ArrayList<>();
    public final List<IkMatriarchCoolingTendrils> cooling_tentacles = new ArrayList<>();
    protected final IkMatriarchCoolingTendrils[] coolingTendrils;
    protected final MatriarchOffensiveTentacles[] matriarchOffensiveTentacles;
    public Matriarch(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        int o = 0;
        matriarchBody = new IkMatriarchBody(this,"mainNeck",7,new Vec3(0,2,0),new Vec3(17,13,0));
        tempList.addAll(Arrays.asList(matriarchBody.hitboxes));
        seg1Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],12,++o,new Vec3(0,1,0),new Vec3(-9,2,3));
        seg1Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],13,++o,new Vec3(0,1,0.25),new Vec3(-8,2,0));
        seg1Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],12,++o,new Vec3(0,1,-0.25),new Vec3(-8,2,-3));
        seg2Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],11,++o,new Vec3(0,1,0.5),new Vec3(-7,1,2));
        seg2Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],15,++o,new Vec3(0,1,0),new Vec3(-10,0,0));
        seg2Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],14,++o,new Vec3(0,1,-0.25),new Vec3(-7,3,-2));
        seg2Tentacle4 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],11,++o,new Vec3(0,1,0.5),new Vec3(-8,5,1));
        seg2Tentacle5 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],7,++o,new Vec3(0,1,0.25),new Vec3(-5,7,-1));
        seg3Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],12,++o,new Vec3(0,1,0.25),new Vec3(-5,4,1.5));
        seg3Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],11,++o,new Vec3(0,1,0),new Vec3(-5,6,0));
        seg3Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],12,++o,new Vec3(0,1,-0.25),new Vec3(-5,4,-1.5));
        seg3Tentacle4 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],10,++o,new Vec3(0,1,0.5),new Vec3(2,4,0));
        seg3Tentacle5 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],13,++o,new Vec3(0,1,-0.5),new Vec3(4,4,0));
        seg4Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],8,++o,new Vec3(0,1,0.25),new Vec3(-5,8,3));
        seg4Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],7,++o,new Vec3(0,1,0),new Vec3(-5,8,0));
        seg4Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],9,++o,new Vec3(0,1,-0.25),new Vec3(-5,7,-3));
        parts = tempList.toArray(new MatriarchMultipart[0]);
        coolingTendrils = cooling_tentacles.toArray(new IkMatriarchCoolingTendrils[0]);
        matriarchOffensiveTentacles = new MatriarchOffensiveTentacles[]{
                new MatriarchOffensiveTentacles(this,new Vec3(2,4,2),new Vec3(12,8,12)),
                new MatriarchOffensiveTentacles(this,new Vec3(-2,4,2),new Vec3(-12,8,12)),
                new MatriarchOffensiveTentacles(this,new Vec3(2,4,-2),new Vec3(12,8,-12)),
                new MatriarchOffensiveTentacles(this,new Vec3(-2,4,-2),new Vec3(-12,8,-12)),
                new MatriarchOffensiveTentacles(this,new Vec3(2,2,0),new Vec3(16,8,0)),
                new MatriarchOffensiveTentacles(this,new Vec3(-2,2,0),new Vec3(-16,8,0)),
                new MatriarchOffensiveTentacles(this,new Vec3(0,2,2),new Vec3(0,8,16)),
                new MatriarchOffensiveTentacles(this,new Vec3(0,2,-2),new Vec3(0,8,-16))
        };
        this.setId(ENTITY_COUNTER.getAndAdd(this.parts.length + 1) + 1);
    }
    @Override
    public void setId(int va) {
        super.setId(va);
        for (int i = 0; i < this.parts.length; i++)
            this.parts[i].setId(va + i + 1);
    }
    @Override
    public boolean isMultipartEntity() {
        return true;
    }
    public IkMatriarchCoolingTendrils[] getCoolingTendril(){
        return coolingTendrils;
    }
    public MatriarchOffensiveTentacles[] getMatriarchOffensiveTentacles(){
        return matriarchOffensiveTentacles;
    }

    @Override
    public net.minecraftforge.entity.PartEntity<?>[] getParts() {
        return this.parts;
    }


    
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ROTATION, 0f);
        this.entityData.define(LOOK_LOCATION, BlockPos.ZERO);
    }
    public void setRotation(float val){
        entityData.set(ROTATION,val);
    }
    public float getRotation(){
        return entityData.get(ROTATION);
    }
    public void setLookLocation(BlockPos pos){
        entityData.set(LOOK_LOCATION,pos);
    }
    public BlockPos getLookLocation(){
        return entityData.get(LOOK_LOCATION);
    }
    public IkMatriarchBody getMatriarchBody() {
        return matriarchBody;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }


    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    @Override
    protected void registerGoals() {
        addTargettingGoals();
    }



    public boolean hurt(MatriarchMultipart multipart,DamageSource source, float val) {
        return hurt(source,val);
    }

    @Override
    public boolean shouldRender(double p_20296_, double p_20297_, double p_20298_) {
        return true;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double p_19883_) {
        return true;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.gastgeber_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.gastgeber_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.gastgeber_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 256)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }

    @Override
    public boolean hasLineOfSight(Entity p_147185_) {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround()){
            this.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0, 1, 0));
        }
        for (MatriarchOffensiveTentacles offensiveTentacles : matriarchOffensiveTentacles){
            offensiveTentacles.applyIK();
        }
        matriarchBody.applyIK();
        for (IkMatriarchCoolingTendrils tendrils : coolingTendrils){
            tendrils.applyIK();
        }
        BlockPos pos = getLookLocation();
        if (pos != BlockPos.ZERO){
            handleSpin(pos);
        }
        LivingEntity entity = getTarget();
        if (tickCount % 20 == 0 && entity != null){
            setLookLocation(entity.getOnPos());
        }
        if (tickCount % 200 == 0 && entity == null){
            Vec3 vec3 = Utilities.generatePositionAway(this.position(),8);
            BlockPos pos1 = new BlockPos((int) vec3.x, (int) vec3.y, (int) vec3.z);
            setLookLocation(pos1);
        }
        if (tickCount % 200 == 0){
            List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class,this.getBoundingBox().inflate(128));
            if (targets.isEmpty()){
                return;
            }
            for(LivingEntity living : targets){
                if (living != null){
                    if (living instanceof ServerPlayer serverPlayer && !serverPlayer.getAbilities().instabuild){
                        spawnAndLearnStuff(serverPlayer);
                    }else {
                        spawnAndLearnStuff(living);
                    }
                }
            }
        }
    }

    @Override
    public boolean addEffect(MobEffectInstance p_147208_, @Nullable Entity p_147209_) {
        return false;
    }

    protected void handleSpin(BlockPos pos) {
        double dx = (pos.getX() + 0.5) - this.getX();
        double dz = (pos.getZ() + 0.5) - this.getZ();
        float targetRotation = (float) (Mth.atan2(-dx, -dz) * (180F / Math.PI));
        float delta = Mth.wrapDegrees(targetRotation - getRotation());
        float step = Mth.clamp(delta, -0.5F, 0.5F);
        setRotation(getRotation() + step);
    }
    public boolean noInfected(LivingEntity living){
        AABB aabb1 = living.getBoundingBox().inflate(8,6,8);
        List<Entity> entities = level().getEntities(living,aabb1,entity -> {return entity.getType().is(MatriarchEventsReader.INFECTED);});
        return entities.size() > 3;
    }
    protected void spawnAndLearnStuff(LivingEntity living){
        String entityId = living.getEncodeId();
        if (entityId == null || entityId.isEmpty()) {
            return;
        }
        if (noInfected(living)){
            return;
        }
        if (!(level() instanceof ServerLevel serverLevel)){
            return;
        }
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
        if (dataStorage.isDataForMobRecorded(entityId, null)) {
            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(entityId,null);
            if (synapse == null){
                return;
            }
            if (synapse.getEffectiveMobs().isEmpty() && synapse.getEffectiveOrganoids().isEmpty()){
                NeocortexNeuron neuron = synapse.getPrimariParent();
                if (neuron != null){
                    neuron.changeNeuron(-30);
                }
            }
            Decision decision = new Decision(synapse.getUuid(),entityId);
            int hordeSize = synapse.getHordeSize();

            BlockPos basePos = living.blockPosition();
            if (basePos.equals(BlockPos.ZERO)) {
                return;
            }
            for (int e = 0; e < hordeSize; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                int cost = Integer.parseInt(mobs[2]);
                summonVerva(mobId,variant,serverLevel,e,hordeSize,basePos);
                decision.addMobs(mobId,variant,cost);
                decision.removeBiomass(cost);
            }
            for (int e = 0; e < hordeSize/2; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                int cost = Integer.parseInt(mobs[2]);
                summonOrganoid(mobId,variant,serverLevel,e,hordeSize,basePos);
                decision.addMobs(mobId,variant,cost);
                decision.removeBiomass(cost);
            }
            dataStorage.addDecision(decision);

        } else {
            if (dataStorage.isTestingAreaAround(entityId)) {
                return;
            } else {
                MatriarchExperimentingEnvironment environment = new MatriarchExperimentingEnvironment(
                        serverLevel.dimension(),
                        living.blockPosition(),
                        entityId
                );
                dataStorage.addNewExperimentArea(environment);
            }
        }
    }
    protected void spawnAndLearnStuff(ServerPlayer living){
        if (noInfected(living)){
            return;
        }
        BlockPos basePos = living.blockPosition();
        if (basePos.equals(BlockPos.ZERO)) {
            return;
        }
        if (!(level() instanceof ServerLevel serverLevel)){
            return;
        }
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
        if (dataStorage.isDataForMobRecorded(null, living.getUUID())) {
            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(null,living.getUUID());
            if (synapse == null){
                return;
            }
            if (synapse.getEffectiveMobs().isEmpty() && synapse.getEffectiveOrganoids().isEmpty()){
                NeocortexNeuron neuron = synapse.getPrimariParent();
                if (neuron != null){
                    neuron.changeNeuron(-30);
                }
            }
            int hordeSize = synapse.getHordeSize();
            for (int e = 0; e < hordeSize; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                summonVerva(mobId,variant,serverLevel,e,hordeSize,basePos);
            }
            for (int e = 0; e < hordeSize/2; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                summonOrganoid(mobId,variant,serverLevel,e,hordeSize,basePos);
            }
        }else {
            if (Math.random() < 0.5f){
                List<? extends String> val = MatriarchConfig.SERVER.advanced.get();
                if (val.isEmpty()){
                    return;
                }
                String string = val.get(random.nextInt(val.size()));
                String[] mutate = string.split("\\|");
                if (mutate.length < 2){
                    return;
                }
                String mobId = mutate[0];
                int variant = Integer.parseInt(mutate[1]);
                summonVerva(mobId,variant,serverLevel,1,1,basePos);
            }else {
                List<? extends String> val = MatriarchConfig.SERVER.organoids.get();
                if (val.isEmpty()){
                    return;
                }
                String string = val.get(random.nextInt(val.size()));
                String[] mutate = string.split("\\|");
                if (mutate.length < 2){
                    return;
                }
                String mobId = mutate[0];
                int variant = Integer.parseInt(mutate[1]);
                summonOrganoid(mobId,variant,serverLevel,1,1,basePos);
            }
        }
    }

    public void summonVerva(String mobId, int variant, ServerLevel serverLevel, int e, int hordeSize, BlockPos basePos){


        Verwa verwa = new Verwa(Sentities.VERVA.get(), serverLevel);
        verwa.setStoredMob(mobId);
        verwa.setStoredVar(variant);
        verwa.tickEmerging();

        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + this.getRandom().nextDouble() * 8;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        verwa.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        serverLevel.addFreshEntity(verwa);
    }
    public void summonOrganoid(String mobId,int variant,ServerLevel serverLevel,int e,int hordeSize,BlockPos basePos){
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
        if (entity instanceof VariantKeeper keeper  && !keeper.isSkinOnly()){
            keeper.setVariant(variant);
        }

        double angle = 2 * Math.PI * e / hordeSize;
        double radius = 2 + this.getRandom().nextDouble() * 4;
        int xOffset = (int) (Math.cos(angle) * radius);
        int zOffset = (int) (Math.sin(angle) * radius);

        BlockPos spawnPos = basePos.offset(xOffset, 0, zOffset);
        entity.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
        serverLevel.addFreshEntity(entity);
    }
}
