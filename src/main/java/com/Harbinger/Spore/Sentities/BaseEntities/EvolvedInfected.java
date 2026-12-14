package com.Harbinger.Spore.Sentities.BaseEntities;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.SporeSavedData;
import com.Harbinger.Spore.Sentities.ColdEndurance;
import com.Harbinger.Spore.Sentities.EvolvedInfected.Scamper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import static com.Harbinger.Spore.ExtremelySusThings.Utilities.biomass;

public class EvolvedInfected extends Infected {
    public EvolvedInfected(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean blockBreakingParameter(BlockState blockstate, BlockPos blockpos) {
        return super.blockBreakingParameter(blockstate, blockpos) || blockstate.is(biomass);
    }

    @Override
    protected boolean canRide(Entity entity) {
        if (entity instanceof Infected || entity instanceof UtilityEntity){
            return super.canRide(entity);
        }
        return false;
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if(this.level().getDifficulty() == Difficulty.HARD && amount < 10000 && amount > getDamageCap() && SConfig.SERVER.damagecap.get()){
            return super.hurt(source, (float) getDamageCap());
        }
        return super.hurt(source, amount);
    }
    public double getDamageCap(){
        return getMaxHealth()/3;
    }
    @Override
    public ColdEndurance getEndurance() {
        return ColdEndurance.EVOLVED;
    }
    @Override
    public boolean canStarve() {
        return false;
    }

    protected SoundEvent getHurtSound(DamageSource p_34327_) {
        return Ssounds.EVOLVE_HURT.get();
    }
    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return this.getLinked() && !(this instanceof Scamper);
    }

    public boolean ProtoAround(Level level){
        if (level instanceof ServerLevel serverLevel){
            SporeSavedData data = SporeSavedData.getDataLocation(serverLevel);
            boolean val = !MatriarchDataStorage.MATRIARCH_LIST.isEmpty();
            if (data != null && data.getAmountOfHiveminds() > 0 || val){
                return true;
            }else {
                return Math.random() < 0.5f;
            }
        }
        return false;
    }
}
