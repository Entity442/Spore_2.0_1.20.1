package com.Harbinger.Spore.Sentities.EvolvedInfected;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Damage.SdamageTypes;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.AI.CustomMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.HurtTargetGoal;
import com.Harbinger.Spore.Sentities.AI.HybridPathNavigation;
import com.Harbinger.Spore.Sentities.AI.TransportInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.EvolvedInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Carrier;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.Sentities.Variants.NaiadVariants;
import com.Harbinger.Spore.Sentities.WaterInfected;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class Naiad extends EvolvedInfected implements WaterInfected, VariantKeeper, Carrier {
    public static final EntityDataAccessor<BlockPos> TERRITORY = SynchedEntityData.defineId(Naiad.class, EntityDataSerializers.BLOCK_POS);
    private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT = SynchedEntityData.defineId(Naiad.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TRIDENT_CHARGE = SynchedEntityData.defineId(Naiad.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> CHARGE_TICKS = SynchedEntityData.defineId(Naiad.class, EntityDataSerializers.INT);
    public int aggroTicks;
    private Vec3 chargeTarget;
    private int singTicks = 0;
    public Naiad(EntityType<? extends EvolvedInfected> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
        this.moveControl = new NaiadSwimControl(this);
        this.navigation = new HybridPathNavigation(this,this.level());
        setMaxUpStep(1);
    }

    @Override
    protected void addRegularGoals() {
        super.addRegularGoals();
        this.goalSelector.addGoal(1,new TransportInfected<>(this,Mob.class, 1.1, List.of(MatriarchConfig.SERVER.basic.get())){
            @Override
            public boolean canUse() {
                return getVariant() == NaiadVariants.HIPPO && super.canUse();
            }
        });
        this.goalSelector.addGoal(1, new NaiadChargeGoal(this));
        this.goalSelector.addGoal(3, new BreakBoatsGoal(this,1.2));
        this.goalSelector.addGoal(4, new CustomMeleeAttackGoal(this, 1, false) {
            @Override
            protected double getAttackReachSqr(LivingEntity entity) {
                return 5.0 + entity.getBbWidth() * entity.getBbWidth();}});
        this.goalSelector.addGoal(5, new FindWaterTerritoryGoal(this));
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8){
            @Override
            protected @Nullable Vec3 getPosition() {
                return Utilities.generatePositionAway(mob.position(),16);
            }
        });
    }

    @Override
    public boolean isNoGravity() {
        return isInWater();
    }

    @Override
    protected void addTargettingGoals(){
        this.goalSelector.addGoal(2, new HurtTargetGoal(this , livingEntity -> {return TARGET_SELECTOR.test(livingEntity);}, Infected.class).setAlertOthers(Infected.class));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>
                (this, LivingEntity.class,  true,livingEntity -> {return livingEntity instanceof Player || SConfig.SERVER.whitelist.get().contains(livingEntity.getEncodeId());}){
            @Override
            protected AABB getTargetSearchArea(double targetDistance) {
                return this.mob.getBoundingBox().inflate(targetDistance);
            }
        });
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>
                (this, LivingEntity.class,  true, livingEntity -> {return SConfig.SERVER.at_mob.get() && TARGET_SELECTOR.test(livingEntity);}){
            @Override
            protected AABB getTargetSearchArea(double targetDistance) {
                return this.mob.getBoundingBox().inflate(targetDistance);
            }
        });
    }

    public int getSingTicks(){
        return singTicks;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(TERRITORY,BlockPos.ZERO);
        this.entityData.define(DATA_ID_TYPE_VARIANT,0);
        this.entityData.define(TRIDENT_CHARGE,0);
        this.entityData.define(CHARGE_TICKS,0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TerritoryX",entityData.get(TERRITORY).getX());
        tag.putInt("TerritoryY",entityData.get(TERRITORY).getY());
        tag.putInt("TerritoryZ",entityData.get(TERRITORY).getZ());
        tag.putInt("Variant", this.getTypeVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        int tX = tag.getInt("TerritoryX");
        int tY = tag.getInt("TerritoryY");
        int tZ = tag.getInt("TerritoryZ");
        entityData.set(TERRITORY,new BlockPos(tX,tY,tZ));
        this.entityData.set(DATA_ID_TYPE_VARIANT, tag.getInt("Variant"));
    }
    public BlockPos getTerritory(){
        return entityData.get(TERRITORY);
    }
    public void setTerritory(BlockPos pos){
        entityData.set(TERRITORY,pos);
    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    public void travel(Vec3 input) {
        if (isCharging()) {
            this.move(MoverType.SELF, this.getDeltaMovement());
            return;
        }

        if (this.isEffectiveAi() && this.isInFluidType()) {
            this.moveRelative(0.1F, input);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(this.getVariant() == NaiadVariants.TRITON ? 0.75D : 0.85D));
        } else {
            super.travel(input);
        }
    }
    public int getTridentCharge(){
        return entityData.get(TRIDENT_CHARGE);
    }
    public void setTridentCharge(int value){
        entityData.set(TRIDENT_CHARGE,value);
    }
    public void tickCharge(){
        entityData.set(TRIDENT_CHARGE,entityData.get(TRIDENT_CHARGE)+1);
    }
    public boolean isCharging(){
        return entityData.get(CHARGE_TICKS) > 0;
    }

    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.naiad_loot.get();
    }
    @Override
    public DamageSource getCustomDamage(LivingEntity entity) {
        if (Math.random() < 0.3){
            return SdamageTypes.knight_damage(this);
        }
        return super.getCustomDamage(entity);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.naiad_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.15)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.naiad_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.naiad_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 48);
    }
    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor) {
        if (DATA_ID_TYPE_VARIANT.equals(dataAccessor)) {
            updateAttributes();
        }
        super.onSyncedDataUpdated(dataAccessor);
    }

    private void updateAttributes() {
        double val = getVariant() == NaiadVariants.TRITON ? 1.2 : 1;
        double health = SConfig.SERVER.naiad_hp.get() * val * SConfig.SERVER.global_health.get();
        double armor = SConfig.SERVER.naiad_armor.get() * val * SConfig.SERVER.global_armor.get();
        if (getVariant() == NaiadVariants.TURTLE){
            armor = armor * 2f;
        }

        AttributeInstance healthAttr = this.getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance armorAttr = this.getAttribute(Attributes.ARMOR);

        if (healthAttr != null) healthAttr.setBaseValue(health);
        if (armorAttr != null) armorAttr.setBaseValue(armor);
    }
    @Override
    public boolean doHurtTarget(Entity entity) {
        if (entity.isInFluidType()){
            if (entity instanceof LivingEntity living){
                living.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),  600, 0), this);
                living.addEffect(new MobEffectInstance(Seffects.MARKER.get(),200,1));
            }
            entity.setDeltaMovement(getDeltaMovement().add(0f,-1f,0));
        }
        return super.doHurtTarget(entity);
    }
    protected SoundEvent getAmbientSound() {
        return Ssounds.DROWNED_AMBIENT.get();
    }

    protected SoundEvent getDeathSound() {
        return Ssounds.INF_DAMAGE.get();
    }

    protected SoundEvent getStepSound() {
        return SoundEvents.DROWNED_STEP;
    }

    protected void playStepSound(BlockPos p_34316_, BlockState p_34317_) {
        this.playSound(this.getStepSound(), 0.15F, 1.0F);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance p_21435_, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        NaiadVariants variant =ProtoAround(level()) ? Util.getRandom(NaiadVariants.values(), this.random) : NaiadVariants.DEFAULT;
        setVariant(variant);
        return super.finalizeSpawn(serverLevelAccessor, p_21435_, p_21436_, p_21437_, p_21438_);
    }

    public NaiadVariants getVariant() {
        return NaiadVariants.byId(this.getTypeVariant() & 255);
    }

    public int getTypeVariant() {
        return this.entityData.get(DATA_ID_TYPE_VARIANT);
    }
    @Override
    public void setVariant(int i) {
        this.entityData.set(DATA_ID_TYPE_VARIANT,i > NaiadVariants.values().length || i < 0 ? 0 : i);
    }

    @Override
    public int amountOfMutations() {
        return NaiadVariants.values().length;
    }

    private void setVariant(NaiadVariants variant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, variant.getId() & 255);
    }
    @Override
    public String getMutation() {
        if (getTypeVariant() != 0){
            return this.getVariant().getName();
        }
        return super.getMutation();
    }

    public static class FindWaterTerritoryGoal extends Goal {
        private final Naiad naiad;
        private BlockPos targetPos;
        public int tryTicks;

        public FindWaterTerritoryGoal(Naiad naiad) {
            this.naiad = naiad;
        }

        @Override
        public boolean canUse() {
            if (naiad.aggroTicks > 0 || naiad.getTarget() != null){
                return false;
            }
            BlockPos territory = naiad.getTerritory();
            return territory.equals(BlockPos.ZERO) || territory.distToCenterSqr(naiad.position()) > 400;
        }


        @Override
        public void start() {
            Level level = naiad.level();
            BlockPos currentTerritory = naiad.getTerritory();
            this.tryTicks = 0;
            if (currentTerritory.equals(BlockPos.ZERO)) {
                // Find new territory
                targetPos = findNearestWaterBiome(level, naiad.blockPosition());
                if (targetPos != null) {
                    naiad.setTerritory(targetPos);
                }
            } else {
                // Use existing territory
                targetPos = currentTerritory;
            }
            if (targetPos != null){
                moveToBlock();
            }
        }
        public void moveToBlock(){
            naiad.getNavigation().moveTo(targetPos.getX(), targetPos.getY(), targetPos.getZ(), 1.0);
        }

        @Override
        public void tick() {
            super.tick();
            ++this.tryTicks;
            if (naiad.isInWater()){
                Vec3 motion = naiad.getDeltaMovement();
                BlockPos pos = naiad.getTerritory();
                Vec3 target = new Vec3(
                        pos.getX() - naiad.getX(),
                        pos.getY() - naiad.getY(),
                        pos.getZ() - naiad.getZ()
                );

                if (target.lengthSqr() > 1e-7) {
                    target = target.normalize().scale(0.1).add(motion.scale(0.45));
                }
                naiad.setDeltaMovement(target);
                naiad.getLookControl().setLookAt(target.x, target.y, target.z, 30F, 30F);
            }else {
                if (this.naiad.getTerritory() != BlockPos.ZERO && targetPos != null && shouldRecalculatePath()) {
                    this.moveToBlock();
                }
            }
        }

        @Override
        public boolean canContinueToUse() {
            return targetPos != null
                    && naiad.aggroTicks <= 0
                    && naiad.getTarget() == null
                    && targetPos.distToCenterSqr(naiad.position()) > 9;
        }

        public boolean shouldRecalculatePath() {
            return this.tryTicks % 40 == 0;
        }


        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        private BlockPos findNearestWaterBiome(Level level, BlockPos origin) {
            int range = 128;
            int step = 4;

            for (int r = 4; r <= range; r += step) {
                for (int i = 0; i < r * 2; i += step) {
                    BlockPos pos1 = origin.offset(r, 0, i - r);
                    BlockPos pos2 = origin.offset(-r, 0, i - r);
                    BlockPos pos3 = origin.offset(i - r, 0, r);
                    BlockPos pos4 = origin.offset(i - r, 0, -r);

                    BlockPos[] positions = {pos1, pos2, pos3, pos4};

                    for (BlockPos pos : positions) {
                        if (level.isLoaded(pos)) {
                            var biome = level.getBiome(pos);
                            if (biome.is(BiomeTags.IS_OCEAN) || biome.is(BiomeTags.IS_DEEP_OCEAN) || biome.is(BiomeTags.IS_RIVER)) {
                                BlockPos surfacePos = findWaterSurface(level, pos);
                                return surfacePos != null ? surfacePos : pos;
                            }
                        }
                    }
                }
            }
            return null;
        }

        private BlockPos findWaterSurface(Level level, BlockPos pos) {
            for (int y = level.getSeaLevel(); y > level.getMinBuildHeight(); y--) {
                BlockPos checkPos = new BlockPos(pos.getX(), y, pos.getZ());
                if (!level.getFluidState(checkPos).isEmpty() &&
                        level.getBlockState(checkPos.above()).isAir()) {
                    return checkPos;
                }
            }
            return null;
        }
    }
    public static class BreakBoatsGoal extends Goal {
        private final Naiad naiad;
        private Boat targetBoat;
        private int breakTime;
        private final double speedModifier;

        public BreakBoatsGoal(Naiad naiad, double speedModifier) {
            this.naiad = naiad;
            this.speedModifier = speedModifier;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            List<Boat> boats = naiad.level().getEntitiesOfClass(Boat.class,
                    naiad.getBoundingBox().inflate(16,32,16),
                    boat -> boat != null && !boat.isRemoved());

            if (boats.isEmpty()) return false;

            Boat closestBoat = null;
            double closestDistance = Double.MAX_VALUE;

            for (Boat boat : boats) {
                double distance = naiad.distanceToSqr(boat);
                if (distance < closestDistance) {
                    closestDistance = distance;
                    closestBoat = boat;
                }
            }

            if (closestBoat != null) {
                this.targetBoat = closestBoat;
                return true;
            }

            return false;
        }

        @Override
        public void start() {
            this.breakTime = 0;
            if (targetBoat != null && naiad.tickCount % 20 == 0) {
                naiad.getNavigation().moveTo(targetBoat, speedModifier);
            }
        }

        @Override
        public boolean canContinueToUse() {
            return targetBoat != null &&
                    !targetBoat.isRemoved() &&
                    naiad.distanceToSqr(targetBoat) <= 256.0;
        }

        @Override
        public void tick() {
            if (targetBoat == null || targetBoat.isRemoved()) {
                return;
            }
            if (naiad.isEyeInFluidType(naiad.getEyeInFluidType())){
                Vec3 vec3 = this.naiad.getDeltaMovement();
                Vec3 vec31 = new Vec3(targetBoat.getX() - this.naiad.getX(), targetBoat.getY() - this.naiad.getY(), targetBoat.getZ() - this.naiad.getZ());
                if (vec31.lengthSqr() > 1.0E-7D) {
                    vec31 = vec31.normalize().scale(0.25D).add(vec3.scale(0.01D));
                }
                this.naiad.setDeltaMovement(vec31.x, vec31.y, vec31.z);
            }
            naiad.getLookControl().setLookAt(targetBoat, 30.0F, 30.0F);

            double distance = naiad.distanceToSqr(targetBoat);
            if (naiad.tickCount % 20 == 0){
                naiad.getNavigation().moveTo(targetBoat, speedModifier);
            }
            if (distance < 9.0) {
                naiad.getLookControl().setLookAt(targetBoat, 30.0F, 30.0F);
                breakTime++;
                if (breakTime >= 20) {
                    breakBoat();
                }
            }
        }

        @Override
        public void stop() {
            this.targetBoat = null;
            this.breakTime = 0;
            naiad.getNavigation().stop();
        }

        private void breakBoat() {
            if (targetBoat != null && !targetBoat.isRemoved()) {
                Level level = naiad.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.SPLASH,
                            targetBoat.getX(), targetBoat.getY() + 0.5, targetBoat.getZ(),
                            10, 0.5, 0.5, 0.5, 0.1);

                    serverLevel.playSound(null, targetBoat.blockPosition(),
                            SoundEvents.WOOD_BREAK, SoundSource.HOSTILE, 1.0F, 1.0F);
                }

                if (!targetBoat.hasCustomName() && naiad.getRandom().nextFloat() < 0.8F) {
                    targetBoat.spawnAtLocation(new ItemStack(Items.STICK));
                }

                targetBoat.discard();

                stop();
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
    @Override
    public boolean hasLineOfSight(Entity entity) {
        if (entity instanceof LivingEntity living && living.isInWater() && living.getHealth() < living.getMaxHealth()){
            return true;
        }
        AttributeInstance instance = this.getAttribute(Attributes.FOLLOW_RANGE);
        if (instance != null){
            double value = instance.getValue()/2;
            if (entity.distanceTo(this) > value){
                return false;
            }
        }
        return super.hasLineOfSight(entity);
    }

    private static class NaiadSwimControl extends MoveControl {
        public NaiadSwimControl(Mob mob) {
            super(mob);
        }

        @Override
        public void tick() {
            if (!mob.isInWater()) {
                super.tick();
                return;
            }
            if (this.operation == MoveControl.Operation.MOVE_TO) {

                this.operation = MoveControl.Operation.WAIT;

                double dx = this.wantedX - mob.getX();
                double dy = this.wantedY - mob.getY();
                double dz = this.wantedZ - mob.getZ();


                // Look toward target
                float targetYaw = (float)(Mth.atan2(dz, dx) * 180F / Math.PI) - 90F;
                mob.setYRot(rotlerp(mob.getYRot(), -targetYaw, 10.0F));

                // Speed modifier
                double speed = this.speedModifier * mob.getAttributeValue(Attributes.MOVEMENT_SPEED);

                mob.setZza((float) speed);

                if (Math.abs(dy) > 1e-4) {
                    mob.setYya(dy > 0 ? (float)speed : (float)-speed);
                }
            }

        }
    }
    @Override
    public void aiStep() {
        super.aiStep();
        if (this.singTicks > 0) {
            --this.singTicks;
            for (int i = 0;i< random.nextInt(3,8);i++){
                double val = (random.nextDouble() - random.nextDouble()) * 4;
                Vec3 vec3 = this.position().add(val,0.5,val);
                level().addParticle(
                        ParticleTypes.NOTE,
                        vec3.x, vec3.y, vec3.z, 0, 0.01, 0
                );
            }
        }
    }
    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.singTicks = 10;
        }else {
            super.handleEntityEvent(value);
        }
    }

    @Override
    protected void positionRider(Entity entity, MoveFunction p_19958_) {
        super.positionRider(entity, p_19958_);
        if (tickCount % 200 == 0 && entity instanceof LivingEntity living){
            living.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING,600,0,false,false));
        }
    }

    void handleSirenNaiad(LivingEntity target, ServerLevel serverLevel){
        this.singTicks = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
        target.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),100,1));
        target.addEffect(new MobEffectInstance(MobEffects.CONFUSION,40,1));
        Vec3 end = target.position().add(0, target.getEyeHeight() * 0.5, 0);
        Vec3 vec3 = position();
        Vec3 direction = end.subtract(vec3);
        for (int i = 0; i <= 20; i++) {
            double progress = i / 20.0;
            double px = vec3.x + direction.x * progress;
            double py = vec3.y + direction.y * progress;
            double pz = vec3.z + direction.z * progress;

            serverLevel.sendParticles(
                    ParticleTypes.BUBBLE,
                    px, py, pz,1,0, 0, 0, 0
            );
        }
    }
    @Override
    public void tick() {
        super.tick();
        if (tickCount % 200 == 0 && getVariant() == NaiadVariants.TURTLE){
            AABB aabb = getBoundingBox().inflate(8);
            List<LivingEntity> entities  = level().getEntitiesOfClass(LivingEntity.class,aabb,entity -> entity instanceof Infected || entity instanceof UtilityEntity);
            for (LivingEntity living : entities){
                living.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,200,0,false,false));
            }
        }
        LivingEntity target = this.getTarget();
        if (target != null) {
            aggroTicks = 300;
            if (tickCount % 100 == 0 && getVariant() == NaiadVariants.BLOWING && hasLineOfSight(target) && !target.isBlocking() && level() instanceof ServerLevel serverLevel){
                handleSirenNaiad(target,serverLevel);
            }
        } else if (aggroTicks > 0) {
            aggroTicks--;
        }
        if (!isCharging() && getTridentCharge() < 200 && getVariant() == NaiadVariants.TRITON){
            tickCharge();
        }
        if (isInWater()){
            if (isCharging() && chargeTarget != null) {
                performChargeMovement();
            }
            Vec3 vec3 = target == null ? this.getDeltaMovement() : target.position();

            if (vec3.horizontalDistanceSqr() > 2.5E-7F) {
                double dx = vec3.x;
                double dy = vec3.y;
                double dz = vec3.z;

                double horizontal = Math.sqrt(dx * dx + dz * dz);

                float yaw = (float)(Mth.atan2(dz, dx) * (180F / Math.PI)) - 90F;

                float pitch = (float)(Mth.atan2(dy, horizontal) * (180F / Math.PI));

                this.setYRot(yaw);
                this.setXRot(pitch);

                this.yBodyRot = lerpRotation(this.yRotO, this.getYRot());
            }
        }else {
            if (isCharging()){
                stopCharge();
            }
        }
    }


    protected static float lerpRotation(float currentRotation, float targetRotation) {
        while(targetRotation - currentRotation < -180.0F) {
            currentRotation -= 360.0F;
        }

        while(targetRotation - currentRotation >= 180.0F) {
            currentRotation += 360.0F;
        }

        return Mth.lerp(0.2F, currentRotation, targetRotation);
    }
    private void performChargeMovement() {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        if (chargeTarget == null || !isCharging() || !this.isInWater()) {
            stopCharge();
            return;
        }

        Vec3 currentPos = this.position();
        Vec3 direction = chargeTarget.subtract(currentPos);

        if (direction.lengthSqr() < 1e-7) {
            stopCharge();
            return;
        }

        direction = direction.normalize();

        Vec3 currentMotion = this.getDeltaMovement();

        Vec3 boost = direction.scale(1.5)
                .add(currentMotion.scale(0.25));

        this.setDeltaMovement(boost);

        // particles
        if (this.tickCount % 2 == 0) {
            serverLevel.sendParticles(ParticleTypes.BUBBLE,
                    this.getX(), this.getY(), this.getZ(),
                    3, 0.3, 0.3, 0.3, 0.02);
            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP,
                    this.getX(), this.getY(), this.getZ(),
                    2, 0.2, 0.2, 0.2, 0.01);
        }

        // Collision detection
        List<Entity> entities = level().getEntities(this, this.getBoundingBox().inflate(1.5));
        for (Entity entity : entities) {
            if (entity instanceof LivingEntity living && Utilities.TARGET_SELECTOR.Test(living)){
                float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) + 4;
                entity.hurt(this.level().damageSources().trident(this, this), damage);
                entity.setDeltaMovement(direction.scale(1.5));
            }
        }

        // Tick down timer
        int t = entityData.get(CHARGE_TICKS) - 1;
        entityData.set(CHARGE_TICKS, t);

        if (t <= 0) {
            stopCharge();
        }
    }

    public void startCharge() {
        LivingEntity target = getTarget();
        if (target != null && isInWater()) {

            entityData.set(CHARGE_TICKS, 40);
            this.chargeTarget = target.position();

            this.playSound(SoundEvents.TRIDENT_RIPTIDE_3, 1.0F, 1.0F);

            // Initial burst
            Vec3 direction = target.position().subtract(this.position()).normalize();
            this.setDeltaMovement(direction.scale(1.2));

            setTridentCharge(0);
        }
    }


    public void stopCharge() {
        entityData.set(CHARGE_TICKS, 0);
        this.chargeTarget = null;

        Vec3 reduced = this.getDeltaMovement().scale(0.3);
        this.setDeltaMovement(reduced);

    }

    private static class NaiadChargeGoal extends Goal {
        private final Naiad naiad;
        private int cooldown;

        private NaiadChargeGoal(Naiad naiad) {
            this.naiad = naiad;
            this.cooldown = 0;
        }

        @Override
        public boolean canUse() {
            if (cooldown > 0) {
                cooldown--;
                return false;
            }

            LivingEntity target = naiad.getTarget();
            return naiad.getVariant() == NaiadVariants.TRITON
                    && naiad.getTridentCharge() >= 200
                    && target != null
                    && target.isAlive()
                    && naiad.isInWater()
                    && naiad.distanceToSqr(target) > 4.0
                    && naiad.distanceToSqr(target) < 256.0
                    && naiad.hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void start() {
            naiad.startCharge();
            cooldown = 100;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return false;
        }
    }
}
