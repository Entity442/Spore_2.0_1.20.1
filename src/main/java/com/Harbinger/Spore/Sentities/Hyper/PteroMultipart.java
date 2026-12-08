package com.Harbinger.Spore.Sentities.Hyper;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.entity.PartEntity;


public class PteroMultipart  extends PartEntity<Ptero> {
    public final Ptero parentMob;
    public final String name;
    protected final EntityDimensions size;
    public PteroMultipart(Ptero parent, String name, float s , float s2) {
        super(parent);
        this.size = EntityDimensions.scalable(s, s2);
        this.refreshDimensions();
        this.parentMob = parent;
        this.name = name;
    }


    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {

    }
    public boolean is(Entity entity) {
        return this == entity || this.parentMob == entity;
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        throw new UnsupportedOperationException();
    }

    public EntityDimensions getDimensions(Pose p_31023_) {
        return this.size;
    }

    public boolean shouldBeSaved() {
        return false;
    }

    public boolean isPickable() {
        return true;
    }

    @Override
    protected void defineSynchedData() {

    }

    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() == this.parentMob){
            return false;
        }
        return !this.isInvulnerableTo(source) && parentMob.hurt(source, amount);
    }
}
