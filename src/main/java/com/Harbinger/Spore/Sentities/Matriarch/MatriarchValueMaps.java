package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Seffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatriarchValueMaps {
    public static final Map<String,Integer> ID_MAP = new HashMap<>(){{
        put("spore:inf_human|-1",0);
        put("spore:inf_husk|-1",1);
        put("spore:inf_player|-1",2);
        put("spore:inf_villager|-1",3);
        put("spore:inf_diseased_villager|-1",4);
        put("spore:inf_wanderer|-1",5);
        put("spore:inf_witch|-1",6);
        put("spore:inf_pillager|0",7);
        put("spore:inf_pillager|1",8);
        put("spore:inf_hazmat|0",9);
        put("spore:inf_hazmat|1",10);
        put("spore:inf_hazmat|2",11);
        put("spore:bairn|-1",12);
        put("spore:inf_drowned|-1",13);
    }};


    public static final Map<Integer,AbsorbedMobEffects> MOBS_MAP = new HashMap<>(){{
        put(0,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_human_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(1,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                if (victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_husk_damage.get() * SConfig.SERVER.global_damage.get() + amount))){
                    victim.addEffect(new MobEffectInstance(MobEffects.HUNGER,1200,0));
                }
            }
        });
        put(2,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.player_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(3,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_vil_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(4,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                if (victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_vin_damage.get() * SConfig.SERVER.global_damage.get() + amount))){
                    victim.addEffect(new MobEffectInstance(MobEffects.POISON,200,0));
                    victim.addEffect(new MobEffectInstance(MobEffects.CONFUSION,200,0));
                }
            }
        });
        put(5,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_van_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(6,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_witch_melee_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY()  - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                List<? extends String> ev = SConfig.SERVER.harming_potions.get();
                int randomIndex = Matriarch.getRandom().nextInt(ev.size());
                ResourceLocation randomElement1 = new ResourceLocation(ev.get(randomIndex));
                Potion potion =  ForgeRegistries.POTIONS.getValue(randomElement1);
                if (potion == null){
                    return;
                }
                ThrownPotion thrownpotion = new ThrownPotion(Matriarch.level(), Matriarch);
                thrownpotion.setItem(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), potion));
                thrownpotion.moveTo(vec3);
                thrownpotion.shoot(d0, d1 + d3 * 0.2D, d2, 0.75F, 8.0F);
                Matriarch.level().addFreshEntity(thrownpotion);
            }
        });
        put(7,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_pil_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY()  - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                ItemStack stack = new ItemStack(Items.ARROW);
                ArrowItem arrowitem = (ArrowItem)Items.ARROW;
                AbstractArrow abstractarrow = arrowitem.createArrow(Matriarch.level(),stack,Matriarch);
                if(abstractarrow instanceof Arrow arrow){
                    arrow.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(), 600));
                }
                abstractarrow.moveTo(vec3);
                abstractarrow.shoot(d0, d1 + d3 * 0.2D, d2, 0.75F, 8.0F);
                Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), SoundEvents.CROSSBOW_SHOOT, Matriarch.getSoundSource(), 1f, 1.0F / (Matriarch.getRandom().nextFloat() * 0.4F + 0.8F));
                Matriarch.level().addFreshEntity(abstractarrow);
            }
        });
        put(8,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_pil_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                ItemStack stack = new ItemStack(Items.ARROW);
                ArrowItem arrowitem = (ArrowItem)Items.ARROW;
                AbstractArrow abstractarrow = arrowitem.createArrow(Matriarch.level(),stack,Matriarch);
                if(abstractarrow instanceof Arrow arrow){
                    arrow.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(), 600,1));
                }
                abstractarrow.moveTo(vec3);
                abstractarrow.shoot(d0, d1 + d3 * 0.2D, d2, 0.75F, 8.0F);
                Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), SoundEvents.CROSSBOW_SHOOT, Matriarch.getSoundSource(), 1f, 1.0F / (Matriarch.getRandom().nextFloat() * 0.4F + 0.8F));
                Matriarch.level().addFreshEntity(abstractarrow);
            }
        });
        put(9,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_hazmat_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(10,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY(),victim.getZ(),SConfig.SERVER.gastank_explosion.get(), Level.ExplosionInteraction.NONE);
            }
        });
        put(11,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_hazmat_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(12,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.bairn_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(13,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inf_dr_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
    }};






    public static class AbsorbedMobEffects{
        public final boolean isRanged;
        public final boolean hasAOEEffects;
        public final int shoot;
        public final int castAOE;
        public int shootTick = 0;
        public int castTick = 0;

        public AbsorbedMobEffects(boolean isRanged, boolean hasAOEEffects, int shoot, int castAOE) {
            this.isRanged = isRanged;
            this.hasAOEEffects = hasAOEEffects;
            this.shoot = shoot;
            this.castAOE = castAOE;
        }
        public boolean hasTheCapacityForRangedAttacks(){
            return isRanged;
        }
        public boolean hasTheCapacityForAOEAttacks(){
            return hasAOEEffects;
        }
        public boolean canShoot(){
            if (!isRanged){
                return false;
            }
            if (shootTick >= shoot){
                shootTick = 0;
                return true;
            }else {
                shootTick++;
            }
            return false;
        }
        public boolean canCast(){
            if (!hasAOEEffects){
                return false;
            }
            if (castTick >= castAOE){
                castTick = 0;
                return true;
            }else {
                castTick++;
            }
            return false;
        }

        public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3){

        }
        public void castAttack(LivingEntity victim,LivingEntity Matriarch,Vec3 vec3){

        }

        public void doMeleeDamage(LivingEntity victim,LivingEntity Matriarch,float amount){

        }
    }
}
