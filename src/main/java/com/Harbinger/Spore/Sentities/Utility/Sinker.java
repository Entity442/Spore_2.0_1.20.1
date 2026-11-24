package com.Harbinger.Spore.Sentities.Utility;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class Sinker extends UtilityEntity {
    public static final EntityDataAccessor<Integer> GROW = SynchedEntityData.defineId(Sinker.class, EntityDataSerializers.INT);
    public Sinker(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(GROW,0);
    }
    public int getGrow(){return entityData.get(GROW);}

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        int growth = getEntityData().get(GROW) + 1;
        entityData.set(GROW,growth);
        player.displayClientMessage(Component.literal("Value = "+growth),true);
        return super.mobInteract(player, hand);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.matriarch_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ATTACK_DAMAGE, MatriarchConfig.SERVER.matriarch_melee_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.matriarch_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 256)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }
}
