package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Damage.SdamageTypes;
import com.Harbinger.Spore.ExtremelySusThings.*;
import com.Harbinger.Spore.ExtremelySusThings.Package.MatriarchSongInitializingPacket;
import com.Harbinger.Spore.ExtremelySusThings.Package.SongInitializingPacket;
import com.Harbinger.Spore.Sentities.*;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.*;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Cradle;
import com.Harbinger.Spore.Sentities.Matriarch.Others.TargetNearestPlayerGoal;
import com.Harbinger.Spore.Sentities.Organoids.Verwa;
import com.Harbinger.Spore.Sentities.Organoids.Womb;
import com.Harbinger.Spore.Sentities.Projectile.ThrownTumor;
import com.Harbinger.Spore.Sentities.Utility.CorpseEntity;
import com.Harbinger.Spore.sEvents.MatriarchEventsReader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.*;

public class Matriarch extends UtilityEntity implements Enemy, ChunkLoaderMob, ArmorPersentageBypass, CasingGenerator {
    public static final double GRAB_RANGE    = 64.0;
    public static final double RANGED_RANGE  = 48.0;
    public static final float MAX_HEAT = 100;
    public static final float OPENING_HEAT = 25;
    public static final float STOP_HEALING_HEAT = 50;
    public static final float STOP_SUMMONING_HEAT = 75;
    public static final int SPAWN_TICK = 200;
    private static final EntityDataAccessor<Float> ROTATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<BlockPos> LOOK_LOCATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.BLOCK_POS);
    public static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> GRABBED_TARGET = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Vector3f> GRABBED_SLOT = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<BlockPos> DOME_SPOT = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.BLOCK_POS);
    public static final EntityDataAccessor<Float> HEAT = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.FLOAT);
    public static final EntityDataAccessor<Integer> SCREAM = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> SPAWN_TICKS = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> DOME_DELAY = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.INT);
    protected final IkMatriarchBody matriarchBody;
    private final IkMatriarchCoolingTendrils Tentacle1;
    private final IkMatriarchCoolingTendrils Tentacle2;
    private final IkMatriarchCoolingTendrils Tentacle3;
    private final IkMatriarchCoolingTendrils Tentacle4;
    private final IkMatriarchCoolingTendrils Tentacle5;
    private final IkMatriarchCoolingTendrils Tentacle6;
    private final IkMatriarchCoolingTendrils Tentacle7;
    private final IkMatriarchCoolingTendrils Tentacle8;
    private final IkMatriarchCoolingTendrils Tentacle9;
    private final IkMatriarchCoolingTendrils Tentacle10;
    private final IkMatriarchCoolingTendrils Tentacle11;
    private final IkMatriarchCoolingTendrils Tentacle12;
    private final MatriarchMultipart[] parts;
    public final List<MatriarchMultipart> tempList = new ArrayList<>();
    public final List<IkMatriarchCoolingTendrils> cooling_tentacles = new ArrayList<>();
    protected final IkMatriarchCoolingTendrils[] coolingTendrils;
    protected final MatriarchOffensiveTentacles[] matriarchOffensiveTentacles;
    protected final Map<Integer, List<TentacleVectorHelper>> clientTentacleVectors = new HashMap<>();
    protected List<AmbientSparks> clientSparks = new ArrayList<>();
    protected int damageTimer = 0;
    protected float segment1;
    protected float segment2;
    protected float segment3;
    protected float segment4;
    private final List<BlockPos> floorPositions = new ArrayList<>();
    private final List<BlockPos> casingPositionsHB = new ArrayList<>();
    private final List<BlockPos> casingPositionsPlating = new ArrayList<>();
    private final List<BlockPos> casingPositionsMycelium = new ArrayList<>();
    private final List<Block> floorBlocks = List.of(Sblocks.ROOTED_MYCELIUM.get(),Sblocks.ROOTED_BIOMASS.get());
    public Matriarch(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        int o = 0;
        matriarchBody = new IkMatriarchBody(this,"mainNeck",6,new Vec3(0,8,0),new Vec3(20,16,0),new Vec3(24,6,0));
        tempList.addAll(Arrays.asList(matriarchBody.hitboxes));
        Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody,0,25,++o,new Vec3(0,1,0),new Vec3(-10,2,7));
        Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody,0,27,++o,new Vec3(0,0,0.25),new Vec3(-10,2,0));
        Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody,0,26,++o,new Vec3(0,1,-0.25),new Vec3(-10,2,-7));
        Tentacle4 = new IkMatriarchCoolingTendrils(this,matriarchBody,1,31,++o,new Vec3(0,1,0.5),new Vec3(-10,1,6));
        Tentacle5 = new IkMatriarchCoolingTendrils(this,matriarchBody,1,28,++o,new Vec3(0,0,0),new Vec3(-10,2,0));
        Tentacle6 = new IkMatriarchCoolingTendrils(this,matriarchBody,1,29,++o,new Vec3(0,1,-0.25),new Vec3(-10,3,-6));
        Tentacle7 = new IkMatriarchCoolingTendrils(this,matriarchBody,2,30,++o,new Vec3(2,0,0.5),new Vec3(2,8,5));
        Tentacle8 = new IkMatriarchCoolingTendrils(this,matriarchBody,2,34,++o,new Vec3(2,1,0.25),new Vec3(2,7,-5));
        Tentacle9 = new IkMatriarchCoolingTendrils(this,matriarchBody,2,36,++o,new Vec3(2,1,0.25),new Vec3(2,6,4));
        Tentacle10 = new IkMatriarchCoolingTendrils(this,matriarchBody,3,29,++o,new Vec3(3,-1,0),new Vec3(4,10,0));
        Tentacle11 = new IkMatriarchCoolingTendrils(this,matriarchBody,3,27,++o,new Vec3(3,-1,-0.25),new Vec3(4,10,-4));
        Tentacle12 = new IkMatriarchCoolingTendrils(this,matriarchBody,3,27,++o,new Vec3(3,-1,0.5),new Vec3(4,10,0));

        coolingTendrils = cooling_tentacles.toArray(new IkMatriarchCoolingTendrils[0]);
        matriarchOffensiveTentacles = new MatriarchOffensiveTentacles[]{
                new MatriarchOffensiveTentacles(this, 0, new Vec3( 2,8, 2), new Vec3( 12,12, 12)),
                new MatriarchOffensiveTentacles(this, 1, new Vec3(-2,8, 2), new Vec3(-12,12, 12)),
                new MatriarchOffensiveTentacles(this, 2, new Vec3( 2,8,-2), new Vec3( 12,12,-12)),
                new MatriarchOffensiveTentacles(this, 3, new Vec3(-2,8,-2), new Vec3(-12,12,-12)),
                new MatriarchOffensiveTentacles(this, 4, new Vec3( 2,8, 0), new Vec3( 16,12,  0)),
                new MatriarchOffensiveTentacles(this, 5, new Vec3(-2,8, 0), new Vec3(-16,12,  0)),
                new MatriarchOffensiveTentacles(this, 6, new Vec3( 0,8, 2), new Vec3(  0,12, 16)),
                new MatriarchOffensiveTentacles(this, 7, new Vec3( 0,8,-2), new Vec3(  0,12,-16))
        };
        parts = tempList.toArray(new MatriarchMultipart[0]);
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
    public Set<Integer> getOffensiveTentacleSlots() {
        return Collections.unmodifiableSet(
                clientTentacleVectors.keySet()
        );
    }
    public List<AmbientSparks> getSparks(){
        return clientSparks;
    }
    public void addSpark(Vec3 start, Vec3 end){
        clientSparks.add(new AmbientSparks(start,null,this,end,20));
    }

    public List<TentacleVectorHelper> getMatriarchOffensiveTentacles(int slot) {
        return clientTentacleVectors.get(slot);
    }

    public void setClientTentacleVectors(int slot, List<TentacleVectorHelper> vectors) {
        if (slot < 0) return;
        clientTentacleVectors.put(slot, new ArrayList<>(vectors));
    }

    @Override
    public net.minecraftforge.entity.PartEntity<?>[] getParts() {
        return this.parts;
    }

    @Override
    public void playAmbientSound() {
        SoundEvent soundevent = this.getAmbientSound();
        if (soundevent != null) {
            playSoundsForPlayersInRange(soundevent);
        }

    }
    public int getAmbientSoundInterval() {
        return 240;
    }

    public void playSoundsForPlayersInRange(SoundEvent event) {
        AABB aabb = getBoundingBox().inflate(128);
        List<Player> players = level().getEntitiesOfClass(Player.class, aabb);
        for (Player player : players) {
            Vec3 playerPos = player.position();
            Vec3 toMob = this.position().subtract(playerPos);
            Vec3 dir = toMob.lengthSqr() > 1.0E-6 ? toMob.normalize() : new Vec3(0, 0, 1);
            double px = playerPos.x + dir.x * 5.0;
            double py = playerPos.y + dir.y * 5.0;
            double pz = playerPos.z + dir.z * 5.0;
            float pitch = (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F;
            this.level().playSound(player, px, py, pz, event, this.getSoundSource(), 1f, pitch);
        }
    }
    public void playSoundsTowardsLocationForPlayersInRange(SoundEvent event,Vec3 vec3) {
        AABB aabb = getBoundingBox().inflate(128);
        List<Player> players = level().getEntitiesOfClass(Player.class, aabb);
        for (Player player : players) {
            Vec3 playerPos = player.position();
            Vec3 toMob = vec3.subtract(playerPos);
            Vec3 dir = toMob.lengthSqr() > 1.0E-6 ? toMob.normalize() : new Vec3(0, 0, 1);
            double px = playerPos.x + dir.x * 7.5;
            double py = playerPos.y + dir.y * 7.5;
            double pz = playerPos.z + dir.z * 7.5;
            float pitch = (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F;
            this.level().playSound(player, px, py, pz, event, this.getSoundSource(), 1f, pitch);
        }
    }
    public void playSoundsPlayerServer(SoundEvent event,Entity entity) {
        AABB aabb = getBoundingBox().inflate(128);
        boolean val = entity == null;
        List<Player> players = level().getEntitiesOfClass(Player.class, aabb);
        for (Player player : players) {
            float pitch = (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F;
            if (val){
                player.playNotifySound(event,this.getSoundSource(),1,pitch);
            }else {
                if (entity instanceof Player serverP && serverP.equals(player)){
                    player.playNotifySound(event,this.getSoundSource(),1,pitch);
                }
            }
        }
    }
    public void playGlobalSound(SoundEvent event) {
        if (!(level() instanceof ServerLevel serverLevel)){
            return;
        }
        List<ServerPlayer> players = serverLevel.players();
        if (players.isEmpty()){
            return;
        }
        for (Player player : players) {
            float pitch = (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F;
            player.playNotifySound(event,this.getSoundSource(),1,pitch);
        }
    }

    protected SoundEvent getAmbientSound() {
        return Ssounds.MATRIARCH_AMBIENT.get();
    }


    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ROTATION, 0f);
        this.entityData.define(LOOK_LOCATION, BlockPos.ZERO);
        this.entityData.define(TARGET, -1);
        this.entityData.define(GRABBED_TARGET, -1);
        this.entityData.define(GRABBED_SLOT, new Vector3f());
        this.entityData.define(DOME_SPOT, BlockPos.ZERO);
        this.entityData.define(HEAT, 0f);
        this.entityData.define(SCREAM, 0);
        this.entityData.define(SPAWN_TICKS, 0);
        this.entityData.define(DOME_DELAY, 0);
    }
    public int getSpawnTick(){
        return entityData.get(SPAWN_TICKS);
    }
    public void setSpawnTick(int value){
        entityData.set(SPAWN_TICKS,value);
    }
    public void tickSpawnAn(){
        int val = getSpawnTick();
        if (val <= 0){
            return;
        }
        if (val > SPAWN_TICK){
            val = -1;
        }
        setSpawnTick(val+1);
    }

    public boolean getSegment1HPR(){
        return segment1 < 0;
    }
    public boolean getSegment2HPR(){
        return segment2 < 0;
    }
    public boolean getSegment3HPR(){
        return segment3 < 0;
    }
    public boolean getSegment4HPR(){
        return segment4 < 0;
    }
    public void tickDownScream(){
        int val = entityData.get(SCREAM) -1;
        if (val == 120){
            this.playSoundsForPlayersInRange(Ssounds.MATRIARCH_ROAR.get());
        }
        entityData.set(SCREAM,val);
    }
    public boolean isScreaming(){return entityData.get(SCREAM) > 0;}
    public void triggerScreaming(){entityData.set(SCREAM,140);}

    public boolean canUseAbility(float value){
        float heat = entityData.get(HEAT);
        float calculation = heat + value;
        if (calculation < MAX_HEAT){
            entityData.set(HEAT,calculation);
            return true;
        }
        return false;
    }
    public void removeHeat(float value){
        float heat = entityData.get(HEAT);
        float calculation = heat - value;
        entityData.set(HEAT,calculation < 0 ? 0 : calculation);
    }
    public float getHeat(){return entityData.get(HEAT);}
    public boolean getHeatOpening(){return entityData.get(HEAT) >= OPENING_HEAT;}
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        BlockPos pos = entityData.get(DOME_SPOT);
        tag.putInt("domeX",pos.getX());
        tag.putInt("domeY",pos.getY());
        tag.putInt("domeZ",pos.getZ());
        tag.putFloat("heat", entityData.get(HEAT));
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        int x = tag.getInt("domeX");
        int y = tag.getInt("domeY");
        int z = tag.getInt("domeZ");
        entityData.set(DOME_SPOT,new BlockPos(x,y,z));
        entityData.set(HEAT, tag.getFloat("heat"));
    }
    @Override
    public void setTarget(@Nullable LivingEntity living) {
        super.setTarget(living);
        entityData.set(TARGET,living == null ? -1 : living.getId());
    }
    public void setGrabbedSlot(Vector3f i){
        entityData.set(GRABBED_SLOT,i);
    }
    public Vector3f getGrabbedSlot(){
        return entityData.get(GRABBED_SLOT);
    }
    public void setGrabbedTarget(int i){
        entityData.set(GRABBED_TARGET,i);
    }
    public int getGrabbedTarget(){
        return entityData.get(GRABBED_TARGET);
    }
    public int getTargetSync(){
        return entityData.get(TARGET);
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
    public void onAddedToWorld() {
        super.onAddedToWorld();
        loadChunks();
    }
    public void loadChunks(){
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.getServer().execute(() -> {
                ChunkPos chunk = this.chunkPosition();
                UUID ownerId = this.getUUID();
                String id = getChunkId() + chunk.toString();

                ChunkLoadRequest request = new ChunkLoadRequest(
                        serverLevel.dimension(),
                        new ChunkPos[]{chunk},
                        1,
                        id,
                        20 * 60 * 10,
                        ownerId
                );

                if (ChunkLoaderHelper.ACTIVE_REQUESTS.containsValue(request)){
                    return;
                }
                ChunkLoaderHelper.addRequest(request);
            });
        }
    }
    private void fireCollateralTumor() {
        if (this.level().isClientSide) return;
        Level level = this.level();

        double rx = (this.getRandom().nextDouble() - 0.5D) * 2.0D;
        double ry = -this.getRandom().nextDouble() * 0.5D - 0.2D;
        double rz = (this.getRandom().nextDouble() - 0.5D) * 2.0D;
        Vec3 dir = new Vec3(rx, ry, rz).normalize();

        double cosYaw = Math.cos(-this.getYRot() * ((float) Math.PI / 180F) - ((float) Math.PI / 2F));
        double sinYaw = Math.sin(-this.getYRot() * ((float) Math.PI / 180F) - ((float) Math.PI / 2F));
        Vec3 vec3 = getMatriarchBody().getEntities()[getMatriarchBody().entities.length-1];
        double spawnX = vec3.x + (cosYaw * (random.nextDouble() * 4)) + (sinYaw * (random.nextDouble() * 4));
        double spawnY = vec3.y + 3;
        double spawnZ = vec3.z + (sinYaw * (random.nextDouble() * 4)) - (cosYaw * (random.nextDouble() * 4));

        ThrownTumor tumor = new ThrownTumor(level, this);
        tumor.moveTo(spawnX, spawnY, spawnZ);
        tumor.shoot(dir.x, dir.y, dir.z, 1.5F, 8.0F);
        level.addFreshEntity(tumor);
    }
    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance instance, MobSpawnType type, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        loadChunks();
        setSpawnTick(1);
        if (MatriarchConfig.SERVER.matriarch_casing.get()){
            initializeMatriarchArena();
        }
        sendMessage();
        return super.finalizeSpawn(serverLevelAccessor, instance, type, p_21437_, p_21438_);
    }
    public void sendMessage(){
        if (!(level() instanceof ServerLevel serverLevel)){
            return;
        }
        List<ServerPlayer> players = serverLevel.players();
        if (players.isEmpty()){
            return;
        }
        for(ServerPlayer player : players){
            player.displayClientMessage(Component.translatable("matriarch_summon_message"), false);
            if (player.distanceTo(this) < 260){
                continue;
            }
            player.playNotifySound(Ssounds.REPENT.get(),SoundSource.AMBIENT,1f,1f);
            SporePacketHandler.sendToClient(new SongInitializingPacket(10,false,2),player);
        }
    }

    public void initializeMatriarchArena(){
        BlockPos pos = entityData.get(DOME_SPOT);
        if (pos.distSqr(getOnPos()) > 225){
            BlockPos position = getOnPos().above();
            entityData.set(DOME_SPOT,position);
            pos = position;
        }
        cleanAndRecalculateFloorPositions(pos);
        calculateCasingPos(pos,128,5,false);
        calculateCasingPos(pos,64,3,true);
    }

    public void buildFloor(){
        List<BlockPos> toRemove = new ArrayList<>();
        List<BlockPos> positions = floorPositions;
        if (positions.isEmpty()){
            return;
        }
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.01){
                level().setBlock(blockPos,floorBlocks.get(randomSource.nextInt(floorBlocks.size())).defaultBlockState(),3);
                toRemove.add(blockPos);
            }
        }
        for (BlockPos pos : toRemove){
            floorPositions.remove(pos);
        }
    }
    public void buildHardBiomass(){
        List<BlockPos> toRemove = new ArrayList<>();
        List<BlockPos> positions = casingPositionsHB;
        if (positions.isEmpty()){
            return;
        }
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.1){
                level().setBlock(blockPos,Sblocks.CALCIFIED_BIOMASS_BLOCK.get().defaultBlockState(),3);
                toRemove.add(blockPos);
            }
        }
        for (BlockPos pos : toRemove){
            casingPositionsHB.remove(pos);
        }
    }

    public void buildCasing(){
        List<BlockPos> toRemove = new ArrayList<>();
        List<BlockPos> positions = casingPositionsPlating;
        if (positions.isEmpty()){
            return;
        }
        BlockPos sit = entityData.get(DOME_SPOT);
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.1){
                level().setBlock(blockPos,Sblocks.FUNGAL_SHELL.get().defaultBlockState(),3);
                toRemove.add(blockPos);
                if (Math.random() < 0.005){
                    int val = blockPos.getY() - sit.getY();
                    val = Math.abs(val);
                    if (val > 75 && val < 85){
                        generateDownwardSpiral(blockPos,this,randomSource.nextInt(8,32),randomSource.nextInt(4,9),randomSource.nextInt(4,7),randomSource.nextInt(6,13),2,Sblocks.MYCELIUM_BLOCK.get());
                    }
                    createFungalStalks(blockPos,level());
                }
            }
        }
        for (BlockPos pos : toRemove){
            casingPositionsPlating.remove(pos);
        }
    }
    public void buildMyceliumCasing(){
        List<BlockPos> toRemove = new ArrayList<>();
        List<BlockPos> positions = casingPositionsMycelium;
        if (positions.isEmpty()){
            return;
        }
        for (BlockPos blockPos : positions){
            if (Math.random() < 0.1){
                level().setBlock(blockPos,Sblocks.MYCELIUM_BLOCK.get().defaultBlockState(),3);
                toRemove.add(blockPos);
                if (Math.random() < 0.005){
                    createFungalStalks(blockPos,level());
                }
            }
        }
        for (BlockPos pos : toRemove){
            casingPositionsMycelium.remove(pos);
        }
    }
    public void cleanAndRecalculateFloorPositions(BlockPos pos){
        if (level().isClientSide){
            return;
        }
        floorPositions.clear();
        int radius = 128;
        for(int i = 0; i <= 2*radius; ++i) {
            for(int k = 0; k <= 2*radius; ++k) {
                double distance = Mth.sqrt((i-radius)*(i-radius) + (k-radius)*(k-radius));
                if (distance > radius) continue;
                for (int y = 0;y < 3;y++){
                    BlockPos blockpos = pos.offset(i-radius,-y,k-radius);
                    BlockState blockstate = level().getBlockState(blockpos);
                    double hardness = blockstate.getDestroySpeed(level(),blockpos);
                    if (floorBlocks.contains(blockstate.getBlock()) || blockstate.is(Blocks.BARRIER)){
                        continue;
                    }
                    if (blockstate.isAir() || hardness > -1 && hardness < 10){
                        floorPositions.add(blockpos);
                    }
                }
            }
        }
    }

    public void calculateCasingPos(BlockPos pos, int radius, int thickness,boolean inner) {
        Level level = this.level();
        double shellOuter = radius + (thickness / 2d);
        double shellInner = radius - (thickness / 2d);

        double bandSize = (shellOuter - shellInner) / 3d;
        double coreOuter = shellOuter - bandSize;
        double coreInner = shellInner + bandSize;

        for (int i = 0; i <= 2 * radius; ++i) {
            for (int j = 0; j <= 2 * radius; ++j) {
                for (int k = 0; k <= 2 * radius; ++k) {
                    double distance = Mth.sqrt((i - radius) * (i - radius)
                            + (j - radius) * (j - radius)
                            + (k - radius) * (k - radius));

                    if (Math.abs(i) != 2 || Math.abs(j) != 2 || Math.abs(k) != 2) {
                        boolean outer = false;
                        boolean inside = false;
                        if (distance > coreOuter && distance <= shellOuter) {
                            outer = true;
                        } else if (distance > coreInner && distance <= coreOuter) {
                            inside = true; }
                        else if (distance > shellInner && distance <= coreInner) {
                            outer = true;
                        }
                        if (!outer && !inside){
                            continue;
                        }

                        BlockPos blockpos = pos.offset(i - radius, j - radius, k - radius);
                        BlockState blockstate = level.getBlockState(blockpos);
                        if (!blockstate.isSolidRender(level, blockpos)
                                && !blockstate.is(Blocks.BARRIER)
                                && compare(level, blockpos)) {
                            if (outer){
                                if (inner){
                                    casingPositionsMycelium.add(blockpos);
                                }else {
                                    casingPositionsPlating.add(blockpos);
                                }
                            }
                            if (inside){
                                casingPositionsHB.add(blockpos);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1,new TargetNearestPlayerGoal(this,256,20));
        addTargettingGoals();
    }

    private boolean checkBodyPart(MatriarchMultipart[] parts,MatriarchMultipart part){
        for (MatriarchMultipart multipart : parts){
            if (multipart.equals(part)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hurt(DamageSource damageSource, float val) {
        if (damageSource.getDirectEntity() instanceof Arrow arrow){
            arrow.discard();
        }
        if (damageSource.is(SdamageTypes.ORGAN_DAMAGE) && damageTimer <= 0){
            damageTimer = 20;
            float cap = (float)(MatriarchConfig.SERVER.matriarch_damage_cap.get() * 1f);
            if (val > cap){
                val = cap;
            }
            return super.hurt(damageSource, val);
        }
        return false;
    }
    public void handleDamage(){
        if (damageTimer > 0){
            damageTimer--;
        }
        if (tickCount % 20 == 0){
            float heat = getHeat();
            if (this.getHealth() < this.getMaxHealth() && heat <= STOP_HEALING_HEAT){
                heal(1f);
            }
            if (getHeat() > 0){
                if (segment1 >= 10 && Tentacle2.isFullSize()){
                    removeHeat(heat > STOP_HEALING_HEAT ? 2f : 1f);
                }
                if (segment2 >= 10 && Tentacle5.isFullSize()){
                    removeHeat(heat > STOP_HEALING_HEAT ? 2f : 1f);
                }
                if (segment3 >= 10 && Tentacle8.isFullSize()){
                    removeHeat(heat > STOP_HEALING_HEAT ? 2f : 1f);
                }
                if (segment4 >= 10 && Tentacle11.isFullSize()){
                    removeHeat(heat > STOP_HEALING_HEAT ? 2f : 1f);
                }
            }
            if (segment1 < 10){
                if (segment1 == 0){
                    playSoundsPlayerServer(Ssounds.MATRIARCH_COOLING_TENTACLES.get(),null);
                }
                segment1++;
            }
            if (segment2 < 10){
                if (segment2 == 0){
                    playSoundsPlayerServer(Ssounds.MATRIARCH_COOLING_TENTACLES.get(),null);
                }
                segment2++;
            }
            if (segment3 < 10){
                if (segment3 == 0){
                    playSoundsPlayerServer(Ssounds.MATRIARCH_COOLING_TENTACLES.get(),null);
                }
                segment3++;
            }
            if (segment4 < 10){
                if (segment4 == 0){
                    playSoundsPlayerServer(Ssounds.MATRIARCH_COOLING_TENTACLES.get(),null);
                }
                segment4++;
            }
        }
    }
    public void handleEntityEvent(byte value) {
        if (value == 4) {
            segment1 = -20f;
        } else if (value == 5) {
            segment2 = -20f;
        } else if (value == 6) {
            segment3 = -20f;
        } else if (value == 7) {
            segment4 = -20f;
        } else {
            super.handleEntityEvent(value);
        }
    }


    public boolean hurt(MatriarchMultipart multipart, DamageSource source, float val) {
        boolean heat = getHeatOpening();
        if (segment1 > 0){
            if (checkBodyPart(Tentacle1.hitboxes,multipart) || checkBodyPart(Tentacle2.hitboxes,multipart) || checkBodyPart(Tentacle3.hitboxes,multipart)){
                segment1 = -20f;
                this.level().broadcastEntityEvent(this, (byte)4);
                playSoundsTowardsLocationForPlayersInRange(Ssounds.ORGANOID_DAMAGE.get(),Tentacle2.getBodyOffset());
                hurt(SdamageTypes.organ_damage(this,source.getEntity()),val * 0.1f);
                return false;
            }
        }
        if (segment2 > 0){
            if (checkBodyPart(Tentacle4.hitboxes,multipart) || checkBodyPart(Tentacle5.hitboxes,multipart) || checkBodyPart(Tentacle6.hitboxes,multipart)){
                segment2 = -20f;
                this.level().broadcastEntityEvent(this, (byte)5);
                playSoundsTowardsLocationForPlayersInRange(Ssounds.ORGANOID_DAMAGE.get(),Tentacle5.getBodyOffset());
                hurt(SdamageTypes.organ_damage(this,source.getEntity()),val * 0.1f);
                return false;
            }
        }
        if (segment3 > 0){
            if (checkBodyPart(Tentacle7.hitboxes,multipart) || checkBodyPart(Tentacle8.hitboxes,multipart) || checkBodyPart(Tentacle9.hitboxes,multipart)){
                segment3 = -20f;
                this.level().broadcastEntityEvent(this, (byte)6);
                playSoundsTowardsLocationForPlayersInRange(Ssounds.ORGANOID_DAMAGE.get(),Tentacle8.getBodyOffset());
                hurt(SdamageTypes.organ_damage(this,source.getEntity()),val * 0.1f);
                return false;
            }
        }
        if (segment4 > 0){
            if (checkBodyPart(Tentacle10.hitboxes,multipart) || checkBodyPart(Tentacle11.hitboxes,multipart) || checkBodyPart(Tentacle12.hitboxes,multipart)){
                segment4 = -20f;
                this.level().broadcastEntityEvent(this, (byte)7);
                playSoundsTowardsLocationForPlayersInRange(Ssounds.ORGANOID_DAMAGE.get(),Tentacle11.getBodyOffset());
                hurt(SdamageTypes.organ_damage(this,source.getEntity()),val * 0.1f);
                return false;
            }
        }
        if (getSegment1HPR() && multipart == matriarchBody.hitboxes[0] && heat){
            playSoundsTowardsLocationForPlayersInRange(Ssounds.HYPER_DAMAGE.get(),matriarchBody.getEntities()[0]);
            hurt(SdamageTypes.organ_damage(this,source.getEntity()),val);
            return false;
        }
        if (getSegment2HPR() && multipart == matriarchBody.hitboxes[1] && heat){
            playSoundsTowardsLocationForPlayersInRange(Ssounds.HYPER_DAMAGE.get(),matriarchBody.getEntities()[1]);
            hurt(SdamageTypes.organ_damage(this,source.getEntity()),val);
            return false;
        }
        if (getSegment3HPR() && multipart == matriarchBody.hitboxes[2] && heat){
            playSoundsTowardsLocationForPlayersInRange(Ssounds.HYPER_DAMAGE.get(),matriarchBody.getEntities()[2]);
            hurt(SdamageTypes.organ_damage(this,source.getEntity()),val);
            return false;
        }
        if (getSegment4HPR() && (multipart == matriarchBody.hitboxes[3] || multipart == matriarchBody.hitboxes[4]) && heat){
            playSoundsTowardsLocationForPlayersInRange(Ssounds.HYPER_DAMAGE.get(),matriarchBody.getEntities()[3]);
            hurt(SdamageTypes.organ_damage(this,source.getEntity()),val);
            return false;
        }
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.matriarch_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ATTACK_DAMAGE, MatriarchConfig.SERVER.matriarch_melee_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.matriarch_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 256)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }

    @Override
    public boolean hasLineOfSight(Entity p_147185_) {
        return true;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity p_20123_) {
        Vector3f slot = getGrabbedSlot();
        Vec3 vec3 = getMatriarchBody().entities[getMatriarchBody().entities.length-1];
        if (slot.length() > 0) {
            return new Vec3(slot);
        }
        return vec3;
    }

    @Override
    protected void positionRider(Entity entity, MoveFunction moveFunction) {
        Vector3f slot = getGrabbedSlot();

        if (entity.getId() == getGrabbedTarget()
                && slot.length() > 0
                && hasPassenger(entity)) {
            moveFunction.accept(
                    entity,
                    slot.x,
                    slot.y - (entity.getBbHeight() * 0.5),
                    slot.z
            );
        }
    }
    public void summonWombs(ServerLevel serverLevel){
        List<Womb> wombs = level().getEntitiesOfClass(Womb.class,getBoundingBox().inflate(128));
        if (wombs.size() > 24){
            return;
        }
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
        Collection<AreaOfInterest> areas = MatriarchDataStorage.getAreas();
        if (areas.isEmpty()){
            return;
        }
        AreaOfInterest area = null;
        for (AreaOfInterest areaOfInterest : areas){
            if (area == null && areaOfInterest.getPositionsOfInterest().size() > 8){
                area = areaOfInterest;
            }else {
                if (area != null && area.getPositionsOfInterest().size() < areaOfInterest.getPositionsOfInterest().size()){
                    area = areaOfInterest;
                }
            }
        }
        if (area == null){
            return;
        }
        List<String> values = new ArrayList<>();
        for (String string : area.getEntityIDs()){
            if (dataStorage.isDataForMobRecorded(string,null)){
                NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(string,null);
                if (synapse == null){
                    continue;
                }
                values.addAll(synapse.getEffectiveAttributes());
            }
        }
        for (UUID string : area.getPlayerIDs()){
            if (dataStorage.isDataForMobRecorded(null,string)){
                NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(null,string);
                if (synapse == null){
                    continue;
                }
                values.addAll(synapse.getEffectiveAttributes());
            }
        }
        BlockPos position = getRandomPositionAround(getOnPos().above());
        generateProtectiveWomb(position);
        int size = area.getPositionsOfInterest().size();
        int randomized = random.nextInt(size/2 ,size+1);
        for (int i = 0;i<randomized;i++){
            summonWomb(values,area.getPositionsOfInterest().get(random.nextInt(size)),position.above(),size);
        }
        dataStorage.removeArea(area);
    }
    public void generateProtectiveWomb(BlockPos pos) {
        int radius = 12;
        for (int i = 0; i <= 2 * radius; ++i) {
            for (int j = radius; j <= 2 * radius; ++j) {
                for (int k = 0; k <= 2 * radius; ++k) {
                    double distance = Mth.sqrt((i - radius) * (i - radius)
                            + (j - radius) * (j - radius)
                            + (k - radius) * (k - radius));
                    if (Math.abs(i) != 2 || Math.abs(j) != 2 || Math.abs(k) != 2) {
                        if (distance > radius - 1.5 && distance<radius+ 1.5){
                            BlockPos blockpos = pos.offset(i - radius, j - radius, k - radius);
                            level().setBlock(blockpos,Sblocks.MEMBRANE_BLOCK.get().defaultBlockState(),3);
                        }
                    }
                }
            }
        }
        for(int i = 0; i <= 2*radius; ++i) {
            for(int k = 0; k <= 2*radius; ++k) {
                double distance = Mth.sqrt((i - radius) * (i - radius)
                        + (k - radius) * (k - radius));
                if (Math.abs(i) != 2 || Math.abs(k) != 2) {
                    if (distance > radius) continue;
                    BlockPos blockpos = pos.offset(i-radius,0,k-radius);
                    level().setBlock(blockpos,Sblocks.ROOTED_BIOMASS.get().defaultBlockState(),3);
                }
            }}
    }
    public BlockPos getRandomPositionAround(BlockPos center) {
        double angle = random.nextDouble() * Math.PI * 2;
        double distance = 70 + random.nextDouble() * 50;

        int x = center.getX() + (int) Math.round(Math.cos(angle) * distance);
        int z = center.getZ() + (int) Math.round(Math.sin(angle) * distance);

        return new BlockPos(x, center.getY(), z);
    }
    public void summonWomb(List<String> attributes,BlockPos pos,BlockPos spawn,int size){
        Womb womb = new Womb(Sentities.RECONSTRUCTOR.get(),level());
        if (!attributes.isEmpty()){
            int random = randomSource.nextInt(size);
            String value = null;
            for (int i = 0;i < random;i++){
                String string = attributes.get(randomSource.nextInt(attributes.size()));
                if (value == null || !value.equals(string)){
                    womb.addMutation(string);
                    value = string;
                }
            }
        }
        womb.tickEmerging();
        womb.setState(terrain(pos).getValue());
        womb.setLocation(pos);
        Vec3 vec3 = Utilities.generatePositionAwayCY(new Vec3(spawn.getX(),spawn.getY(),spawn.getZ()),4);
        womb.teleportRelative(vec3.x(),vec3.y(),vec3.z());
        level().addFreshEntity(womb);
    }
    public Womb.TERRAIN terrain(BlockPos pos){
        Holder<Biome> biome = level().getBiome(pos);
        boolean water = biome.is(BiomeTags.IS_DEEP_OCEAN) || biome.is(BiomeTags.IS_OCEAN)  || biome.is(BiomeTags.IS_RIVER);
        return Math.random() < 0.2f ?  Womb.TERRAIN.UNDERGROUND : Math.random() < 0.3f ?  Womb.TERRAIN.AIR_LEVEL : water ? Womb.TERRAIN.WATER_LEVEL : Womb.TERRAIN.GROUND_LEVEL;
    }

    @Override
    public void setHealth(float val) {
        float current = getHealth();
        float delta = current - val;

        if (delta > 0) {
            float cap = (float) (MatriarchConfig.SERVER.matriarch_damage_cap.get() * 1f);
            if (delta > cap) {
                val = current - cap;
            }
        }
        super.setHealth(val);
    }
    public int getDomeDelay(){return entityData.get(DOME_DELAY);}
    public void setDomeDelay(int val){entityData.set(DOME_DELAY,val);}
    public int countCradles(){
        AABB aabb = this.getBoundingBox().inflate(64);
        List<Cradle> cradleList = level().getEntitiesOfClass(Cradle.class,aabb);
        return cradleList.size();
    }
    public boolean countWorkers(){
        AABB aabb = this.getBoundingBox().inflate(128);
        List<Worker> workers = level().getEntitiesOfClass(Worker.class,aabb,worker -> {return worker.getLevel() == 2;});
        return workers.size() < 10;
    }
    public void summonCradle(){
        if (level().isClientSide) return;
        BlockPos origin = this.getOnPos();
        int val = random.nextInt(4,12);
        int val2 = random.nextInt(val);
        BlockPos safe = SummonPlacement.findSafeSpawn(
                (ServerLevel) level(), origin, val2, val, 16, 48, random);
        if (safe == null) return;
        Cradle cradle = new Cradle(Sentities.CRADLE.get(),level());
        cradle.moveTo(safe.getX(),safe.getY(),safe.getZ());
        cradle.tickEmerging();
        level().addFreshEntity(cradle);
    }
    public void sendFungoidsAround(List<LivingEntity> targets){
        AABB aabb = this.getBoundingBox().inflate(64);
        List<Worker> workers = level().getEntitiesOfClass(Worker.class,aabb);
        List<Worker> level3 = new ArrayList<>();
        if(!targets.isEmpty()){
            for (Worker worker : workers){
                LivingEntity entity =targets.get(random.nextInt(targets.size()));
                worker.setCheckPosition(entity.getOnPos());
                level3.add(worker);
            }
        }
        if (level3.size() > 10){
            for (Worker worker : level3){
                Vec3 vec3 = Utilities.generatePositionAwayCY(this.position(),2000);
                worker.setJourney(true);
                worker.setCheckPosition(new BlockPos((int) vec3.x, (int) vec3.y, (int) vec3.z));
            }
        }
    }
    @Override
    public void tick() {
        super.tick();
        tickSpawnAn();
        handleDamage();
        if (tickCount % 10 == 0 && !isAlive()){
            int random = randomSource.nextInt(3,12);
            for (int i = 0;i<random;i++){
                fireCollateralTumor();
            }
        }
        if (tickCount % 400 == 0 && level() instanceof ServerLevel serverLevel && isAlive()){
            summonWombs(serverLevel);
        }
        if (tickCount % 800 == 0 && isAlive()){
            if (countWorkers()){
                int amount = 6;
                int cradles = countCradles();
                if (cradles < amount){
                    for (int val = cradles;val < amount;val++){
                        summonCradle();
                    }
                }
            }
            MatriarchMobCleaning();
            if (level() instanceof ServerLevel serverLevel){
                Entity entity = serverLevel.getEntity(getTargetSync());
                MatriarchDataStorage storage = MatriarchDataStorage.getDataLocation(serverLevel);
                if (entity != null){
                    UUID player = null;
                    String id = null;
                    if (entity instanceof Player playerS){
                        player = playerS.getUUID();
                    }else {
                        id = entity.getEncodeId();
                    }
                    if (player != null || id != null){
                        if (storage.isDataForMobRecorded(id ,player)){
                            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(id,player);
                            if (synapse != null && synapse.getHordeSize() > 6){
                                triggerScreaming();
                            }
                        }
                    }
                }
            }
        }
        if (isScreaming() && isAlive()){
            Entity entity = level().getEntity(getTargetSync());
            if (entity != null){
                Vec3 vec3 = matriarchBody.entities[matriarchBody.entities.length-1];
                Vec3 target = entity.position().add(0,entity.getBbHeight() * 0.5,0);
                for (int i = 0;i<40;i++){
                    float randomX = (random.nextFloat() - random.nextFloat()) * 4;
                    float randomY = (random.nextFloat() - random.nextFloat()) * 4;
                    float randomZ = (random.nextFloat() - random.nextFloat()) * 4;
                    Item item = Math.random() < 0.5 ? Sitems.MUTATED_FIBER.get() : Items.BONE;
                    sendParticleLine(level(),vec3.add(randomX,randomY,randomZ),target.add(randomX,randomY,randomZ), new ItemParticleOption(ParticleTypes.ITEM,new ItemStack(item)),3,2,1.5);
                }
            }
            tickDownScream();
        }
        if (this.onGround()){
            this.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0, 1, 0));
        }
        if (!level().isClientSide){
            if (tickCount % 40 == 0 && isAlive()){
                if (level() instanceof ServerLevel serverLevel){
                    List<ServerPlayer> serverPlayers = serverLevel.players();
                    if (!serverPlayers.isEmpty()){
                        for (ServerPlayer player : serverPlayers){
                            double distance = player.position().distanceTo(this.position());
                            if (distance < 256){
                                SporePacketHandler.sendToClient(new MatriarchSongInitializingPacket(false,distance > 128,this.getHealth(),600),player);
                            }
                        }
                    }
                }
                allocateTargetsForTentacles();
                if (getTarget() instanceof Player){
                    setDomeDelay(30);
                }
            }
            if (tickCount % 80 == 0 && MatriarchConfig.SERVER.matriarch_mental.get()){
                mentalDamageToEntitiesAround();
            }
            if (tickCount % 20 == 0 && getDomeDelay() > 0 && isAlive()){
                setDomeDelay(getDomeDelay()-1);
            }
            if (tickCount % 100 == 0 && MatriarchConfig.SERVER.matriarch_casing.get() && getDomeDelay() <= 0 && isAlive()){
                BlockPos pos = entityData.get(DOME_SPOT);
                if (pos.distSqr(getOnPos()) > 225){
                    BlockPos position = getOnPos().above();
                    entityData.set(DOME_SPOT,position);
                }else {
                    cleanArea(level(),pos.above());
                    buildHardBiomass();
                    buildMyceliumCasing();
                    buildCasing();
                    buildFloor();
                    if (tickCount % 1200 == 0){
                        casingPositionsHB.clear();
                        casingPositionsPlating.clear();
                        casingPositionsMycelium.clear();
                        cleanAndRecalculateFloorPositions(pos);
                        calculateCasingPos(pos,128,5,false);
                        calculateCasingPos(pos,64,3,true);
                    }
                }

            }
            for (MatriarchOffensiveTentacles offensiveTentacles : matriarchOffensiveTentacles){
                offensiveTentacles.applyIK();
            }
        }else {
            if (!clientSparks.isEmpty()) {
                Iterator<AmbientSparks> it = clientSparks.iterator();
                while (it.hasNext()) {
                    AmbientSparks spark = it.next();
                    spark.TickSpark();
                    if (spark.life >= spark.maxLife) {
                        it.remove();
                    }
                }
            }
        }
        matriarchBody.applyIK();
        for (IkMatriarchCoolingTendrils tendrils : coolingTendrils){
            tendrils.applyIK();
        }
        BlockPos pos = getLookLocation();
        if (pos != BlockPos.ZERO){
            handleSpin(pos);
        }
        if (tickCount % 20 == 0){
            Entity entity = level().getEntity(getTargetSync());
            if (entity == null){
                if (tickCount % 200 == 0 && isAlive()){
                    Vec3 vec3 = Utilities.generatePositionAway(this.position(),8);
                    BlockPos pos1 = new BlockPos((int) vec3.x, (int) vec3.y, (int) vec3.z);
                    setLookLocation(pos1);
                }
            }else {
                setLookLocation(entity.blockPosition());
            }
        }

        if (tickCount % 300 == 0 && isAlive()){
            List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class,this.getBoundingBox().inflate(128));
            sendFungoidsAround(targets);
            summonEntities(targets);
        }
    }

    public void mentalDamageToEntitiesAround(){
        AABB aabb = this.getBoundingBox().inflate(256,64,256);
        List<LivingEntity> livingEntities = level().getEntitiesOfClass(LivingEntity.class,aabb,living -> {return Utilities.TARGET_SELECTOR.Test(living);});
        List<Item> helmets = Utilities.helmetMentalList();
        for (LivingEntity living : livingEntities){
            if (helmets.contains(living.getItemBySlot(EquipmentSlot.HEAD).getItem())){
                continue;
            }
            if (living.getHealth() > 10){
                living.hurt(SdamageTypes.mental_damage(this),4);
            }
            if (living instanceof Player player){
                MobEffectInstance instance = living.getEffect(Seffects.MADNESS.get());
                int level = instance == null ? 0 : instance.getAmplifier() + 1;
                player.addEffect(new MobEffectInstance(Seffects.MADNESS.get(),600,level,false,false));
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION,200,0,false,false));
            }
        }
    }

    public void summonEntities(List<LivingEntity> targets){
        DifficultyInstance difficulty = level().getCurrentDifficultyAt(getOnPos());
        if (difficulty.getDifficulty().equals(Difficulty.PEACEFUL) || getHeat() > STOP_SUMMONING_HEAT){
            return;
        }
        if (targets.isEmpty()){
            return;
        }
        for(LivingEntity living : targets){
            if (noInfected(living)){
                continue;
            }
            if (living instanceof Player serverPlayer && !serverPlayer.getAbilities().instabuild) {
                spawnAndLearnStuff(serverPlayer);
            }else if (Utilities.TARGET_SELECTOR.Test(living)){
                spawnAndLearnStuff(living);
            }
        }
    }

    public void allocateTargetsForTentacles() {
        AABB aabb = this.getBoundingBox().inflate(64);
        List<LivingEntity> validTargets = level().getEntitiesOfClass(LivingEntity.class, aabb, entity ->
                entity != this &&
                        entity.isAlive() &&
                        !(entity instanceof Player p && (p.getAbilities().instabuild || p.isSpectator())) &&
                        TARGET_SELECTOR.test(entity)
        );
        if (level().getEntity(getTargetSync()) instanceof LivingEntity living
                && !validTargets.contains(living)) {
            validTargets.add(living);
        }
        validTargets.sort(Comparator.comparingDouble(this::distanceToSqr));
        int n = validTargets.size();
        if (n == 0) {
            return;
        }
        boolean val = (getHealth() < getMaxHealth()/2);
        int amount = val ? 6 : 3;
        int amount2 = val ? 8 : 4;
        int maxActive = Math.min(
                matriarchOffensiveTentacles.length,
                amount2 + (n - 1) * 2
        );
        int[] assigned = new int[n];
        int activeCount = 0;
        Integer[] order = new Integer[matriarchOffensiveTentacles.length];
        for (int i = 0; i < order.length; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparingDouble(idx -> {
            Vec3 base = matriarchOffensiveTentacles[idx].getBodyOffset();
            double best = Double.MAX_VALUE;
            for (LivingEntity t : validTargets) {
                best = Math.min(best, base.distanceToSqr(t.position()));
            }
            return best;
        }));

        for (int tentacleIdx : order) {
            MatriarchOffensiveTentacles tentacle = matriarchOffensiveTentacles[tentacleIdx];
            if (activeCount >= maxActive) {
                continue;
            }
            LivingEntity bestTarget = null;
            double bestScore = Double.MAX_VALUE;
            Vec3 tentacleBase = tentacle.getBodyOffset();

            for (int ti = 0; ti < n; ti++) {
                LivingEntity candidate = validTargets.get(ti);

                if (assigned[ti] >= amount) continue;

                double bodyDist = tentacleBase.distanceTo(candidate.position());
                double mobDist = candidate.distanceTo(this);

                double score = bodyDist * 0.7 + mobDist * 0.3;

                if (score < bestScore) {
                    bestScore = score;
                    bestTarget = candidate;
                }
            }
            if (bestTarget == null) {
                continue;
            }
            activeCount++;
            int ti = validTargets.indexOf(bestTarget);
            assigned[ti]++;

            if (!tentacle.isAvailable()) continue;
            if (Math.random() > 0.20) continue;

            double mobDist = bestTarget.distanceTo(this);
            double bodyDist = tentacleBase.distanceTo(bestTarget.position());

            MatriarchOffensiveTentacles.ATTACK_TYPE type = pickAttack(
                    mobDist, bodyDist,bestTarget
            );
            tentacle.beginAttack(type, bestTarget);
            if (type == MatriarchOffensiveTentacles.ATTACK_TYPE.GRAB){
                break;
            }
        }
    }
    public boolean isGrabbing(){
        for(MatriarchOffensiveTentacles tentacles : matriarchOffensiveTentacles){
            if (tentacles.getAttackType() == MatriarchOffensiveTentacles.ATTACK_TYPE.GRAB || tentacles.getAttackType() == MatriarchOffensiveTentacles.ATTACK_TYPE.FLY_GRAB){
                return true;
            }
        }
        return false;
    }

    private MatriarchOffensiveTentacles.ATTACK_TYPE pickAttack(
            double mobDist, double bodyDist,LivingEntity entity
    ) {
        if (getSpawnTick() > 0){
            return MatriarchOffensiveTentacles.ATTACK_TYPE.STAND;
        }
        if (Math.random() < 0.3 && canUseAbility(10f) && mobDist < GRAB_RANGE) {
            return MatriarchOffensiveTentacles.ATTACK_TYPE.RANGED;
        }
        if (entity.isFallFlying() && entity.getY() > this.getY() + 5 && getGrabbedTarget() == -1 && !isGrabbing()){
            return MatriarchOffensiveTentacles.ATTACK_TYPE.FLY_GRAB;
        }
        if (mobDist > 128){
            return MatriarchOffensiveTentacles.ATTACK_TYPE.STAND;
        }
        if (mobDist > GRAB_RANGE && entity instanceof Player && getGrabbedTarget() == -1 && !isGrabbing()) {
            return MatriarchOffensiveTentacles.ATTACK_TYPE.GRAB;
        }

        if (mobDist > RANGED_RANGE && Math.random() < 0.5 && canUseAbility(10f)) {
            return MatriarchOffensiveTentacles.ATTACK_TYPE.RANGED;
        }

        if (canUseAbility(5f)) {
            return (bodyDist < mobDist || Math.random() < 0.5)
                    ? MatriarchOffensiveTentacles.ATTACK_TYPE.CRASH
                    : MatriarchOffensiveTentacles.ATTACK_TYPE.SWIPE;
        }
        return MatriarchOffensiveTentacles.ATTACK_TYPE.STAND;
    }

    @Override
    public boolean addEffect(MobEffectInstance p_147208_, @Nullable Entity p_147209_) {
        return false;
    }


    protected void handleSpin(BlockPos pos) {
        double dx = (pos.getX() + 0.5) - this.getX();
        double dz = (pos.getZ() + 0.5) - this.getZ();
        float targetRotation = (float) (Mth.atan2(-dx, dz) * (180F / Math.PI));
        float delta = Mth.wrapDegrees(targetRotation - getRotation());
        float step = Mth.clamp(delta, -0.25F, 0.25F);
        setRotation(getRotation() + step);
    }
    public boolean noInfected(LivingEntity living){
        AABB aabb1 = living.getBoundingBox().inflate(12,12,12);
        List<Entity> entities = level().getEntities(living,aabb1,entity -> {return entity.getType().is(MatriarchEventsReader.INFECTED);});
        return entities.size() > 2;
    }
    protected void spawnAndLearnStuff(LivingEntity living){
        String entityId = living.getEncodeId();
        if (entityId == null || entityId.isEmpty()) {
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
            int size = Math.min(hordeSize,4);
            for (int e = 0; e < size; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                int cost = Integer.parseInt(mobs[2]);
                summonVerva(mobId,variant,serverLevel,e,size,basePos);
                decision.addMobs(mobId,variant,cost);
                decision.removeBiomass(cost);
            }
            for (int e = 0; e < size; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                int cost = Integer.parseInt(mobs[2]);
                summonOrganoid(mobId,variant,serverLevel,e,size,basePos);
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
    protected void spawnAndLearnStuff(Player living){
        BlockPos basePos = living.blockPosition();
        if (basePos.equals(BlockPos.ZERO)) {
            return;
        }
        if (!(level() instanceof ServerLevel serverLevel)){
            return;
        }
        MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
        if (Math.random() < 0.5f && dataStorage.isDataForMobRecorded(null, living.getUUID())) {
            NeocortexSynapse synapse = MatriarchDataStorage.getDataForMob(null,living.getUUID());
            if (synapse == null){
                summonRandomMob(serverLevel,basePos);
                return;
            }
            if (synapse.getEffectiveMobs().isEmpty() && synapse.getEffectiveOrganoids().isEmpty()){
                summonRandomMob(serverLevel,basePos);
                return;
            }
            int hordeSize = synapse.getHordeSize();
            int size = Math.min(hordeSize,4);
            for (int e = 0; e < size; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.MOB);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                summonVerva(mobId,variant,serverLevel,e,size,basePos);
            }
            for (int e = 0; e < size; e++) {
                String[] mobs = MatriarchDataStorage.chooseLists(synapse, MatriarchDataStorage.TYPE.ORGANOID);
                if (mobs == null || mobs.length < 2) {
                    return;
                }
                String mobId = mobs[0];
                int variant = Integer.parseInt(mobs[1]);
                summonOrganoid(mobId,variant,serverLevel,e,size,basePos);
            }
        }else {
            summonRandomMob(serverLevel,basePos);
        }
    }

    public void summonRandomMob(ServerLevel serverLevel,BlockPos basePos){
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
            summonVerva(mobId,variant,serverLevel,1,random.nextInt(1,4),basePos);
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

    public void summonVerva(String mobId, int variant, ServerLevel serverLevel, int e, int hordeSize, BlockPos basePos){
        canUseAbility(1f);

        Verwa verwa = new Verwa(Sentities.VERVA.get(), serverLevel);
        verwa.setStoredMob(mobId);
        verwa.setStoredVar(variant);
        verwa.tickEmerging();
        BlockPos spawnPos = SummonPlacement.findSafeSpawn(serverLevel,basePos,e,hordeSize,4,12,random);
        if (spawnPos == null){
            return;
        }
        verwa.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        serverLevel.addFreshEntity(verwa);
    }
    public void summonOrganoid(String mobId,int variant,ServerLevel serverLevel,int e,int hordeSize,BlockPos basePos){
        canUseAbility(1f);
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

        BlockPos spawnPos = SummonPlacement.findSafeSpawn(serverLevel,basePos,e,hordeSize,4,12,random);
        if (spawnPos == null){
            return;
        }
        entity.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        serverLevel.addFreshEntity(entity);
    }

    @Override
    public String getChunkId() {
        UUID ownerId = this.getUUID();
        return "matriarch_" + ownerId + "_";
    }

    @Override
    public boolean shouldLoadChunk() {
        return true;
    }

    @Override
    public int chunkLifeTicks() {
        return 20 * 60 * 10;
    }

    @Override
    public float amountOfDamage(float value) {
        return (float) (MatriarchConfig.SERVER.matriarch_melee_damage.get() * SConfig.SERVER.global_damage.get() * 0.2f);
    }

    public void sendParticleLine(
            Level level,
            Vec3 from,
            Vec3 to,
            ParticleOptions particle,
            double spacing,
            double jitter,
            double speed
    ) {
        if (level == null || from == null || to == null) return;

        double distance = from.distanceTo(to);
        if (distance < 1.0E-6 || spacing <= 0) {
            level.addParticle(particle, from.x, from.y, from.z, 0, 0, 0);
            return;
        }

        int steps = Mth.ceil(distance / spacing);
        Vec3 dir = to.subtract(from).scale(1.0 / distance);

        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            Vec3 point = from.lerp(to, t);
            double jx = (level.random.nextDouble() - 0.5) * 2 * jitter;
            double jy = (level.random.nextDouble() - 0.5) * 2 * jitter;
            double jz = (level.random.nextDouble() - 0.5) * 2 * jitter;

            double vx = dir.x * speed + (level.random.nextDouble() - 0.5) * speed * 0.2;
            double vy = dir.y * speed + (level.random.nextDouble() - 0.5) * speed * 0.2;
            double vz = dir.z * speed + (level.random.nextDouble() - 0.5) * speed * 0.2;

            level.addParticle(particle,
                    point.x + jx, point.y + jy, point.z + jz,
                    vx, vy, vz);
        }
    }
    public void MatriarchMobCleaning(){
        int entityCap = 60;
        AABB aabb = getBoundingBox().inflate(256,64,256);
        List<Entity> entities = level().getEntities(this,aabb);
        List<Infected> potentialDespawns = new ArrayList<>();
        List<LivingEntity> potentialTargets = new ArrayList<>();
        for (Entity entity : entities){
            if (entity instanceof LivingEntity living && Utilities.TARGET_SELECTOR.Test(living)){
                potentialTargets.add(living);
            }
            if (entity instanceof Infected infected){
                potentialDespawns.add(infected);
            }
        }

        if (potentialTargets.isEmpty()) {
            return;
        }
        final double reassignRangeSq = 64.0 * 64.0;
        final double despawnRangeSq  = 128.0 * 128.0;
        int kept = 0;
        for (Infected infected : potentialDespawns) {
            if (!infected.isAlive()) continue;

            LivingEntity nearest = findNearestTarget(infected, potentialTargets, reassignRangeSq);

            if (nearest != null) {
                infected.setTarget(nearest);
                kept++;
            } else {
                double distToNearestSq = nearestTargetDistanceSq(infected, potentialTargets);
                if (distToNearestSq > despawnRangeSq) {
                    infected.remove(RemovalReason.DISCARDED);
                } else {
                    infected.setTarget(null);
                    kept++;
                }
            }
        }

        if (kept > entityCap) {
            List<Infected> sorted = new ArrayList<>();
            for (Infected infected : potentialDespawns) {
                if (infected.isAlive()) sorted.add(infected);
            }
            sorted.sort(Comparator.comparingDouble(
                    i -> -nearestTargetDistanceSq(i, potentialTargets)));
            for (int i = 0; i < sorted.size() - entityCap; i++) {
                Infected infected = sorted.get(i);
                if (infected.getTarget() == null){
                    sorted.get(i).discard();
                }
            }
        }
    }
    private LivingEntity findNearestTarget(Entity from, List<LivingEntity> targets, double maxDistSq) {
        LivingEntity best = null;
        double bestDistSq = maxDistSq;

        for (LivingEntity target : targets) {
            if (!target.isAlive()) continue;
            double d = from.distanceToSqr(target);
            if (d <= bestDistSq) {
                bestDistSq = d;
                best = target;
            }
        }
        return best;
    }

    private double nearestTargetDistanceSq(Entity from, List<LivingEntity> targets) {
        double best = Double.MAX_VALUE;
        for (LivingEntity target : targets) {
            if (!target.isAlive()) continue;
            best = Math.min(best, from.distanceToSqr(target));
        }
        return best;
    }

    @Override
    protected void tickDeath() {
        if (level() instanceof ServerLevel serverLevel){
            if (deathTime == 0){
                playGlobalSound(Ssounds.MATRIARCH_DEATH_START.get());
                List<ServerPlayer> serverPlayers = serverLevel.players();
                for (ServerPlayer player : serverPlayers){
                    if (player.position().distanceTo(this.position()) < 240){
                        SporePacketHandler.sendToClient(new MatriarchSongInitializingPacket(true,false,this.getHealth(),7200),player);
                    }
                }
            }
            deathTime++;
            if (this.deathTime >= 1200) {
                playGlobalSound(Ssounds.MATRIARCH_DEATH_FINAL.get());
                this.remove(RemovalReason.KILLED);
                spawnCorpse();
            }
        }
        hurtTime = 20;
    }
    public int getCount(int i){
        return switch (i){
            case 1 -> 57;
            case 4 -> 59;
            case 5 -> 60;
            default -> 58;
        };
    }

    protected void spawnCorpse(){
        int partCount = matriarchBody.entities.length-1;
        List<ItemStack> loot = getDroppedItems();
        List<List<ItemStack>> distributedLoot = new ArrayList<>();
        for (int i = 0; i < partCount; i++) {
            distributedLoot.add(new ArrayList<>());
        }

        for (ItemStack stack : loot) {
            int baseAmount = stack.getCount() / partCount;
            int remainder = stack.getCount() % partCount;

            for (int i = 0; i < partCount; i++) {
                int amount = baseAmount + (i < remainder ? 1 : 0);
                if (amount > 0) {
                    distributedLoot.get(i).add(stack.copyWithCount(amount));
                }
            }
        }
        for (int i = 0;i<partCount;i++){
            CorpseEntity partEntity = new CorpseEntity(Sentities.CORPSE_PIECE.get(), level());
            for (ItemStack stack : distributedLoot.get(i)) {
                partEntity.addToInventory(stack);
            }
            partEntity.moveTo(matriarchBody.entities[i+1]);
            partEntity.setDeltaMovement(new Vec3(
                    (random.nextDouble() - random.nextDouble()) * 0.9,
                    random.nextDouble() * 0.6 + 0.3,
                    (random.nextDouble() - random.nextDouble()) * 0.9
            ));
            partEntity.setCorpseType(getCount(i+1));
            level().addFreshEntity(partEntity);
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int val, boolean bool) {
    }

    @Override
    public List<? extends String> getDropList() {
        return MatriarchConfig.SERVER.matriarch_drops.get();
    }

    public List<ItemStack> getDroppedItems() {
        List<ItemStack> drops = new ArrayList<>();

        if (getDropList() == null || getDropList().isEmpty()) {
            return drops;
        }

        for (String str : getDropList()) {
            String[] parts = str.split("\\|");
            if (parts.length < 4) continue; // Safety check

            ResourceLocation itemId = new ResourceLocation(parts[0]);
            Item item = ForgeRegistries.ITEMS.getValue(itemId);
            if (item == null) continue;

            ItemStack stack = new ItemStack(item);
            int minCount = Integer.parseUnsignedInt(parts[2]);
            int maxCount = Integer.parseUnsignedInt(parts[3]);
            int chancePercent = Integer.parseUnsignedInt(parts[1]);

            int quantity;
            if (minCount == maxCount) {
                quantity = maxCount;
            } else if (minCount >= 1 && maxCount >= 1) {
                quantity = random.nextInt(minCount, maxCount + 1);
            } else {
                quantity = 1;
            }

            if (random.nextFloat() < (chancePercent / 100F)) {
                stack.setCount(quantity);
                drops.add(stack);
            }
        }

        return drops;
    }
}
