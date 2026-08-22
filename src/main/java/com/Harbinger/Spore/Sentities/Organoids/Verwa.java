package com.Harbinger.Spore.Sentities.Organoids;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.EvolvedInfected.Knight;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class Verwa extends Organoid {
    public static final EntityDataAccessor<String> STORED_MOB = SynchedEntityData.defineId(Verwa.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> TIMER = SynchedEntityData.defineId(Verwa.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> STORED_VAR = SynchedEntityData.defineId(Verwa.class, EntityDataSerializers.INT);
    public AnimationState burst = new AnimationState();
    private int burstTimeout = 0;
    public Verwa(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("timer",entityData.get(TIMER));
        tag.putString("stored_mob",entityData.get(STORED_MOB));
        tag.putInt("stored_var",entityData.get(STORED_VAR));
    }
    public void setStoredVar(int i){
        entityData.set(STORED_VAR,i);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(TIMER, tag.getInt("timer"));
        entityData.set(STORED_MOB, tag.getString("stored_mob"));
        entityData.set(STORED_VAR, tag.getInt("stored_var"));
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(TIMER,0);
        this.entityData.define(STORED_MOB,"spore:knight");
        this.entityData.define(STORED_VAR,-1);
    }

    public Entity getStoredEntity(){
        ResourceLocation location = new ResourceLocation(this.entityData.get(STORED_MOB));
        EntityType<?> entityType = ForgeRegistries.ENTITY_TYPES.getValue(location);
        if (entityType != null){
            Entity entity = entityType.create(this.level());
            if (entity instanceof VariantKeeper keeper){
                keeper.setVariant(entityData.get(STORED_VAR));
            }
            return entity;
        }
        return new Knight(Sentities.KNIGHT.get(),this.level());
    }
    public void TickTimer(){
        this.entityData.set(TIMER,this.entityData.get(TIMER) +1);
        if (this.entityData.get(TIMER) > 40 && this.level().isClientSide){
            this.ClientAnimation();
        }
        if (this.entityData.get(TIMER) > 80){
            this.entityData.set(TIMER ,-1);
            SummonStoredEntity();
            this.tickBurrowing();
        }
    }

    @Override
    public List<String> getDropList() {
        List<? extends String> baseLoot = SConfig.DATAGEN.verwa_loot.get();
        List<? extends String> storedLoot = new ArrayList<>();

        if (getStoredEntity() instanceof Infected infected && !infected.getDropList().isEmpty()) {
            storedLoot = infected.getDropList();
        }
        if (getStoredEntity() instanceof UtilityEntity infected && !infected.getDropList().isEmpty()) {
            storedLoot = infected.getDropList();
        }
        List<String> combinedLoot = new ArrayList<>();
        combinedLoot.addAll(baseLoot);
        combinedLoot.addAll(storedLoot);
        return combinedLoot;
    }
    public void SummonStoredEntity(){
        Entity entity = this.getStoredEntity();
        awardHivemind();
        if (entity instanceof LivingEntity living){
            for (String string : SConfig.SERVER.verwa_effect.get()){
                MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation(string));
                if (effect != null){
                    living.addEffect(new MobEffectInstance(effect,600,1));
                }
            }
            if (living instanceof Infected infected){
                infected.setLinked(true);
                infected.setPersistent(true);
            }
            if (level() instanceof ServerLevel serverLevel && living instanceof Mob mob){
                mob.finalizeSpawn(serverLevel,level().getCurrentDifficultyAt(this.getOnPos()),MobSpawnType.SPAWNER,null,null);
            }
            if (living instanceof VariantKeeper keeper){
                keeper.setVariant(entityData.get(STORED_VAR));
            }
        }
        entity.moveTo(this.getX(),this.getY()+0.2,this.getZ());
        this.level().addFreshEntity(entity);
    }
    public void ClientAnimation(){
        if (this.burstTimeout <= 0) {
            this.burstTimeout = 40;
            this.burst.start(this.tickCount);
        } else {
            --this.burstTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.isEmerging() && this.entityData.get(TIMER) >= 0){
            this.TickTimer();
        }
    }

    @Override
    public boolean hurt(DamageSource source, float p_21017_) {
        if (this.isEmerging()){
            return false;
        }else{
            tickBurrowing();
        }
        return super.hurt(source, p_21017_);
    }

    @Override
    public int getEmerge_tick() {
        return 40;
    }

    @Override
    public int getBorrow_tick() {
        return 60;
    }

    @Override
    public void tickBurrowing(){
        int burrowing = this.entityData.get(BORROW);
        if (burrowing > this.getBorrow_tick()) {
            burrowing = -1;
            this.discard();
        }
        this.entityData.set(BORROW, burrowing + 1);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.verwa_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.ARMOR, SConfig.SERVER.verwa_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);

    }

    protected SoundEvent getAmbientSound() {
        return Ssounds.WOMB_AMBIENT.get();
    }

    protected SoundEvent getDeathSound() {
        return Ssounds.INF_DAMAGE.get();
    }

    public void setStoredMob(String storedMob){
        entityData.set(STORED_MOB,storedMob);
    }

    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance p_33283_, MobSpawnType p_33284_, @Nullable SpawnGroupData p_33285_, @Nullable CompoundTag p_33286_) {
        int i = SConfig.SERVER.verwa_summons.get().size();
        this.entityData.set(STORED_MOB,SConfig.SERVER.verwa_summons.get().get(this.random.nextInt(i)));
        return super.finalizeSpawn(serverLevelAccessor, p_33283_, p_33284_, p_33285_, p_33286_);
    }
}
