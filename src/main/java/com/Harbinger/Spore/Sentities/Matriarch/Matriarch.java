package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Matriarch extends UtilityEntity implements Enemy {
    private static final EntityDataAccessor<Float> ROTATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<BlockPos> LOOK_LOCATION = SynchedEntityData.defineId(Matriarch.class, EntityDataSerializers.BLOCK_POS);
    protected final IkMatriarchBody matriarchBody;
    protected final IkMatriarchCoolingTendrils seg1Tentacle1;
    protected final IkMatriarchCoolingTendrils seg1Tentacle2;
    protected final IkMatriarchCoolingTendrils seg1Tentacle3;
    protected final IkMatriarchCoolingTendrils seg2Tentacle1;
    protected final IkMatriarchCoolingTendrils seg2Tentacle2;
    protected final IkMatriarchCoolingTendrils seg2Tentacle3;
    protected final IkMatriarchCoolingTendrils seg2Tentacle4;
    protected final IkMatriarchCoolingTendrils seg2Tentacle5;
    protected final IkMatriarchCoolingTendrils seg3Tentacle1;
    protected final IkMatriarchCoolingTendrils seg3Tentacle2;
    protected final IkMatriarchCoolingTendrils seg3Tentacle3;
    protected final IkMatriarchCoolingTendrils seg3Tentacle4;
    protected final IkMatriarchCoolingTendrils seg3Tentacle5;
    protected final IkMatriarchCoolingTendrils seg4Tentacle1;
    protected final IkMatriarchCoolingTendrils seg4Tentacle2;
    protected final IkMatriarchCoolingTendrils seg4Tentacle3;
    private final MatriarchMultipart[] parts;
    public final List<MatriarchMultipart> tempList = new ArrayList<>();
    public final List<IkMatriarchCoolingTendrils> cooling_tentacles = new ArrayList<>();
    protected final IkMatriarchCoolingTendrils[] coolingTendrils;
    public Matriarch(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        int o = 0;
        matriarchBody = new IkMatriarchBody(this,"mainNeck",7,new Vec3(0,2,0),new Vec3(17,13,0));
        tempList.addAll(Arrays.asList(matriarchBody.hitboxes));
        seg1Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],12,++o,new Vec3(0,1,0),new Vec3(-9,2,3));
        seg1Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],13,++o,new Vec3(0,1,0.25),new Vec3(-8,2,0));
        seg1Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[1],12,++o,new Vec3(0,1,-0.25),new Vec3(-8,2,-3));
        seg2Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],11,++o,new Vec3(0,1,0.5),new Vec3(-7,1,2));
        seg2Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],15,++o,new Vec3(0,1,0),new Vec3(-10,0,0));
        seg2Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],14,++o,new Vec3(0,1,-0.25),new Vec3(-7,3,-2));
        seg2Tentacle4 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],11,++o,new Vec3(0,1,0.5),new Vec3(-8,5,1));
        seg2Tentacle5 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[2],7,++o,new Vec3(0,1,0.25),new Vec3(-5,7,-1));
        seg3Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],12,++o,new Vec3(0,1,0.25),new Vec3(-5,4,1.5));
        seg3Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],11,++o,new Vec3(0,1,0),new Vec3(-5,6,0));
        seg3Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],12,++o,new Vec3(0,1,-0.25),new Vec3(-5,4,-1.5));
        seg3Tentacle4 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],10,++o,new Vec3(0,1,0.5),new Vec3(2,4,0));
        seg3Tentacle5 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[3],13,++o,new Vec3(0,1,-0.5),new Vec3(4,4,0));
        seg4Tentacle1 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],8,++o,new Vec3(0,1,0.25),new Vec3(-5,8,3));
        seg4Tentacle2 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],7,++o,new Vec3(0,1,0),new Vec3(-5,8,0));
        seg4Tentacle3 = new IkMatriarchCoolingTendrils(this,matriarchBody.hitboxes[4],9,++o,new Vec3(0,1,-0.25),new Vec3(-5,7,-3));
        parts = tempList.toArray(new MatriarchMultipart[0]);
        coolingTendrils = cooling_tentacles.toArray(new IkMatriarchCoolingTendrils[0]);
        this.setId(ENTITY_COUNTER.getAndAdd(this.parts.length + 1) + 1);
    }
    @Override
    public void setId(int va) {
        super.setId(va);
        for (int i = 0; i < this.parts.length; i++)
            this.parts[i].setId(va + i + 1);
    }
    @Override
    public boolean isMultipartEntity() {
        return true;
    }
    public IkMatriarchCoolingTendrils[] getCoolingTendril(){
        return coolingTendrils;
    }

    @Override
    public net.minecraftforge.entity.PartEntity<?>[] getParts() {
        return this.parts;
    }

    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        if (true) return;
        MatriarchMultipart[] calamityMultiparts = this.parts;

        for(int i = 0; i < calamityMultiparts.length; ++i) {
            calamityMultiparts[i].setId(i + packet.getId());
        }
    }
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ROTATION, 0f);
        this.entityData.define(LOOK_LOCATION, BlockPos.ZERO);
    }
    public void setRotation(float val){
        entityData.set(ROTATION,val);
    }
    public float getRotation(){
        return entityData.get(ROTATION);
    }
    public void setLookLocation(BlockPos pos){
        entityData.set(LOOK_LOCATION,pos);
    }
    public BlockPos getLookLocation(){
        return entityData.get(LOOK_LOCATION);
    }
    public IkMatriarchBody getMatriarchBody() {
        return matriarchBody;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }



    @Override
    protected void registerGoals() {
        addTargettingGoals();
    }


    @Override
    public boolean hurt(DamageSource source, float val) {
        return false;
    }

    public boolean hurt(MatriarchMultipart multipart,DamageSource source, float val) {
        return false;
    }

    @Override
    public boolean shouldRender(double p_20296_, double p_20297_, double p_20298_) {
        return true;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.gastgeber_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.gastgeber_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.gastgeber_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 256)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }

    @Override
    public boolean hasLineOfSight(Entity p_147185_) {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        matriarchBody.applyIK();
        for (IkMatriarchCoolingTendrils tendrils : coolingTendrils){
            tendrils.applyIK();
        }
        BlockPos pos = getLookLocation();
        if (pos != BlockPos.ZERO){
            handleSpin(pos);
        }
        LivingEntity entity = getTarget();
        if (tickCount % 20 == 0 && entity != null){
            setLookLocation(entity.getOnPos());
        }
        if (tickCount % 200 == 0 && entity == null){
            Vec3 vec3 = Utilities.generatePositionAway(this.position(),8);
            BlockPos pos1 = new BlockPos((int) vec3.x, (int) vec3.y, (int) vec3.z);
            setLookLocation(pos1);
        }
    }
    protected void handleSpin(BlockPos pos){
        double d1 = (pos.getX() + 0.5) - this.getX();
        double d2 = (pos.getZ() + 0.5) - this.getZ();
        float targetRotation = (float)Mth.atan2(-d1, -d2) * (180F / (float)Math.PI);
        float rotation = getRotation();
        if (rotation > targetRotation){
            rotation =rotation -0.5f;
        }else if (rotation < targetRotation){
            rotation =rotation+0.5f;
        }
        setRotation(rotation);
    }
}
