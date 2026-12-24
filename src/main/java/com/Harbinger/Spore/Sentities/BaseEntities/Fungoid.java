package com.Harbinger.Spore.Sentities.BaseEntities;

import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.ColdEndurance;
import com.Harbinger.Spore.Sentities.ColdWeakness;
import com.Harbinger.Spore.Sentities.Fungoid.FungoidLevels;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

public class Fungoid extends UtilityEntity implements Enemy, ColdWeakness {
    protected static final EntityDataAccessor<Integer> LEVEL = SynchedEntityData.defineId(Fungoid.class, EntityDataSerializers.INT);
    public Fungoid(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(LEVEL, FungoidLevels.SMALL.getLevel());
    }
    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("fungoid_level", entityData.get(LEVEL));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(LEVEL, tag.getInt("fungoid_level"));
    }
    public int getLevel(){return entityData.get(LEVEL);}
    public void setLevel(FungoidLevels level){entityData.set(LEVEL,level.getLevel());}

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource p_21239_) {
        return Ssounds.FUNGOID_HURT.get();
    }

    @Override
    public ColdEndurance getEndurance() {
        if (getLevel() == FungoidLevels.LARGE.getLevel()){
            return ColdEndurance.CALAMITY;
        }
        if (getLevel() == FungoidLevels.MEDIUM.getLevel()){
            return ColdEndurance.HYPER;
        }
        return ColdEndurance.EVOLVED;
    }
}
