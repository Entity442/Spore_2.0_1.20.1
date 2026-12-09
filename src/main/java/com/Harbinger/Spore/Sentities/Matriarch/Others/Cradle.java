package com.Harbinger.Spore.Sentities.Matriarch.Others;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Matriarch.CradleGrabTentacle;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class Cradle extends Organoid {
    private final CradleGrabTentacle tentacle;
    public Cradle(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        tentacle = new CradleGrabTentacle(this,new Vec3(0,1.5,0),new Vec3(0,7.5,0));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    public void tick() {
        super.tick();
        tentacle.applyIK();
    }
    public CradleGrabTentacle getTentacle(){return tentacle;}

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.matriarch_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ATTACK_DAMAGE, MatriarchConfig.SERVER.matriarch_melee_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.matriarch_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }
}
