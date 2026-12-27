package com.Harbinger.Spore.Sentities.BaseEntities;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Damage.SdamageTypes;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.SporeSavedData;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sblocks.WallRemainsBlock;
import com.Harbinger.Spore.Sentities.*;
import com.Harbinger.Spore.Sentities.AI.FloatDiveGoal;
import com.Harbinger.Spore.Sentities.AI.HurtTargetGoal;
import com.Harbinger.Spore.Sentities.AI.InfectedConsumeFromRemains;
import com.Harbinger.Spore.Sentities.AI.InfectedPanicGoal;
import com.Harbinger.Spore.Sentities.AI.LocHiv.*;
import com.Harbinger.Spore.Sentities.Projectile.AcidBall;
import com.Harbinger.Spore.Sentities.Projectile.Vomit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.AbstractGlassBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

import static com.Harbinger.Spore.ExtremelySusThings.Utilities.biomass;
import static net.minecraft.world.entity.monster.Monster.isDarkEnoughToSpawn;

public class Infected extends UtilityEntity implements ColdWeakness, Enemy {
    public static final EntityDataAccessor<Integer> HUNGER = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> KILLS = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> EVOLUTION_POINTS = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> EVOLUTION = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Boolean> LINKED = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Boolean> PERSISTENT = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<String> ORIGIN = SynchedEntityData.defineId(Infected.class, EntityDataSerializers.STRING);
    @Nullable private BlockPos searchPos;
    @Nullable private LivingEntity partner;
    public Infected(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 16.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_OTHER, 16.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_POWDER_SNOW, -1.0F);
        this.xpReward = 5;
    }
    public List<? extends String> getDropList(){
        return List.of();
    }
    @Nullable
    public BlockPos getSearchPos() {return searchPos;}

    public void setSearchPos(@Nullable BlockPos searchPos) {this.searchPos = searchPos;}

    public void travel(Vec3 p_32858_) {
        if (this.isEffectiveAi() && this.isInFluidType()) {
            this.moveRelative(0.1F, p_32858_);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.6D));
            if (this.getTarget() == null) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -0.005D, 0.0D));
            }
        } else {
            super.travel(p_32858_);
        }

    }

    public void setFollowPartner(@Nullable LivingEntity followPartner) {
        this.partner = followPartner;
    }
    public LivingEntity getFollowPartner(){
        return this.partner;
    }

    public int getMaxAirSupply() {
        return 1200;
    }
    protected int increaseAirSupply(int p_28389_) {
        return this.getMaxAirSupply();
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        float f = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float f1 = (float) this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
        if (entity instanceof LivingEntity) {
            f += EnchantmentHelper.getDamageBonus(this.getMainHandItem(), ((LivingEntity) entity).getMobType());
            f1 += (float) EnchantmentHelper.getKnockbackBonus(this);
        }

        int i = EnchantmentHelper.getFireAspect(this);
        if (i > 0) {
            entity.setSecondsOnFire(i * 4);
        }

        boolean flag = entity.hurt(getCustomDamage(this), f);
        if (flag) {
            if (f1 > 0.0F && entity instanceof LivingEntity livingEntity) {
                livingEntity.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),  600, 0), this);
                livingEntity.knockback((double) (f1 * 0.5F), (double) Mth.sin(this.getYRot() * ((float) Math.PI / 180F)), (double) (-Mth.cos(this.getYRot() * ((float) Math.PI / 180F))));
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.6D, 1.0D, 0.6D));
            }

            this.doEnchantDamageEffects(this, entity);
            this.setLastHurtMob(entity);
        }
        if (entity instanceof Player player) {
            this.maybeDisableShield(player, this.getMainHandItem(), player.isUsingItem() ? player.getUseItem() : ItemStack.EMPTY);
        }
        return flag;
    }

    public void maybeDisableShield(Player p_21425_, ItemStack p_21426_, ItemStack p_21427_) {
        if (!p_21426_.isEmpty() && !p_21427_.isEmpty() && p_21426_.getItem() instanceof AxeItem && p_21427_.is(Items.SHIELD)) {
            float f = 0.25F + (float)EnchantmentHelper.getBlockEfficiency(this) * 0.05F;
            if (this.random.nextFloat() < f) {
                p_21425_.getCooldowns().addCooldown(Items.SHIELD, 100);
                this.level().broadcastEntityEvent(p_21425_, (byte)30);
            }
        }

    }
    public DamageSource getCustomDamage(LivingEntity entity) {
        if (Math.random() < 0.5){
            return SdamageTypes.infected_damage1(entity);
        }else if (Math.random() < 0.5){
            return SdamageTypes.infected_damage2(entity);
        }else  if (Math.random() < 0.5) {
            return SdamageTypes.infected_damage3(entity);
        }
        return this.damageSources().mobAttack(this);
    }


    public Predicate<LivingEntity> TARGET_SELECTOR = (entity) -> {
       return Utilities.TARGET_SELECTOR.Test(entity);
    };

    protected void addTargettingGoals(){
        this.goalSelector.addGoal(2, new HurtTargetGoal(this ,livingEntity -> {return TARGET_SELECTOR.test(livingEntity);}, Infected.class).setAlertOthers(Infected.class));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>
                (this, LivingEntity.class,  true,livingEntity -> {return livingEntity instanceof Player || SConfig.SERVER.whitelist.get().contains(livingEntity.getEncodeId());}));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>
                (this, LivingEntity.class,  true, livingEntity -> {return SConfig.SERVER.at_mob.get() && TARGET_SELECTOR.test(livingEntity);}));
      }

    protected void addRegularGoals(){
        this.goalSelector.addGoal(3,new LocalTargettingGoal(this));
        this.goalSelector.addGoal(4 , new BufferAI(this ));
        this.goalSelector.addGoal(3, new OpenDoorGoal(this, true) {
            @Override
            public boolean canUse() {
                return super.canUse() && getLinked() && SConfig.SERVER.higher_thinking.get();
            }
            @Override
            public void start() {
                this.mob.swing(InteractionHand.MAIN_HAND);
                super.start();
            }
        });
        this.goalSelector.addGoal(4, new SearchAreaGoal(this, 1.2));
        this.goalSelector.addGoal(5 , new InfectedPanicGoal(this , 1.5));
        this.goalSelector.addGoal(6,new FloatDiveGoal(this));
        this.goalSelector.addGoal(7, new InfectedConsumeFromRemains(this));
        this.goalSelector.addGoal(10,new FollowOthersGoal(this,Infected.class,entity ->{
            return true;
        }));
        this.goalSelector.addGoal(10,new FollowOthersGoal(this,Calamity.class,entity ->{
            return this instanceof EvolvingInfected;
        }));
    }

    @Override
    protected void registerGoals() {
        addTargettingGoals();
        addRegularGoals();
    }


    public boolean canStarve(){
        return SConfig.SERVER.should_starve.get() && entityData.get(EVOLUTION_POINTS) <= 0;
    }

    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide && tickCount % 20 == 0) {
            applyColdWeaknessEffects();
            handleStarvationProgress();
            if ((horizontalCollision || additionalBreakingTriggers()) && canGrief()) {
                breakNearbyBlocks();
            }

            if (horizontalCollision && isInWater()) {
                jumpInFluid(ForgeMod.WATER_TYPE.get());
            }
        }
    }
    public boolean additionalBreakingTriggers(){
        return false;
    }

    public boolean blockBreakingParameter(BlockState blockstate,BlockPos blockpos){
        return (blockstate.getBlock() instanceof AbstractGlassBlock || blockstate.getBlock() instanceof LeavesBlock) && blockstate.getDestroySpeed(level() ,blockpos) >= 0 && blockstate.getDestroySpeed(level() ,blockpos) < 2;
    }
    private void handleStarvationProgress() {
        if (!canStarve()) return;

        int currentHunger = getHunger();
        int hungerThreshold = SConfig.SERVER.hunger.get();
        boolean freezingPenalty = isInPowderSnow || isFreazing();
        int hungerIncrement = freezingPenalty ? 2 : 1;

        if (currentHunger < hungerThreshold) {
            setHunger(currentHunger + hungerIncrement);
        } else if (!hasEffect(Seffects.STARVATION.get())) {
            addEffect(new MobEffectInstance(Seffects.STARVATION.get(), 100, 0));
        }
    }
    private void applyColdWeaknessEffects() {
        if (!SConfig.SERVER.weaktocold.get()) return;
        if (!isInPowderSnow && !isFreazing()) return;

        if (hasEffect(Seffects.FROSTBITE.get())){
            return;
        }else {
            addEffect(new MobEffectInstance(Seffects.FROSTBITE.get(), 100, 0, true, true));
        }
    }
    private boolean canGrief() {
        return net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(level(), this);
    }

    protected void breakNearbyBlocks() {
        boolean brokeAny = false;
        AABB aabb = getBoundingBox().inflate(0.2D).move(0, 0.5, 0);

        for (BlockPos pos : BlockPos.betweenClosed(
                Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ),
                Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {

            BlockState state = level().getBlockState(pos);

            if (blockBreakingParameter(state, pos)) {
                brokeAny |= interactBlock(pos, level());
            }
        }

        if (!brokeAny && onGround()) {
            jumpFromGround();
        }
    }
    public boolean interactBlock(BlockPos blockPos, Level level) {
        BlockState state = level.getBlockState(blockPos);
        if (state.is(biomass)){
            return level.setBlock(blockPos, Sblocks.MEMBRANE_BLOCK.get().defaultBlockState(), 3);
        }
        return level.destroyBlock(blockPos, false, this);
    }


    public boolean isStarving(){
        return entityData.get(HUNGER) >= SConfig.SERVER.hunger.get() || this.hasEffect(Seffects.STARVATION.get());
    }

    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        if (this.getEvoPoints() >= SConfig.SERVER.min_kills.get() && this instanceof EvolvingInfected){
            return false;
        }
        return super.removeWhenFarAway(p_21542_);
    }

    public boolean isFreazing(){
        int i = Mth.floor(this.getX());
        int j = Mth.floor(this.getY());
        int k = Mth.floor(this.getZ());
        BlockPos blockpos = new BlockPos(i, j, k);
        Biome biome = this.level().getBiome(blockpos).value();
        return (SConfig.SERVER.weaktocold.get() && biome.getBaseTemperature() <= 0.2);
    }

    @Override
    public void awardKillScore(Entity entity, int i, DamageSource damageSource) {
        this.entityData.set(KILLS,entityData.get(KILLS) + 1);
        this.entityData.set(EVOLUTION_POINTS,entityData.get(EVOLUTION_POINTS) + 1);
        setHunger(0);
        super.awardKillScore(entity, i, damageSource);
    }
    public void setHunger(Integer count){entityData.set(HUNGER,count);}
    public int getHunger(){return entityData.get(HUNGER);}
    public void setKills(Integer count){
        entityData.set(KILLS,count);
    }
    public  int getKills(){return entityData.get(KILLS);}
    public void setEvoPoints(Integer count){
        entityData.set(EVOLUTION_POINTS,count);
    }
    public  int getEvoPoints(){return entityData.get(EVOLUTION_POINTS);}
    public void setLinked(Boolean count){
        entityData.set(LINKED,count);
    }
    public boolean getLinked(){return entityData.get(LINKED);}
    public int getEvolutionCoolDown(){return this.entityData.get(EVOLUTION);}
    public void setEvolution(int u){this.entityData.set(EVOLUTION,u);}
    public void setPersistent(Boolean count){
        entityData.set(PERSISTENT,count);
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("hunger",entityData.get(HUNGER));
        tag.putInt("kills",entityData.get(KILLS));
        tag.putInt("evo_points",entityData.get(EVOLUTION_POINTS));
        tag.putInt("evolution",entityData.get(EVOLUTION));
        tag.putBoolean("linked",entityData.get(LINKED));
        tag.putBoolean("persistent",entityData.get(PERSISTENT));
        tag.putString("origin",entityData.get(ORIGIN));
    }


    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(HUNGER, tag.getInt("hunger"));
        entityData.set(KILLS, tag.getInt("kills"));
        entityData.set(EVOLUTION,tag.getInt("evolution"));
        entityData.set(EVOLUTION_POINTS,tag.getInt("evo_points"));
        entityData.set(LINKED, tag.getBoolean("linked"));
        entityData.set(PERSISTENT, tag.getBoolean("persistent"));
        entityData.set(ORIGIN, tag.getString("origin"));
    }
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HUNGER, 0);
        this.entityData.define(KILLS, 0);
        this.entityData.define(EVOLUTION_POINTS, 0);
        this.entityData.define(LINKED,false);
        this.entityData.define(PERSISTENT,false);
        this.entityData.define(EVOLUTION,0);
        this.entityData.define(ORIGIN,origin());
    }

    public String origin(){return "";}
    public void setOrigin(String string){
        entityData.set(ORIGIN,string);
    }
    public String getOrigin(){
        return entityData.get(ORIGIN);
    }


    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.hasEffect(Seffects.STARVATION.get()) && source == this.damageSources().generic() && this.level() instanceof ServerLevel serverLevel){
            double x0 = this.getX() - (random.nextFloat() - 0.1) * 0.1D;
            double y0 = this.getY() + (random.nextFloat() - 0.25) * 0.25D * 5;
            double z0 = this.getZ() + (random.nextFloat() - 0.1) * 0.1D;
            serverLevel.sendParticles(Sparticles.SPORE_PARTICLE.get(), x0, y0, z0, 4,0, 0, 0,1);
        }
        if (source.getDirectEntity() instanceof AcidBall || source.getDirectEntity() instanceof Vomit){
            return  false;
        }
        if (source.getDirectEntity() != null){
            this.setSearchPos(new BlockPos((int)source.getDirectEntity().getX(),(int)source.getDirectEntity().getY(),(int)source.getDirectEntity().getZ()));
        }
        return super.hurt(source, amount);
    }

    public static boolean checkMonsterInfectedRules(EntityType<? extends Infected> entityType, ServerLevelAccessor levelAccessor, MobSpawnType type, BlockPos pos, RandomSource source) {
        if (levelAccessor instanceof ServerLevel serverLevel){
            MatriarchDataStorage  dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
            if (dataStorage.getGlobalCull()){
                return false;
            }
        }

        if (levelAccessor.getDifficulty() != Difficulty.PEACEFUL){
            if (SConfig.SERVER.daytime_spawn.get() && entityType.getCategory() != Sentities.EXPERIMENTS && levelAccessor.canSeeSky(pos)){
                return true;
            }
            return furtherSpawnParameters(entityType,levelAccessor,type,pos,source);
        }
        return false;
    }
    private static boolean furtherSpawnParameters(EntityType<? extends Infected> p_219014_,ServerLevelAccessor levelAccessor, MobSpawnType type, BlockPos pos, RandomSource source){
        MinecraftServer server = levelAccessor.getServer();
        if (server != null){
            if (server.getPlayerList().getPlayers().isEmpty()){
                return false;
            }
        }
        if (p_219014_ instanceof WaterInfected){
            return levelAccessor.getFluidState(pos.below()).is(FluidTags.WATER);
        }
        return isDarkEnoughToSpawn(levelAccessor, pos, source) && checkMobSpawnRules(p_219014_, levelAccessor, type, pos, source);
    }


    @Override
    public boolean addEffect(MobEffectInstance effectInstance, @org.jetbrains.annotations.Nullable Entity entity) {
        if (entityData.get(HUNGER) >= SConfig.SERVER.hunger.get() && (effectInstance.getEffect() == MobEffects.HEAL || effectInstance.getEffect() == MobEffects.REGENERATION)){
           setHunger(0);
        }
        return super.addEffect(effectInstance, entity);
    }


    @Override
    public void die(DamageSource source) {
        placeRemains(source);
        placeFrozenRemains();
        if (entityData.get(PERSISTENT)){
            for (int i = 0; i < random.nextInt(1,4);i++){
                super.die(source);
            }
        }else{
            super.die(source);
        }
    }
    private void placeRemains(DamageSource source) {

        if (!this.hasEffect(Seffects.STARVATION.get())) return;
        if (!source.is(DamageTypes.GENERIC)) return;

        if (level().isClientSide()) return;

        AABB aabb = this.getBoundingBox().inflate(1);
        RandomSource random = level().getRandom();

        for (BlockPos blockPos : BlockPos.betweenClosed(
                Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ),
                Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {

            BlockState groundState = level().getBlockState(blockPos);
            BlockPos abovePos = blockPos.above();
            BlockState aboveState = level().getBlockState(abovePos);

            if (!groundState.isSolidRender(level(), blockPos)) continue;
            if (!aboveState.isAir()) continue;

            if (random.nextFloat() < 0.9f) {
                BlockState growth = random.nextBoolean()
                        ? Sblocks.GROWTHS_BIG.get().defaultBlockState()
                        : Sblocks.GROWTHS_SMALL.get().defaultBlockState();

                level().setBlock(abovePos, growth, 3);
            }
            if (random.nextFloat() < 0.3f) {

                BlockState remains;

                if (random.nextBoolean()) {
                    Direction randomHorizontal = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                    remains = Sblocks.WALL_REMAINS.get()
                            .defaultBlockState()
                            .setValue(WallRemainsBlock.FACING, randomHorizontal);
                } else {
                    remains = Sblocks.REMAINS.get().defaultBlockState();
                }

                level().setBlock(abovePos, remains, 3);
                break;
            }
        }
    }
    private void placeFrozenRemains(){
        if ((isFreazing() || getTicksFrozen() > 0) && Math.random() < 0.3){
            AABB aabb = this.getBoundingBox().inflate(1);
            for(BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                BlockState blockState = level().getBlockState(blockpos);
                BlockState above = level().getBlockState(blockpos.above());
                if (!level().isClientSide() && blockState.isSolidRender(level(),blockpos) && above.isAir()){
                    if (Math.random() < 0.3){
                        level().setBlock(blockpos.above(), Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
                        break;
                    }
                }
            }
        }
    }
    @org.jetbrains.annotations.Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance p_21435_, MobSpawnType spawnType, @org.jetbrains.annotations.Nullable SpawnGroupData p_21437_, @org.jetbrains.annotations.Nullable CompoundTag p_21438_) {
        setDefaultLinkage(serverLevelAccessor,spawnType);
        spawnWithPoints();
        return super.finalizeSpawn(serverLevelAccessor, p_21435_, spawnType, p_21437_, p_21438_);
    }
    public void setDefaultLinkage(ServerLevelAccessor level, MobSpawnType spawnType){
        if (level instanceof ServerLevel serverLevel){
            SporeSavedData data = SporeSavedData.getDataLocation(serverLevel);
            boolean protoWorld = data != null && data.getAmountOfHiveminds() >= SConfig.SERVER.proto_spawn_world_mod.get();
            boolean matriarch = !MatriarchDataStorage.MATRIARCH_LIST.isEmpty();
            if (matriarch || protoWorld){
                this.setLinked(true);
                if (spawnType == MobSpawnType.REINFORCEMENT){
                    return;
                }
                if (Math.random() < (MatriarchConfig.SERVER.evo_chance_wd.get() * 0.01) && this instanceof EvolvingInfected evolvingInfected){
                    if (evolvingInfected instanceof EvolvedInfected){
                        this.setEvoPoints(this.getEvoPoints()+SConfig.SERVER.min_kills_hyper.get());
                        this.setEvolution(SConfig.SERVER.evolution_age_hyper.get());
                    }else{
                        this.setEvoPoints(this.getEvoPoints()+SConfig.SERVER.min_kills.get());
                        this.setEvolution(SConfig.SERVER.evolution_age_human.get());
                    }
                }
                if (MatriarchConfig.SERVER.enchantChance_wd.get()){
                    enchantEquipment();
                }
            }
        }
    }
    public void spawnWithPoints(){
        if (!SConfig.SERVER.at_mob.get() && Math.random() < 0.3 && this instanceof EvolvingInfected){
            this.setEvoPoints(SConfig.SERVER.min_kills.get());
        }
    }

    public void enchantEquipment(){
        if (this instanceof ArmedInfected armedInfected){
            armedInfected.enchantItems(this);
        }
    }

    @Override
    public boolean hasLineOfSight(Entity entity) {
        if (entity instanceof LivingEntity livingEntity && livingEntity.hasEffect(Seffects.MARKER.get())){
            return true;
        }
        return super.hasLineOfSight(entity);
    }
    @Override
    protected void dropCustomDeathLoot(DamageSource source, int val, boolean bool) {
        super.dropCustomDeathLoot(source, val, bool);
        if (getDropList() == null){return;}
        if (!getDropList().isEmpty()){
            for (String str : getDropList()){
                String[] string = str.split("\\|" );
                ItemStack itemStack = new ItemStack(Objects.requireNonNull(ForgeRegistries.ITEMS.getValue(new ResourceLocation(string[0]))));
                int m = 1;
                if (Integer.parseUnsignedInt(string[2]) == Integer.parseUnsignedInt(string[3])){
                    int o = Integer.parseUnsignedInt(string[3]);
                    m = val > 0 ? random.nextInt(o,o+val) : o;
                } else {if (Integer.parseUnsignedInt(string[2]) >= 1 && Integer.parseUnsignedInt(string[2]) >= 1){
                    int v1 = Integer.parseUnsignedInt(string[2]);
                    int v2 = Integer.parseUnsignedInt(string[3]);
                    float e = m * (0.15f * val);
                    int i = e > val ? (int) e : val;
                    m = random.nextInt(v1, v2+i);
                }}
                int value = Integer.parseUnsignedInt(string[1])+(val*10);
                if (Math.random() < (value / 100F)) {
                    itemStack.setCount(m);
                    ItemEntity item = new ItemEntity(level(), this.getX() , this.getY(),this.getZ(),itemStack);
                    item.setPickUpDelay(10);
                    level().addFreshEntity(item);}}
        }
    }

    public String getMutation(){
        return null;
    }

    @Override
    public ColdEndurance getEndurance() {
        return ColdEndurance.INFECTED;
    }
}
