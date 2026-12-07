package com.Harbinger.Spore.Sentities.Projectile;


import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.Core.Sparticles;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.network.PlayMessages;

public class VomitPteroBall extends AbstractArrow {
    public VomitPteroBall(Level level) {
        super(Sentities.PTERO_VOMIT_BALL.get(),level);
    }

    public VomitPteroBall(EntityType<VomitPteroBall> acidBallEntityType, Level level) {
        super(acidBallEntityType, level);
    }

    public VomitPteroBall(PlayMessages.SpawnEntity spawnEntity, Level level) {
        super(Sentities.PTERO_VOMIT_BALL.get(),level);
    }


    @Override
    public void tick() {
        super.tick();
        makeBile();
        if (this.inGround || this.isInFluidType())
            this.discard();
    }
    private void makeBile(){
        for (int i = 0; i<8;i++){
            float movement1 = (this.random.nextFloat() - this.random.nextFloat()) * 0.5f;
            float movement2 = (this.random.nextFloat() - this.random.nextFloat()) * 0.5f;
            float movement3 = (this.random.nextFloat() - this.random.nextFloat()) * 0.5f;
            level().addParticle(Sparticles.VOMIT_BONE.get(),this.getX()+movement1,this.getY()+movement2,this.getZ()+movement3,0,0,0);
        }
    }


    public static VomitPteroBall shoot(Level world, LivingEntity entity, float power, double damage) {
        VomitPteroBall entityarrow = new VomitPteroBall(Sentities.PTERO_VOMIT_BALL.get(), world);
        entityarrow.setOwner(entity);
        entityarrow.moveTo(entity.getX(), entity.getY()+1.2D ,entity.getZ());
        entityarrow.shoot(entity.getViewVector(1).x, entity.getViewVector(1).y, entity.getViewVector(1).z, power * 2, 0);
        entityarrow.setBaseDamage(damage);
        world.addFreshEntity(entityarrow);
        return entityarrow;
    }

    public static VomitPteroBall shoot(LivingEntity entity, LivingEntity target, float damage) {
        VomitPteroBall entityarrow = new VomitPteroBall(Sentities.PTERO_VOMIT_BALL.get(), entity.level());
        entityarrow.setOwner(entity);
        double dx = target.getX() - entity.getX();
        double dy = target.getY() + target.getEyeHeight() - 2;
        double dz = target.getZ() - entity.getZ();
        entityarrow.moveTo(entity.getX(), entity.getY()+1.2D ,entity.getZ());
        entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * 0.2F, dz, 2, 4.0F);
        entityarrow.setBaseDamage(damage);
        entity.level().addFreshEntity(entityarrow);

        return entityarrow;
    }

    protected void onHitBlock(BlockHitResult blockHitResult) {
        BlockPos pos = blockHitResult.getBlockPos();
        AreaEffectCloud cloud = new AreaEffectCloud(level(),pos.getX(),pos.getY(),pos.getZ());
        cloud.addEffect(new MobEffectInstance(Seffects.MARKER.get(),1200,1));
        cloud.setDuration(100);
        cloud.setRadius(6);
        level().addFreshEntity(cloud);
        discard();
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }


    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        if (hitResult.getEntity() instanceof LivingEntity living && Utilities.TARGET_SELECTOR.Test(living)){
            super.onHitEntity(hitResult);
            living.hurtTime = 0;
            living.invulnerableTime = 0;
            addStuff(living);
        }
    }
    void addStuff(LivingEntity living){
        living.addEffect(new MobEffectInstance(Seffects.MARKER.get(),1200,1));
        living.addEffect(new MobEffectInstance(MobEffects.WITHER,200,1));
        living.addEffect(new MobEffectInstance(MobEffects.CONFUSION,100,1));
    }
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.SLIME_JUMP_SMALL;
    }

    @Override
    protected void doPostHurtEffects(LivingEntity entity) {
        super.doPostHurtEffects(entity);
        entity.setArrowCount(entity.getArrowCount() - 1);
    }

}
