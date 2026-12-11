package com.Harbinger.Spore.Sentities.BaseEntities;

import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.ColdEndurance;
import com.Harbinger.Spore.Sentities.ColdWeakness;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Cradle;
import com.Harbinger.Spore.Sentities.Organoids.HiveTumor;
import com.Harbinger.Spore.Sentities.Organoids.Mound;
import com.Harbinger.Spore.Sentities.Organoids.Proto;
import com.Harbinger.Spore.Sentities.Organoids.Womb;
import com.Harbinger.Spore.Sentities.Projectile.AcidBall;
import com.Harbinger.Spore.Sentities.Projectile.Vomit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;

import javax.annotation.Nullable;
import java.util.List;

public class Organoid extends UtilityEntity implements Enemy, ColdWeakness {
    public static final EntityDataAccessor<Integer> BORROW = SynchedEntityData.defineId(Organoid.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> EMERGE = SynchedEntityData.defineId(Organoid.class, EntityDataSerializers.INT);
    protected Organoid(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.xpReward = 25;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround()){
            this.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0, 1, 0));
        }
        if (!level().isClientSide){
            if (this.isEmerging()){
                despawnIfHardFloor();
                this.tickEmerging();
            } else if (this.isBurrowing()){
                this.tickBurrowing();
            }
        }
        if (tickCount % 200 == 0 && !(this instanceof Proto || this instanceof Mound)){
            regulateSpawns();
        }
        spawnEmergingParticles();
    }
    public void despawnIfHardFloor(){
        BlockPos pos = this.getOnPos();
        BlockState state = level().getBlockState(pos);
        if (!state.isSolidRender(level(),pos) || state.liquid()){
            return;
        }
        if (state.getDestroySpeed(level(),pos) > 4 || state.getDestroySpeed(level(),pos) < 0){
            discard();
        }
    }
    protected SoundEvent getHurtSound(DamageSource p_34327_) {
        return Ssounds.ORGANOID_DAMAGE.get();
    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public boolean dampensVibrations() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float p_21017_) {
        if (source.getDirectEntity() instanceof AcidBall || source.getDirectEntity() instanceof Vomit){
            return  false;
        }
        return super.hurt(source, p_21017_);
    }

    public int getEmerge_tick(){
        return 20;
    }
    public  int getBorrow_tick(){return 20;}

    public boolean isEmerging(){
        return this.entityData.get(EMERGE) > 0;
    }
    public void tickEmerging(){
        int emerging = this.entityData.get(EMERGE);
        if (emerging > this.getEmerge_tick())
            emerging = -1;
        this.entityData.set(EMERGE, emerging + 1);
    }
    public boolean isBurrowing(){
        return this.entityData.get(BORROW) > 0;
    }
    public void tickBurrowing(){
        int burrowing = this.entityData.get(BORROW);
        if (burrowing > this.getBorrow_tick()) {
            burrowing = -1;
        }
        this.entityData.set(BORROW, burrowing + 1);
    }

    public int getEmerge(){
        return entityData.get(EMERGE);
    }
    public int getBorrow(){return entityData.get(BORROW);}

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BORROW, 0);
        this.entityData.define(EMERGE, 0);
    }
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor p_33282_, DifficultyInstance p_33283_, MobSpawnType p_33284_, @Nullable SpawnGroupData p_33285_, @Nullable CompoundTag p_33286_) {
        this.tickEmerging();
        return super.finalizeSpawn(p_33282_, p_33283_, p_33284_, p_33285_, p_33286_);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.tickCount % 20 == 0 && this.getHealth() < this.getMaxHealth() && this.getTicksFrozen() <=0){
            setHealth(getHealth()+1);
        }
    }

    public void awardHivemind(){
        CompoundTag data = this.getPersistentData();
        if (data.contains("hivemind")) {
            int summonerUUID = data.getInt("hivemind");
            Level level = this.level();
            Entity summoner = level.getEntity(summonerUUID);

            if (summoner instanceof Proto smartMob) {
                int decision = data.getInt("decision");
                int member = data.getInt("member");
                smartMob.praisedForDecision(decision,member);
            }
        }
    }
    public void punishHivemind(){
        CompoundTag data = this.getPersistentData();
        if (data.contains("hivemind")) {
            int summonerUUID = data.getInt("hivemind");
            Level level = this.level();
            Entity summoner = level.getEntity(summonerUUID);

            if (summoner instanceof Proto smartMob) {
                int decision = data.getInt("decision");
                int member = data.getInt("member");
                smartMob.punishForDecision(decision,member);
            }
        }
    }

    private void spawnEmergingParticles() {
        if (!(this.isEmerging() || this.isBurrowing())) return;
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        double x = this.getX();
        double y = this.getY();
        double z = this.getZ();
        RandomSource randomsource = this.getRandom();

        BlockPos belowPos = BlockPos.containing(x, y - 1, z);
        BlockState state = serverLevel.getBlockState(belowPos);
        if (state.isAir()){
            return;
        }
        ItemStack stack = new ItemStack(state.getBlock());
        if (stack.isEmpty()){
            return;
        }
        for (int l = 0; l < this.getNumberOfParticles(); l++) {
            // Safely get block state
            if (!serverLevel.isLoaded(belowPos)) continue;

            double xi = randomsource.nextDouble() - 0.5;
            double zi = randomsource.nextDouble() - 0.5;
            serverLevel.sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM,stack),
                    x + xi, y - 0.1D, z + zi,
                    1,  // Reduced particle count
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    0.15F
            );
        }
    }

    public int getNumberOfParticles(){
        return 2;
    }

    public boolean isCloseCombatant(){return false;}
    @Override
    public boolean addEffect(MobEffectInstance instance, @org.jetbrains.annotations.Nullable Entity entity) {
        if (instance.getEffect().getCategory() == MobEffectCategory.HARMFUL && instance.getAmplifier() < 1){
            return false;
        }
        return super.addEffect(instance, entity);
    }
    public void regulateSpawns(){
        AABB aabb = this.getBoundingBox().inflate(6);
        List<Entity> entityList = level().getEntities(this,aabb, entity -> {return entity instanceof Organoid && !(entity instanceof Proto || entity instanceof Mound || entity instanceof HiveTumor || entity instanceof Cradle || entity instanceof Womb);});
        if (entityList.size() > 4){
            tickBurrowing();
        }
    }

    @Override
    public ColdEndurance getEndurance() {
        return ColdEndurance.EVOLVED;
    }
}
