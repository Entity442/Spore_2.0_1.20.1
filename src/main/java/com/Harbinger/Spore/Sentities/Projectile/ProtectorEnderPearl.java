package com.Harbinger.Spore.Sentities.Projectile;

import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.Sentities.EvolvedInfected.Protector;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class ProtectorEnderPearl extends AbstractArrow implements ItemSupplier {
    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(ProtectorEnderPearl.class, EntityDataSerializers.INT);
    public ProtectorEnderPearl(Level level) {
        super(Sentities.PRO_PEARL.get(), level);
    }
    public ProtectorEnderPearl(EntityType<ProtectorEnderPearl> acidBallEntityType, Level level) {
        super(acidBallEntityType, level);
    }
    public ProtectorEnderPearl(int var,Level level) {
        super(Sentities.PRO_PEARL.get(), level);
        entityData.set(VARIANT,var);
    }
    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(Items.ENDER_PEARL);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VARIANT, 0);
    }

    @Override
    protected void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (level() instanceof ServerLevel serverLevel){
            summonProtector(blockHitResult.getBlockPos(),serverLevel);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if (level() instanceof ServerLevel serverLevel){
            summonProtector(hitResult.getEntity().getOnPos(), serverLevel);
        }
    }

    public void summonProtector(BlockPos pos, ServerLevel serverLevel){
        Protector protector = new Protector(Sentities.PROTECTOR.get(),level());
        protector.setVariant(entityData.get(VARIANT));
        protector.moveTo(pos.getX(),pos.getY(),pos.getZ());
        protector.addEffect(new MobEffectInstance(MobEffects.REGENERATION,400,1,false,false));
        protector.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,200,0,false,false));
        protector.finalizeSpawn(serverLevel,serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED,null,null);
        level().addFreshEntity(protector);
        playSound(SoundEvents.ENDERMAN_TELEPORT);
        discard();
    }

    @Override
    public ItemStack getItem() {
        return new ItemStack(Items.ENDER_PEARL);
    }
}
