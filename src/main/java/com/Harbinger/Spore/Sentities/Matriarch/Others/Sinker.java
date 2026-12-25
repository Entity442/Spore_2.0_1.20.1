package com.Harbinger.Spore.Sentities.Matriarch.Others;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sblocks;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

import java.util.List;

public class Sinker extends Organoid {
    public static final EntityDataAccessor<Integer> OPEN = SynchedEntityData.defineId(Sinker.class, EntityDataSerializers.INT);
    public Sinker(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(OPEN,0);
    }

    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.sinker_loot.get();
    }

    public int getSinkData(){return entityData.get(OPEN);}

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.sinkerHp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.sinkerArmor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 8)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10);
    }
    public void countOpen(){
        int i = entityData.get(OPEN);
        int emerging = this.entityData.get(EMERGE);
        if (emerging > 0){
            return;
        }
        if (i >= 40){
            tickBurrowing();
            return;
        }
        entityData.set(OPEN,i+1);
    }

    @Override
    public void tick() {
        super.tick();
        countOpen();
    }

    @Override
    public int getBorrow_tick() {
        return 10;
    }

    @Override
    public void tickBurrowing() {
        int burrowing = this.entityData.get(BORROW);
        if (burrowing > this.getBorrow_tick()) {
            burrowing = -1;
            if (level() instanceof ServerLevel serverLevel){
                blowUp(serverLevel);
            }
        }
        this.entityData.set(BORROW, burrowing + 1);
    }
    public void blowUp(ServerLevel serverLevel){
        int range = MatriarchConfig.SERVER.sinkerExplosion.get();
        Utilities.explodeCircle(serverLevel,this,getOnPos(),range,(float)(MatriarchConfig.SERVER.sinkerDamage.get() * 1f),10, entity -> {return entity instanceof LivingEntity livingEntity && Utilities.TARGET_SELECTOR_PREDICATE.test(livingEntity);});
        Utilities.convertBlocks(serverLevel,this,getOnPos(),range, Sblocks.BILE.get().defaultBlockState());
        this.discard();
    }
}
