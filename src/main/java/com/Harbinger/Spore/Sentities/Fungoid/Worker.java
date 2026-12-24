package com.Harbinger.Spore.Sentities.Fungoid;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Sentities.AI.AOEMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.FleeUntilUnseenGoal;
import com.Harbinger.Spore.Sentities.AI.HybridPathNavigation;
import com.Harbinger.Spore.Sentities.ArmorPersentageBypass;
import com.Harbinger.Spore.Sentities.BaseEntities.Fungoid;
import com.Harbinger.Spore.Sentities.ChunkLoaderMob;
import com.Harbinger.Spore.Sentities.MovementControls.SmoothLookControl;
import com.Harbinger.Spore.Sentities.MovementControls.WaterXlandMovement;
import com.Harbinger.Spore.Sentities.Organoids.Mound;
import com.Harbinger.Spore.Sentities.Projectile.ThrownTumor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerListener;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

import static com.Harbinger.Spore.ExtremelySusThings.Utilities.biomass;

public class Worker extends Fungoid implements RangedAttackMob , ArmorPersentageBypass , ChunkLoaderMob, ContainerListener {
    private static final EntityDataAccessor<Integer> ARM_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LEG_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TAIL_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> EXOSKELETON = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> MODEL_HEIGHT = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> FUNGOID_GROW_AN = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<BlockPos> CHECK_POSITION = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BLOCK_POS);
    private static final EntityDataAccessor<Boolean> JOURNEY = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BOOLEAN);
    protected SimpleContainer inventory;
    public static final float SWIM_VALUE = -1.5f;
    public static final int DIG_TIME = 60;
    public static final int SLOTS = 20;
    public int shootTimeOut;
    public int legOffset = 0;
    public int attackTick = 0;
    public int meleeTimeOut = 0;
    public int waterTicks = 0;
    public int rangedTicks = 0;
    public int damageTicks = 0;
    public int stepUpTicks = 0;
    public int digDownTicks = 0;
    public int digUpTicks = 0;
    public int jumpDelay = 0;
    protected int handRSlot = -1;
    protected int handLSlot = -1;
    public Worker(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        jumpControl = new Worker.FungoidJumpControl(this);
        this.moveControl = new WaterXlandMovement(this);
        this.navigation = new HybridPathNavigation(this,this.level());
        this.lookControl = new SmoothLookControl(this,3.0f,2.0f, 0.1f);
        this.inventory = new SimpleContainer(SLOTS) {
            @Override
            public void setChanged() {
                super.setChanged();
                Worker.this.containerChanged(this);
            }
        };
        this.inventory.addListener(this);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.worker_hp_small.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, MatriarchConfig.SERVER.worker_damage_small.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.worker_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 48)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    public void playAmbientSound() {
        SoundEvent soundevent = this.getAmbientSound();
        int level = getLevel();
        float voice = level == 2 ? 0.5f : level == 1 ? 0.75f : 1f;
        if (soundevent != null) {
            this.playSound(soundevent, this.getSoundVolume(), voice);
        }
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return Ssounds.WORKER_AMBIENT.get();
    }

    public void updateAttributes(){
        int i = getLevel();
        AttributeInstance hp = getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        if (hp != null){
            hp.setBaseValue(getHealthPerLevel(i));
        }
        if (damage != null){
            damage.setBaseValue(getDamagePerLevel(i));
        }
    }
    private double getHealthPerLevel(int i){
        return switch (i) {
            case 1 -> MatriarchConfig.SERVER.worker_hp_medium.get() * SConfig.SERVER.global_health.get();
            case 2 -> MatriarchConfig.SERVER.worker_hp_big.get() * SConfig.SERVER.global_health.get();
            default -> MatriarchConfig.SERVER.worker_hp_small.get() * SConfig.SERVER.global_health.get();
        };
    }
    private double getDamagePerLevel(int i){
        return switch (i) {
            case 1 -> MatriarchConfig.SERVER.worker_damage_medium.get() * SConfig.SERVER.global_damage.get();
            case 2 -> MatriarchConfig.SERVER.worker_damage_big.get() * SConfig.SERVER.global_damage.get();
            default -> MatriarchConfig.SERVER.worker_damage_small.get() * SConfig.SERVER.global_damage.get();
        };
    }
    public void countCounters(){
        if (meleeTimeOut > 0) meleeTimeOut--;
        if (waterTicks > 0) waterTicks--;
        if (rangedTicks > 0) rangedTicks--;
        if (damageTicks > 0) damageTicks--;
        if (stepUpTicks > 0) stepUpTicks--;
        if (shootTimeOut > 0) shootTimeOut--;
    }
    public void travel(Vec3 vec3) {
        if (jumpDelay > 0){
            super.travel(vec3.scale(0.1));
            return;
        }
        boolean dig = digDownTicks > 0 || digUpTicks > 0;
        if (dig){
            super.travel(vec3.scale(0.1));
            return;
        }
        boolean lv1 = getLevel() == 0;
        float swimValue1 = getTailType() == WorkerTail.WATER.getLevel() ? 0.35f : 0;
        float swimValue2 = getLegType() == WorkerLegs.WATER.getLevel() ? 0.5f : 0;
        float combine = swimValue1 + swimValue2;
        if (this.isEffectiveAi() && this.isInFluidType()) {
            if (combine > 0){
                if (horizontalCollision){
                    this.addDeltaMovement(new Vec3(0,0.1,0));
                }
                this.moveRelative(0.1F, vec3);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(combine));
            }else {
                super.travel(vec3);
            }
        } else {
            super.travel(swimValue2 > 0 || legOffset > 0 ? vec3.scale(0.1) : lv1 ? vec3.scale(1.1) : vec3);
        }
    }
    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }
    @Override
    public boolean addEffect(MobEffectInstance instance, @org.jetbrains.annotations.Nullable Entity entity) {
        if (instance.getEffect().getCategory() == MobEffectCategory.HARMFUL && instance.getAmplifier() < 1){
            return false;
        }
        return super.addEffect(instance, entity);
    }

    public int getAttackAnimTicks(){
        return attackTick;
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> entityDataAccessor) {
        boolean val = LEG_TYPE.equals(entityDataAccessor);
        boolean levelUp = LEVEL.equals(entityDataAccessor);
        int i = getLevel();
        int e = getLegType();
        int stepUp = i > 0 ? 1 : 0;
        stepUp = e == 2 ? 2 : stepUp;
        if (levelUp || val){
            if (val){
                setMaxUpStep(stepUp);
            }
            refreshDimensions();
        }
        if (levelUp){
            updateAttributes();
            setFungoidGrowAn(20);
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }

    public float getSwimValue(){
        float height = entityData.get(MODEL_HEIGHT);
        boolean offset = legOffset > 0;
        if (getLegType() == WorkerLegs.WATER.getLevel() || offset){
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,SWIM_VALUE));
        }else {
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,0));
        }
        return entityData.get(MODEL_HEIGHT);
    }
    public void setHandRSlot(int i){
        int val = SLOTS -1;
        if (i > val || i < 0){
            handRSlot = -1;
        }else {
            handRSlot = i;
        }
    }
    public void setHandLSlot(int i){
        int val = SLOTS -1;
        if (i > val || i < 0){
            handLSlot = -1;
        }else {
            handLSlot = i;
        }
    }
    public int getHandRSlot(){return handRSlot;}
    public int getHandLSlot(){return handLSlot;}

    public void countUpMelee(int e){
        if (meleeTimeOut < 20){
            meleeTimeOut = meleeTimeOut + e;
        }
    }
    public void countUpWater(int i){
        if (waterTicks < 10){
            waterTicks = waterTicks + i;
        }
    }
    public void countUpRange(){
        if (rangedTicks < 20){
            rangedTicks++;
        }
    }
    public void countUpDamageTicks(int i){
        if (damageTicks < 20){
            damageTicks  = damageTicks +i;
        }
    }
    public void countUpStep(){
        if (stepUpTicks < 30 && getLevel() == FungoidLevels.LARGE.getLevel()){
            stepUpTicks = stepUpTicks + 5;
        }
    }

    @Override
    public boolean hurt(DamageSource source, float val) {
        if (val > 10 && getLevel() == FungoidLevels.LARGE.getLevel()){
            countUpDamageTicks(5);
        }
        if (getExoskeleton()){
            val = (float) (val * (1 - (0.01f * MatriarchConfig.SERVER.worker_hardening_reduction.get())));
        }
        if (source.is(DamageTypes.IN_WALL) || Math.random() < 0.1){
            breakNearbyBlocks();
        }
        return super.hurt(source, val);
    }

    protected void breakNearbyBlocks() {
        this.getJumpControl().jump();
        int i = getLevel();
        if (i <= 0){
            return;
        }
        double breaking = i == 1 ? SConfig.SERVER.hyper_bd.get() : SConfig.SERVER.calamity_bd.get();
        MoveControl moveControl1 = getMoveControl();
        boolean below = moveControl1.getWantedY() < getY();
        boolean above = moveControl1.getWantedY() > getY();
        double digVal = below ? -1.5 : above ? 2 : 0.5;
        AABB aabb = getBoundingBox().inflate(0.2D).move(0, digVal, 0);
        if (above){
            countUpStep();
        }
        boolean add = canPickUpGrief();
        ItemStack tool = new ItemStack(Items.DIAMOND_PICKAXE);
        for (BlockPos pos : BlockPos.betweenClosed(
                Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ),
                Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {

            BlockState state = level().getBlockState(pos);
            float value = state.getDestroySpeed(this.level(),pos);
            if (breaking > value && breaking > -1  || state.is(biomass)) {
                interactBlock(pos, level(),add,tool);
            }
        }
    }
    public boolean interactBlock(BlockPos blockPos, Level level,boolean add,ItemStack tool) {
        BlockState state = level.getBlockState(blockPos);
        boolean solid = state.isSolidRender(level,blockPos);
        if (state.is(biomass)){
            return level.setBlock(blockPos, Sblocks.MEMBRANE_BLOCK.get().defaultBlockState(), 3);
        }
        if (solid && add && level() instanceof ServerLevel serverLevel){
            BlockEntity be = serverLevel.getBlockEntity(blockPos);
            List<ItemStack> drops = Block.getDrops(state, serverLevel, blockPos, be, this, tool);
            for (ItemStack stack1 : drops){
                getInventory().addItem(stack1);
            }
        }
        return level.destroyBlock(blockPos, false, this);
    }
    public void setDigUpTicks(){
        this.level().broadcastEntityEvent(this, (byte)6);
        digUpTicks = DIG_TIME;
    }
    public void setDigDownTicks(){
        this.level().broadcastEntityEvent(this, (byte)7);
        digDownTicks = DIG_TIME;
    }
    public int getDigUpTicks(){return digUpTicks;}
    public int getDigDownTicks(){return digDownTicks;}

    public void teleportAroundLocation(){
        BlockPos pos = getCheckPosition();
        if (pos == BlockPos.ZERO || getLevel() > 0){
            return;
        }
        this.moveTo(pos.getX(),pos.getY(),pos.getZ());
        setDigUpTicks();
        setCheckPosition(BlockPos.ZERO);
    }
    private void spawnEmergingParticles() {
        if (!(this.digDownTicks > 0 || this.digUpTicks > 0)) return;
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
        for (int l = 0; l < 5; l++) {
            if (!serverLevel.isLoaded(belowPos)) continue;

            double xi = randomsource.nextDouble() - 0.5;
            double zi = randomsource.nextDouble() - 0.5;
            serverLevel.sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM,stack),
                    x + xi, y - 0.1D, z + zi,
                    1,
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    (randomsource.nextDouble() - 0.5D) * 0.1D,
                    0.15F
            );
        }
    }
    private boolean hasPositiveAttackDamage(ItemStack stack) {
        if (stack.isEmpty()) return false;

        var modifiers = stack.getAttributeModifiers(EquipmentSlot.MAINHAND);
        for (AttributeModifier mod : modifiers.get(Attributes.ATTACK_DAMAGE)) {
            if (mod.getAmount() > 0) {
                return true;
            }
        }
        return false;
    }
    public void eatFood(){
        int hand = getHandLSlot();
        if (getHealth() < getMaxHealth() - 10 && hand != -1){
            ItemStack stack = getInventory().getItem(hand);
            if (stack.isEdible()){
                playSound(SoundEvents.GENERIC_EAT);
                this.heal(10);
                getInventory().getItem(hand).shrink(1);
            }
        }
    }
    private int fallHardness(){
        int i = getLevel();
        return switch (i) {
            case 0 -> 5;
            case 1 -> 10;
            default -> 15;
        };
    }

    @Override
    protected int calculateFallDamage(float fallDistance, float damageMultiplier) {
        return super.calculateFallDamage(fallDistance, damageMultiplier) - fallHardness();
    }
    public void handleInventoryManagement(){
        LivingEntity target = this.getTarget();
        boolean hurt = getHealth() < getMaxHealth();

        if (target != null){
            boolean dist = target.distanceToSqr(this) > 49;
            for (int i = 0;i<getInventory().getContainerSize();i++){
                ItemStack stack = getInventory().getItem(i);
                if (dist){
                    if (stack.getItem() instanceof BowItem){
                        setHandRSlot(i);
                        break;
                    }
                }else {
                    if (hasPositiveAttackDamage(stack)){
                        setHandRSlot(i);
                        break;
                    }
                }
            }
        }
        if (hurt){
            for (int i = 0;i<getInventory().getContainerSize();i++){
                ItemStack stack = getInventory().getItem(i);
                if (stack.isEdible()){
                    setHandLSlot(i);
                    break;
                }
            }
        }else {
            for (int i = 0;i<getInventory().getContainerSize();i++){
                ItemStack stack = getInventory().getItem(i);
                if (stack.getItem() instanceof BlockItem){
                    setHandLSlot(i);
                    break;
                }
            }
        }
        if (!canUseItem()){
            setHandRSlot(-1);
            setHandLSlot(-1);
        }
    }



    @Override
    public void tick() {
        super.tick();
        spawnEmergingParticles();
        if (attackTick > 0){
            attackTick--;
        }
        if (legOffset > 0){
            legOffset--;
        }
        if (digUpTicks > 0){
            digUpTicks--;
        }
        if (jumpDelay > 0){
            if (jumpDelay == 1){
                this.jumpControl.jump();
            }
            jumpDelay--;
        }
        if (digDownTicks > 0){
            if (digDownTicks == 1 && !level().isClientSide){
                teleportAroundLocation();
            }
            digDownTicks--;
        }
        tickAnim();

        if (tickCount % 20 == 0 && !level().isClientSide){
            int right = getHandRSlot();
            setItemSlot(EquipmentSlot.MAINHAND,canUseItem() && right != -1 ? getInventory().getItem(right).copy() : ItemStack.EMPTY);
            int left = getHandLSlot();
            setItemSlot(EquipmentSlot.OFFHAND,canUseItem() && left != -1 ? getInventory().getItem(left).copy() : ItemStack.EMPTY);


            if (getTarget() == null && getCheckPosition() != BlockPos.ZERO && getLevel() == 0 && random.nextInt(5) == 0){
                setDigDownTicks();
            }
            boolean water = isInWater();
            if (horizontalCollision || (water && verticalCollisionBelow)){
                breakNearbyBlocks();
            }
            if (water){
                countUpWater(2);
            }
            if (tickCount % 40 == 0){
                eatFood();
                handleInventoryManagement();
                if (getHealth() < getMaxHealth()){
                    heal(1);
                }
                countCounters();
                WorkerLegs legs;
                legs = waterTicks > 5 ? WorkerLegs.WATER : stepUpTicks > 5 ? WorkerLegs.ROUGH : WorkerLegs.NORMAL;
                setLegType(legs);
                setExoskeletonP(damageTicks > 0);
                WorkerTail tail;
                tail = rangedTicks > 0 ? WorkerTail.RANGED : waterTicks > 0 ? WorkerTail.WATER : WorkerTail.NORMAL;
                setTailType(tail);
                setArmType(meleeTimeOut > 10 ? WorkerArms.ATTACK : WorkerArms.NORMAL);
            }
            if (tickCount % 60 == 0){
                LivingEntity target = getTarget();
                boolean valid = target != null && target.hasLineOfSight(target);
                int rSlot = getHandRSlot();
                if (getTailType() == WorkerTail.RANGED.getLevel() && valid  && shootTimeOut <= 0){
                    for (int i = 0;i<random.nextInt(1,3);i++){
                        performRangedAttack(target,0);
                    }
                }
                if (rSlot != -1 && valid && this.getInventory().getItem(rSlot).getItem() instanceof BowItem){
                    performShot(target);
                }
            }
        }
    }
    public void performShot(LivingEntity entity) {
        Arrow abstractarrow = new Arrow(level(),this);
        abstractarrow.setEffectsFromItem(PotionUtils.setPotion(new ItemStack(Items.TIPPED_ARROW),Spotion.MYCELIUM_POTION.get()));
        double d0 = entity.getX() - this.getX();
        double d1 = entity.getY(0.3333333333333333D) - abstractarrow.getY();
        double d2 = entity.getZ() - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        abstractarrow.shoot(d0, d1 + d3 * (double)0.2F, d2, 1.6F, (float)(14 - this.level().getDifficulty().getId() * 4));
        this.level().addFreshEntity(abstractarrow);
    }

    @Override
    protected void registerGoals() {
        addTargettingGoals();
        goalSelector.addGoal(2,new FleeUntilUnseenGoal(this){
            @Override
            public boolean canUse() {
                return !shouldAttack() && super.canUse();
            }
        });
        goalSelector.addGoal(3, new WorkerSplitGoal(this));
        goalSelector.addGoal(3, new WorkerMergeGoal(this));
        goalSelector.addGoal(4, new Worker.GoToLocation(this));
        goalSelector.addGoal(4,new FungoidMeleeAttackGoal(this));
        goalSelector.addGoal(5, new RandomStrollGoal(this,1));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        float inflation = getLevel() == FungoidLevels.SMALL.getLevel() ? 1f :  3f;
        if (getLegType() == WorkerLegs.WATER.getLevel()){
            inflation = 2f;
        }
        return super.getDimensions(pose).scale(inflation);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (entity instanceof  LivingEntity living){
            if (living.getArmorValue() > 0){
                countUpMelee(5);
            }
            living.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),200,1));
        }
        attackTick = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
        return super.doHurtTarget(entity);
    }

    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.attackTick = 10;
        }else if (value == 5) {
            this.legOffset = 100;
        }else if (value == 6) {
            this.digUpTicks = DIG_TIME;
        }else if (value == 7) {
            this.digDownTicks = DIG_TIME;
        } else {
            super.handleEntityEvent(value);
        }
    }
    public boolean shouldAttack(){
        if (horizontalCollision){
            return true;
        }
        int level = getLevel();
        double health = getHealth();
        if (level == 0){
            return health > (getMaxHealth() * 0.75);
        }
        return health > (getMaxHealth() * 0.5);
    }

    public void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ARM_TYPE, WorkerArms.NORMAL.getLevel());
        this.entityData.define(LEG_TYPE, WorkerLegs.NORMAL.getLevel());
        this.entityData.define(TAIL_TYPE, WorkerTail.NORMAL.getLevel());
        this.entityData.define(EXOSKELETON, false);
        this.entityData.define(MODEL_HEIGHT, 0f);
        this.entityData.define(FUNGOID_GROW_AN, 0);
        this.entityData.define(CHECK_POSITION, BlockPos.ZERO);
        this.entityData.define(JOURNEY, false);
    }
    public void setCheckPosition(BlockPos pos){
        entityData.set(CHECK_POSITION,pos);
    }
    public BlockPos getCheckPosition(){return entityData.get(CHECK_POSITION);}
    public void setJourney(boolean val){entityData.set(JOURNEY,val);}
    public boolean getJourney(){return entityData.get(JOURNEY);}
    public int getGrowAnim(){return entityData.get(FUNGOID_GROW_AN);}
    public void setFungoidGrowAn(int val){entityData.set(FUNGOID_GROW_AN,val);}
    public void tickAnim(){
        int i = getGrowAnim();
        if (i > 0){
            setFungoidGrowAn(i-1);
        }
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("arm_type", entityData.get(ARM_TYPE));
        tag.putInt("leg_type", entityData.get(LEG_TYPE));
        tag.putInt("tail_type", entityData.get(TAIL_TYPE));
        tag.putBoolean("exoskeleton", entityData.get(EXOSKELETON));
        tag.putFloat("height", entityData.get(MODEL_HEIGHT));
        BlockPos pos = entityData.get(CHECK_POSITION);
        tag.putInt("posX",pos.getX());
        tag.putInt("posY",pos.getY());
        tag.putInt("posZ",pos.getZ());
        tag.putBoolean("journey",entityData.get(JOURNEY));
        tag.put("Inventory", this.inventory.createTag());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(ARM_TYPE, tag.getInt("arm_type"));
        this.entityData.set(LEG_TYPE, tag.getInt("leg_type"));
        this.entityData.set(TAIL_TYPE, tag.getInt("tail_type"));
        this.entityData.set(EXOSKELETON, tag.getBoolean("exoskeleton"));
        this.entityData.set(MODEL_HEIGHT, tag.getFloat("height"));
        int x = tag.getInt("posX");
        int y = tag.getInt("posY");
        int z = tag.getInt("posZ");
        entityData.set(CHECK_POSITION,new BlockPos(x,y,z));
        entityData.set(JOURNEY,tag.getBoolean("journey"));
        this.inventory.fromTag(tag.getList("Inventory", 10));
    }
    public SimpleContainer getInventory() { return inventory; }
    public int getArmType(){return entityData.get(ARM_TYPE);}
    public int getLegType(){return entityData.get(LEG_TYPE);}
    public int getTailType(){return entityData.get(TAIL_TYPE);}
    public boolean getExoskeleton(){return entityData.get(EXOSKELETON);}
    protected void setArmType(int type){entityData.set(ARM_TYPE,type);}
    protected void setLegType(int type){entityData.set(LEG_TYPE,type);}
    protected void setTailType(int type){entityData.set(TAIL_TYPE,type);}
    protected void setExoskeleton(boolean type){entityData.set(EXOSKELETON,type);}

    @Override
    public boolean canPickUpLoot() {
        return true;
    }

    public boolean canPickUpGrief(){
        int full = 0;
        int size = inventory.getContainerSize();
        for (int i = 0; i < size; i++) {
            ItemStack existing = inventory.getItem(i);
            if (!existing.isEmpty()){
                full++;
            }
        }
        return full < size * 0.5f;
    }

    @Override
    protected void pickUpItem(ItemEntity itemEntity) {
        ItemStack stack = itemEntity.getItem();
        if (stack.isEmpty()) return;

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack existing = inventory.getItem(i);
            if (!existing.isEmpty() && ItemStack.isSameItemSameTags(existing, stack)) {
                int space = existing.getMaxStackSize() - existing.getCount();
                if (space > 0) {
                    int moved = Math.min(space, stack.getCount());
                    existing.grow(moved);
                    stack.shrink(moved);
                    inventory.setChanged();
                    if (stack.isEmpty()) {
                        itemEntity.discard();
                        return;
                    }
                }
            }
        }
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).isEmpty()) {
                inventory.setItem(i, stack.copy());
                inventory.setChanged();
                itemEntity.discard();
                return;
            }
        }
    }

    @Override
    public void die(DamageSource p_21014_) {
        super.die(p_21014_);
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (!stack.isEmpty()) {
                ItemEntity entity = new ItemEntity(level(),this.getX(),this.getY(),this.getZ(),stack);
                level().addFreshEntity(entity);
            }
        }
    }

    public void setExoskeletonP(boolean type){
        boolean value = getLevel() == FungoidLevels.LARGE.getLevel();
        if (value){
            setExoskeleton(type);
        }else {
            setExoskeleton(false);
        }
    }
    public void setArmType(WorkerArms type){
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            setArmType(type.getLevel());
        }
    }
    public void setLegType(WorkerLegs type){
        int i = getLegType();
        if (getLevel() == FungoidLevels.MEDIUM.getLevel() && type != WorkerLegs.ROUGH){
            triggerLegAnim(i,type);
            setLegType(type.getLevel());
        }else if (getLevel() == FungoidLevels.LARGE.getLevel()){
            triggerLegAnim(i,type);
            setLegType(type.getLevel());
        }
    }
    public void triggerLegAnim(int i,WorkerLegs type){
        if (i != type.getLevel() && !level().isClientSide){
            this.legOffset = 100;
            this.level().broadcastEntityEvent(this, (byte)5);
        }
    }
    public void setTailType(WorkerTail type){
        int e = getTailType();
        if (e == type.getLevel()){
            return;
        }
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            if (type.getLevel() == WorkerTail.RANGED.getLevel()){
                shootTimeOut = 3;
            }
            setTailType(type.getLevel());
        }
    }
    public boolean canUseItem(){
        return getLevel() > FungoidLevels.SMALL.getLevel() && getArmType() == WorkerArms.NORMAL.getLevel();
    }


    @Override
    public void performRangedAttack(LivingEntity livingEntity, float v) {
        Vec3 vec3 = (new Vec3(0.5, 3.5, 0.0D)).yRot(-this.getYRot() * ((float)Math.PI / 180F) - ((float)Math.PI / 2F));
        ThrownTumor tumor = new ThrownTumor(level(), this);
        double dx = livingEntity.getX() - this.getX();
        double dy = livingEntity.getY() + livingEntity.getEyeHeight();
        double dz = livingEntity.getZ() - this.getZ();
        tumor.setMobEffect(Seffects.MYCELIUM.get());
        tumor.moveTo(position().add(vec3));
        tumor.shoot(dx, dy - tumor.getY() + Math.hypot(dx, dz) * 0.1F, dz, 2f, 8.0F);
        level().addFreshEntity(tumor);
    }

    @Override
    public float amountOfDamage(float value) {
        if (getArmType() == WorkerArms.ATTACK.getLevel()){
            int i = getLevel();
            return (float) (0.2f * getDamagePerLevel(i));
        }
        return value;
    }

    @Override
    public String getChunkId() {
        UUID ownerId = this.getUUID();
        return "worker_" + ownerId + "_";
    }

    @Override
    public boolean shouldLoadChunk() {
        return this.getLevel() == FungoidLevels.LARGE.getLevel() && getJourney();
    }

    @Override
    public int chunkLifeTicks() {
        return 400;
    }

    @Override
    public void containerChanged(Container container) {

    }
    public void setJumpDelay(){
        jumpDelay = 40;
    }

    private static class FungoidJumpControl extends JumpControl{
        private final Worker worker;
        public FungoidJumpControl(Worker mob) {
            super(mob);
            worker = mob;
        }

        @Override
        public void jump() {
            worker.countUpStep();
            tryToPlaceBlockBelow();
            super.jump();
        }
        public void tryToPlaceBlockBelow(){
            int leftHand = worker.getHandLSlot();
            boolean wantsUp = worker.moveControl.getWantedY() > worker.getY()+2;
            if (leftHand != -1 && wantsUp){
                ItemStack stack = worker.getInventory().getItem(leftHand);
                if (stack.getItem() instanceof BlockItem blockItem){
                    worker.level().setBlock(worker.blockPosition(),blockItem.getBlock().defaultBlockState(),3);
                    worker.getInventory().getItem(leftHand).shrink(1);
                    worker.setJumpDelay();
                    worker.level().broadcastEntityEvent(worker, (byte)4);
                }
            }
        }
    }

    private class FungoidMeleeAttackGoal extends AOEMeleeAttackGoal{
        public FungoidMeleeAttackGoal(PathfinderMob mob) {
            super(mob, 2, true,1.2 ,5, livingEntity -> {return TARGET_SELECTOR.test(livingEntity);});
        }

        @Override
        public boolean canUse() {
            return shouldAttack() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return shouldAttack() && super.canContinueToUse();
        }

        @Override
        public void tick() {
            super.tick();
            if (tickCount % 5 == 0 && mob instanceof Worker worker){
                LivingEntity livingentity = this.mob.getTarget();
                if (livingentity != null && livingentity.distanceToSqr(mob) > 100 && (!mob.isInWater() || !livingentity.isInWater())){
                    worker.countUpRange();
                }
            }
        }
    }


    public static class WorkerSplitGoal extends Goal {
        private final RandomSource randomSource = RandomSource.create();
        private final Worker worker;
        public WorkerSplitGoal(Worker worker) {
            this.worker = worker;
            this.setFlags(EnumSet.noneOf(Flag.class));
        }

        @Override
        public boolean canUse() {
            if (worker.level().isClientSide) return false;
            if (worker.getLevel() == 0) return false;
            if (worker.getTarget() == null && worker.getCheckPosition() != BlockPos.ZERO && !worker.getJourney()) return true;
            return !worker.shouldAttack();
        }

        @Override
        public void start() {
            if (!(worker.level() instanceof ServerLevel serverLevel)) return;
            Vec3 center = worker.position();
            float yaw = worker.getYRot();
            serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, center.x, center.y, center.z, 1, 0, 0, 0, 1);
            List<ItemStack> loot = new ArrayList<>();
            int childCount = Math.max(1, worker.getLevel());
            for (int i = 0; i < worker.getInventory().getContainerSize(); i++) {
                ItemStack s = worker.getInventory().getItem(i);
                if (!s.isEmpty()) loot.add(s.copy());
            }
            worker.getInventory().clearContent();
            List<ItemStack> clear = new ArrayList<>();
            for (int i = 0;i<=childCount;i++){
                Worker child = spawnChild(serverLevel, center, yaw, worker);
                if (!loot.isEmpty()){
                    int iteration = randomSource.nextInt(loot.size());
                    for(int e = 0;e<iteration;e++){
                        ItemStack stack = loot.get(randomSource.nextInt(loot.size()));
                        clear.add(stack);
                        child.getInventory().addItem(stack.copy());
                    }
                }
                if(!clear.isEmpty()){
                    for(ItemStack stack : clear){
                        loot.remove(stack);
                    }
                }
                clear.clear();
            }
            if (!loot.isEmpty()){
                for (ItemStack stack : loot){
                    if (stack.isEmpty()){
                        continue;
                    }
                    worker.level().addFreshEntity(new ItemEntity(worker.level(),worker.getX(),worker.getY(),worker.getZ(),stack));
                }
            }
            worker.discard();
        }

        private Worker spawnChild(ServerLevel level, Vec3 pos, float yaw, Worker parent) {
            float damage = parent.getMaxHealth() - parent.getHealth();
            damage = damage * 0.3f;
            Worker child = new Worker(Sentities.WORKER.get(), level);
            child.setJourney(parent.getJourney());
            child.setCheckPosition(parent.getCheckPosition());
            child.moveTo(pos.x, pos.y, pos.z, yaw, 0f);
            child.setHealth(child.getMaxHealth() - damage);
            level.addFreshEntity(child);
            return child;
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }
    }
    public static class WorkerMergeGoal extends Goal {
        private static final double SEARCH_RANGE = 24.0;
        private static final double MERGE_DISTANCE_SQ = 4.0; // ~2 blocks

        private final Worker worker;
        private Worker mergeTarget;
        public WorkerMergeGoal(Worker worker) {
            this.worker = worker;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (worker.level().isClientSide) return false;
            if (worker.getCheckPosition() != BlockPos.ZERO && !worker.getJourney()) return false;
            if (worker.getLevel() > 0) return false;
            if (worker.getHealth() < worker.getMaxHealth()) return false;
            if (!worker.isAlive()) return false;

            Worker candidate = findMergePartner();
            if (candidate == null) return false;

            this.mergeTarget = candidate;
            return true;
        }

        private Worker findMergePartner() {
            AABB box = worker.getBoundingBox().inflate(SEARCH_RANGE);
            List<Worker> workers = worker.level().getEntitiesOfClass(
                    Worker.class, box,
                    w -> w != worker
                            && w.isAlive()
                            && (w.getLevel() < 2)
            );
            Worker best = null;
            double bestDist = Double.MAX_VALUE;
            for (Worker w : workers) {
                double d = worker.distanceToSqr(w);
                if (d < bestDist) {
                    bestDist = d;
                    best = w;
                }
            }
            return best;
        }

        @Override
        public boolean canContinueToUse() {
            if (mergeTarget == null || !mergeTarget.isAlive() || mergeTarget.getLevel() > 1) return false;
            if (worker.getLevel() > 0) return false;
            if (worker.getHealth() < worker.getMaxHealth()) return false;
            return !(worker.distanceToSqr(mergeTarget) > SEARCH_RANGE * SEARCH_RANGE);
        }

        @Override
        public void start() {
        }

        @Override
        public void tick() {
            if (mergeTarget == null && worker.tickCount % 10 != 0) return;

            worker.getLookControl().setLookAt(mergeTarget, 30f, 30f);

            double distSq = worker.distanceToSqr(mergeTarget);
            if (distSq <= MERGE_DISTANCE_SQ) {
                if (worker.random.nextInt(5) == 0 && mergeTarget.isAlive()){
                    performMerge();
                }
                return;
            }
            PathNavigation nav = worker.getNavigation();
            if (nav.isDone()) {
                nav.moveTo(mergeTarget.getX(), mergeTarget.getY(), mergeTarget.getZ(), 1.2);
            }
        }

        private void performMerge() {
            if (mergeTarget == null) return;
            int level = mergeTarget.getLevel();
            if (level < FungoidLevels.LARGE.getLevel()) {
                SimpleContainer absorbed = worker.getInventory();
                SimpleContainer survivor = mergeTarget.getInventory();
                for (int i = 0; i < absorbed.getContainerSize(); i++) {
                    ItemStack s = absorbed.getItem(i);
                    if (s.isEmpty()) continue;
                    ItemStack leftover = s.copy();
                    survivor.addItem(leftover);
                    if (!leftover.isEmpty()) {
                        this.worker.level().addFreshEntity(new ItemEntity(
                                this.worker.level(), worker.getX(), worker.getY() + 0.5, worker.getZ(), leftover));
                    }
                    absorbed.setItem(i, ItemStack.EMPTY);
                }
                absorbed.setChanged();
                survivor.setChanged();
                mergeTarget.setLevel(level == 0 ? FungoidLevels.MEDIUM : FungoidLevels.LARGE);
                mergeTarget.heal(25);
                mergeTarget.setCheckPosition(mergeTarget.getCheckPosition() == BlockPos.ZERO ? worker.getCheckPosition() : BlockPos.ZERO);
                worker.discard();
            }
            mergeTarget = null;
        }

        @Override
        public void stop() {
            mergeTarget = null;
            worker.getNavigation().stop();
        }
    }

    public static class GoToLocation extends Goal {
        public final Worker infected;
        public int tryTicks;

        public GoToLocation(Worker infected1) {
            this.infected = infected1;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        protected void moveMobToBlock() {
            BlockPos pos = infected.getCheckPosition();
            this.infected.getNavigation().moveTo(pos.getX(),pos.getY(),pos.getZ(),1);
        }

        @Override
        public boolean canUse() {
            if (infected.tickCount % 40 != 0){
                return false;
            }
            boolean search = infected.getJourney();
            boolean location = infected.getCheckPosition() != BlockPos.ZERO;
            return search && location && infected.getTarget() == null;
        }

        @Override
        public void start() {
            this.moveMobToBlock();
            this.tryTicks = 0;
            super.start();
        }

        @Override
        public boolean canContinueToUse() {
            return infected.getTarget() == null || infected.getCheckPosition() != BlockPos.ZERO;
        }


        @Override
        public void tick() {
            super.tick();
            ++this.tryTicks;
            if (shouldRecalculatePath()) {
                this.moveMobToBlock();
                BlockPos pos = infected.getCheckPosition();
                if (pos.distToCenterSqr(this.infected.position()) < 36.0){
                    infected.setCheckPosition(BlockPos.ZERO);
                    infected.setJourney(false);
                    summonMound();
                }
            }
        }
        public void summonMound(){
            Mound mound = new Mound(Sentities.MOUND.get(),infected.level());
            mound.setMaxAge(4);
            mound.moveTo(infected.position());
            infected.level().addFreshEntity(mound);
        }

        public boolean shouldRecalculatePath() {
            return this.tryTicks % 40 == 0;
        }


        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
}
