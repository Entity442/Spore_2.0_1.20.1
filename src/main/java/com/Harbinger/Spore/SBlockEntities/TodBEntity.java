package com.Harbinger.Spore.SBlockEntities;

import com.Harbinger.Spore.Core.SblockEntities;
import com.Harbinger.Spore.Core.Sitems;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.SporeSavedData;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.AmbientBlockSparks;
import com.Harbinger.Spore.Sentities.AmbientSparks;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TodBEntity extends BlockEntity implements AnimatedEntity{
    public List<AmbientBlockSparks> sparks = new ArrayList<>();
    private int ticks;
    private int side;
    private boolean hasBrain = false;
    private boolean active = false;
    private int activeTicks;
    public TodBEntity(BlockPos pos, BlockState state) {
        super(SblockEntities.TOD.get(), pos, state);
        side = setSide(state);
    }
    private int setSide(BlockState state){
        if (state.getBlock().getStateDefinition().getProperty("facing") instanceof DirectionProperty directionProperty){
            return state.getValue(directionProperty).get3DDataValue();
        }
        return 2;
    }
    @Override
    public int getTicks() {
        return ticks;
    }
    public void setSide(int i){this.side = i;}
    public int getSide(){return this.side;}
    @Override
    protected void saveAdditional(CompoundTag tag) {
        tag.putInt("side",getSide());
        tag.putBoolean("brain",HasBrain());
        tag.putBoolean("active",isActive());
        super.saveAdditional(tag);
    }
    public boolean HasBrain() {
        return hasBrain;
    }
    public void setBrain(boolean hasBrain) {
        this.setChanged();
        this.hasBrain = hasBrain;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean hasBrain) {
        this.setChanged();
        this.active = hasBrain;
    }

    @Override
    public void load(CompoundTag tag) {
        setSide(getSide());
        setBrain(tag.getBoolean("brain"));
        setActive(tag.getBoolean("active"));
        super.load(tag);
    }


    public void tickBlockEntity(){
        if (ticks < 360){
            ticks++;
        }else{
            ticks = 0;
        }
    }
    public void setActiveTicks(){activeTicks++;}
    public int getActiveTicks(){return activeTicks;}

    public void handleSparks(){
        if (sparks.isEmpty()){
            return;
        }
        Iterator<AmbientBlockSparks> it = sparks.iterator();
        while (it.hasNext()) {
            AmbientBlockSparks spark = it.next();
            spark.TickSpark();
            if (spark.life >= spark.maxLife) {
                it.remove();
            }
        }
    }
    public void addSpark(AmbientBlockSparks spark){
        sparks.add(spark);
    }
    public List<AmbientBlockSparks> getSparks(){
        return sparks;
    }
    public static void playSoundPlayer(Level level, BlockPos pos, int range, SoundEvent event){
        AABB aabb = new AABB(pos.getX()-range,pos.getY()-range,pos.getZ()-range,pos.getX()+range,pos.getY()+range,pos.getZ()+range);
        List<Player> players = level.getEntitiesOfClass(Player.class,aabb);
        for (Player player : players){
            player.playNotifySound(event,SoundSource.AMBIENT,1,1);
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, TodBEntity todBEntity) {
        todBEntity.handleSparks();
        todBEntity.tickBlockEntity();
        if (todBEntity.isActive()){
            int activeTicks = todBEntity.activeTicks;
            if (activeTicks % 10 == 0){
                playSoundPlayer(level,pos,16,Ssounds.ELECTRIC.get());
                RandomSource randomSource = RandomSource.create();
                Vec3 vec3 = new Vec3(pos.getX(),pos.getY(),pos.getZ());
                todBEntity.addSpark(new AmbientBlockSparks(Utilities.generatePositionAway(vec3,6),vec3,randomSource.nextInt(10,31)));
            }
            if (activeTicks % 110 == 0){
                playSoundPlayer(level,pos,8,Ssounds.TGP_ACTIVE.get());
            }
            todBEntity.setActiveTicks();
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, TodBEntity todBEntity) {
        if (todBEntity.isActive()){todBEntity.setActiveTicks();}
        if (todBEntity.getActiveTicks() > 200){
            killNaturalSpawning(level);
            level.removeBlock(pos,false);
            level.explode(null,pos.getX(),pos.getY(),pos.getZ(),6, Level.ExplosionInteraction.BLOCK);
        }
    }
    public static void killNaturalSpawning(Level level){
        if (level instanceof ServerLevel serverLevel){
            MatriarchDataStorage dataStorage = MatriarchDataStorage.getDataLocation(serverLevel);
            dataStorage.setGlobalCull(true);
            for (Entity entity : serverLevel.getAllEntities()){
                if (entity instanceof UtilityEntity living){
                    if (living.hasCustomName()){
                        continue;
                    }
                    living.discard();
                }
            }
        }
    }

    public InteractionResult onUse(Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (!HasBrain() && stack.getItem() == Sitems.MATRIARCH_NEOCORTEX_FRAGMENT.get()){
            setBrain(true);
            stack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        if (HasBrain() && checkForHiveminds(player.level(),player) && !isActive()){
            setActive(true);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }
    public boolean checkForHiveminds(Level level,Player player){
        if (level instanceof ServerLevel serverLevel){
            SporeSavedData savedData = SporeSavedData.getDataLocation(serverLevel);
            if (savedData.getAmountOfHiveminds() > 0 || !MatriarchDataStorage.MATRIARCH_LIST.isEmpty()){
                player.displayClientMessage(Component.translatable("hivemind_remaining"),true);
                return false;
            }
        }
        return true;
    }
}
