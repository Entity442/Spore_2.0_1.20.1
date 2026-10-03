package com.Harbinger.Spore.Sentities.AI;

import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.Carrier;
import com.Harbinger.Spore.Sentities.FlyingInfected;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class TransportInfected<T extends LivingEntity> extends Goal {
    public Mob mob;
    private final Class<T> partnerClass;
    protected final TargetingConditions partneerT;
    protected Level level;
    protected  final double speed;
    private final List<String[][]> Mobs = new ArrayList<>();
    @Nullable
    protected T partner;

    public TransportInfected(Mob mob, Class<T> partnerClass, double speed, List<List<? extends String>> en) {
        this.mob = mob;
        this.level = mob.level();
        this.partnerClass = partnerClass;
        this.speed = speed;
        for (List<? extends String> values : en){
            unpackData(values);
        }
        partneerT = TargetingConditions.forNonCombat().range(16).selector(this::compare);
        this.setFlags(EnumSet.of(Goal.Flag.TARGET));
    }
    private boolean compare(LivingEntity living){
        if (living == null){
            return false;
        }
        for (String[][] values : Mobs){
            for (String[] strings : values){
                String string = strings[0];
                String name = living.getEncodeId();
                if (name != null && name.equals(string)){
                    return true;
                }
            }
        }
        return false;
    }
    @Nullable
    private T getFreePartner() {
        List<T> list = this.level.getNearbyEntities(this.partnerClass, partneerT, this.mob, this.mob.getBoundingBox().inflate(32));
        double d0 = Double.MAX_VALUE;
        T inf = null;

        for(T inf1 : list) {
            if ( this.mob.distanceToSqr(inf1) < d0) {
                inf = inf1;
                d0 = this.mob.distanceToSqr(inf1);
            }
        }

        return inf;
    }


    protected void unpackData(List<? extends String> rawData){
        if (rawData == null || rawData.isEmpty()){
            return;
        }
        List<String[]> tempList = new ArrayList<>();
        for (String data : rawData) {
            if (data == null || data.isEmpty()) continue;
            // ✅ Fixed: Use correct delimiter "|"
            String[] parts = data.split("\\|");
            if (parts.length >= 3) {
                tempList.add(new String[]{parts[0].trim(), parts[1].trim(), parts[2].trim()});
            } else if (parts.length == 2) {
                tempList.add(new String[]{parts[0].trim(), parts[1].trim(), "1"});
            } else if (parts.length == 1) {
                tempList.add(new String[]{parts[0].trim(), "-1", "1"});
            }
        }
        Mobs.add(tempList.toArray(new String[0][0]));
    }
    @Override
    public boolean canUse() {
        if (this.mob.tickCount % 20 == 0){
            this.partner = this.getFreePartner();
        }
        return !mob.isVehicle() && mob.getTarget() == null && partner != null;
    }

    @Override
    public void tick() {
        if (!mob.isVehicle() && partner != null && !partner.isPassenger() && !(partner instanceof Carrier || partner instanceof FlyingInfected || partner instanceof Organoid)){
            this.mob.getLookControl().setLookAt(this.partner, 10.0F, (float)this.mob.getMaxHeadXRot());
             this.mob.getNavigation().moveTo(this.partner, this.speed);
             if (this.mob.distanceToSqr(partner) < 9.0D && !partner.isPassenger()){
             this.equip();}
        }
    }

    private void equip() {
        assert partner != null;
        partner.startRiding(mob);
    }
}
