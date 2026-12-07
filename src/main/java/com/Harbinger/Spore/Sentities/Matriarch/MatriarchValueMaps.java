package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Damage.SdamageTypes;
import com.Harbinger.Spore.ExtremelySusThings.Package.MatriarchElectricityPackage;
import com.Harbinger.Spore.ExtremelySusThings.SporePacketHandler;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Fluids.BileLiquid;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Projectile.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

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
        put("spore:knight|-1",14);
        put("spore:braiomil|-1",15);
        put("spore:griefer|0",16);
        put("spore:griefer|1",17);
        put("spore:griefer|2",18);
        put("spore:griefer|3",19);
        put("spore:griefer|4",20);
        put("spore:busser|0",21);
        put("spore:busser|1",22);
        put("spore:busser|2",23);
        put("spore:busser|3",24);
        put("spore:busser|4",25);
        put("spore:leaper|-1",26);
        put("spore:spitter|0",27);
        put("spore:spitter|1",28);
        put("spore:spitter|2",29);
        put("spore:spitter|3",30);
        put("spore:spitter|4",31);
        put("spore:slasher|0",32);
        put("spore:slasher|1",33);
        put("spore:slasher|2",34);
        put("spore:slasher|3",35);
        put("spore:slasher|4",36);
        put("spore:stalker|-1",37);
        put("spore:brute|-1",38);
        put("spore:howler|0",39);
        put("spore:howler|1",40);
        put("spore:howler|2",41);
        put("spore:howler|3",42);
        put("spore:howler|4",43);
        put("spore:volatile|-1",44);
        put("spore:gorgon|-1",45);
        put("spore:mephitic|-1",46);
        put("spore:scavenger|-1",47);
        put("spore:jagd|-1",48);
        put("spore:thorn|0",49);
        put("spore:thorn|1",50);
        put("spore:thorn|2",51);
        put("spore:thorn|3",52);
        put("spore:thorn|4",53);
        put("spore:bloater|-1",54);
        put("spore:naiad|0",55);
        put("spore:naiad|1",56);
        put("spore:naiad|2",57);
        put("spore:naiad|3",58);
        put("spore:naiad|4",59);
        put("spore:inf_evoker|-1",60);
        put("spore:inf_vindicator|-1",61);
        put("spore:inebriater|-1",62);
        put("spore:chemist|0",63);
        put("spore:chemist|1",64);
        put("spore:chemist|2",65);
        put("spore:chemist|3",66);
        put("spore:chemist|4",67);
        put("spore:conductor|0",68);
        put("spore:conductor|1",69);
        put("spore:conductor|2",70);
        put("spore:conductor|3",71);
        put("spore:conductor|4",72);
        put("spore:nuclea|-1",73);
        put("spore:protector|0",74);
        put("spore:protector|1",75);
        put("spore:protector|2",76);
        put("spore:protector|3",77);
        put("spore:protector|4",78);
        put("spore:gargoyle|0",79);
        put("spore:gargoyle|1",80);
        put("spore:gargoyle|2",81);
        put("spore:gargoyle|3",82);
        put("spore:gargoyle|4",83);
        put("spore:plagued|-1",84);
        put("spore:lacerator|-1",85);
        put("spore:biobloob|-1",86);
        put("spore:saugling|-1",87);
        put("spore:charger|-1",88);
        put("spore:inquisitor|-1",89);
        put("spore:brot|-1",90);
        put("spore:wendigo|-1",91);
        put("spore:grober|-1",92);
        put("spore:berserker|-1",93);
        put("spore:hevoker|-1",94);
        put("spore:hollen|-1",95);
        put("spore:hvindicator|-1",96);
        put("spore:ogre|-1",97);
        put("spore:specter|-1",98);
        put("spore:vanguard|-1",99);
        put("spore:reaper|-1",100);
        put("spore:scamper|-1",101);
        put("spore:gastgaber|-1",102);
        put("spore:uber|-1",103);
        put("spore:ptero|-1",104);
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
                thrownpotion.shoot(d0, d1 + d3 * 0.1D, d2, 1.5F, 8.0F);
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
                abstractarrow.shoot(d0, d1 + d3 * 0.1D, d2, 2, 8.0F);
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
                abstractarrow.shoot(d0, d1 + d3 * 0.1D, d2, 2F, 8.0F);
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
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.gastank_explosion.get(), Level.ExplosionInteraction.NONE);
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
        put(14,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.knight_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(15,new AbsorbedMobEffects(false,true,0,20){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.braio_melee_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public boolean canCast(Level level, Vec3 vec3) {
                if (level instanceof ServerLevel serverLevel){
                    for (int i = 0; i < 360; i++) {
                        if (i % 20 == 0) {
                            serverLevel.sendParticles(ParticleTypes.SMOKE,
                                    vec3.x , vec3.y, vec3.z
                                    ,1,1,Math.cos(i) * 0.15d, Math.sin(i) * Math.cos(i) * 0.15d, Math.sin(i) * 0.15d);
                        }
                    }
                }
                return super.canCast(level, vec3);
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                AABB aabb = new AABB(vec3.x-8,vec3.y-8,vec3.z-8,vec3.x+8,vec3.y+8,vec3.z+8);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    if (!Utilities.helmetList().contains(living.getItemBySlot(EquipmentSlot.HEAD).getItem())){
                        for (String str : SConfig.SERVER.braio_effects.get()){
                            String[] string = str.split("\\|" );
                            MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation(string[0]));
                            if (effect != null && !living.hasEffect(effect)){
                                int i = Integer.parseUnsignedInt(string[1]);
                                int e = Integer.parseUnsignedInt(string[2]);
                                living.addEffect(new MobEffectInstance(effect , i, e));
                            }
                        }
                    }
                }
            }
        });
        put(16,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.explosion.get(), Level.ExplosionInteraction.NONE);
            }
        });
        put(17,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.explosion.get(), Level.ExplosionInteraction.NONE);
                victim.addEffect( new MobEffectInstance(MobEffects.POISON ,  1200, 2));
                victim.addEffect( new MobEffectInstance(MobEffects.WEAKNESS ,  400, 0));
            }
        });
        put(18,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),2 * SConfig.SERVER.explosion.get(), Level.ExplosionInteraction.NONE);
            }
        });
        put(19,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.explosion.get(), Level.ExplosionInteraction.NONE);
                victim.addEffect(new MobEffectInstance(Seffects.BILED.get(),200,0));
            }
        });
        put(20,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.explosion.get(), Level.ExplosionInteraction.NONE);
                victim.setRemainingFireTicks(200);
            }
        });
        put(21,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.bus_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.hurtMarked = true;
                Vec3 vec3 = victim.getDeltaMovement();
                Vec3 vec31 = new Vec3(Matriarch.getX() - victim.getX(), Matriarch.getY() - victim.getY(),Matriarch.getZ() - victim.getZ() );
                if (vec31.lengthSqr() > 1.0E-7D) {
                    vec31 = vec31.normalize().scale(1.5D).add(vec3.scale(0.75D));
                }
                victim.setDeltaMovement(vec31.x, vec31.y, vec31.z);
            }
        });
        put(22,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.bus_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(23,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),SConfig.SERVER.kami_busser_explosion.get(), Level.ExplosionInteraction.NONE);
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(), 200, 2));
                victim.addEffect(new MobEffectInstance(Seffects.MARKER.get(), 600, 0));
            }
        });
        put(24,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.bus_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                StingerProjectile stinger = new StingerProjectile(Matriarch.level(), Matriarch, (float) (SConfig.SERVER.bus_damage.get() *1f));
                stinger.moveTo(vec3);
                double dx = victim.getX() - vec3.x;
                double dy = victim.getY() + vec3.y;
                double dz = victim.getZ() - vec3.z;
                stinger.shoot(dx, dy - stinger.getY() + Math.hypot(dx, dz) * 0.2F, dz, 2f, 12.0F);
                Matriarch.level().addFreshEntity(stinger);
            }
        });
        put(25,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.bus_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ThrownBlockProjectile thrownBlockProjectile = new ThrownBlockProjectile(Matriarch.level(),Matriarch,5f, Sblocks.BIOMASS_BLOCK.get().defaultBlockState(),Utilities.TARGET_SELECTOR_PREDICATE);
                thrownBlockProjectile.moveTo(vec3);
                double dx = victim.getX() - vec3.x;
                double dy = victim.getY() + vec3.y;
                double dz = victim.getZ() - vec3.z;
                thrownBlockProjectile.shoot(dx, dy - thrownBlockProjectile.getY() + Math.hypot(dx, dz) * 0.05F, dz, 2f, 12.0F);
                Matriarch.level().addFreshEntity(thrownBlockProjectile);
            }
        });
        put(26,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.leap_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(27,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                float dmg = (float) (SConfig.SERVER.spit_damage_l.get() * SConfig.SERVER.global_damage.get());
                AcidBall entityarrow = new AcidBall(Sentities.ACID_BALL.get(), Matriarch, Matriarch.level());
                double dx = victim.getX() - vec3.x();
                double dy = victim.getY() - vec3.y();
                double dz = victim.getZ() - vec3.z();
                entityarrow.shoot(dx, dy, dz, 1f * 2, 12.0F);
                entityarrow.setBaseDamage(dmg);
                entityarrow.setKnockback(1);
                entityarrow.moveTo(vec3);
                Matriarch.level().addFreshEntity(entityarrow);
                Matriarch.playSound(Ssounds.SPITTER_SPIT.get());
            }
        });
        put(28,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double dx = victim.getX() - vec3.x();
                double dy = victim.getY() - vec3.y();
                double dz = victim.getZ() - vec3.z();
                ThrownTumor tumor = new ThrownTumor(Matriarch.level(), Matriarch);
                tumor.setMobEffect(Seffects.CORROSION.get());
                tumor.setExplode(Level.ExplosionInteraction.NONE);
                tumor.moveTo(vec3);
                tumor.shoot(dx, dy, dz, 2f, 12.0F);
                Matriarch.level().addFreshEntity(tumor);
            }
        });
        put(29,new AbsorbedMobEffects(true,false,50,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double dx = victim.getX() - vec3.x();
                double dy = victim.getY() - vec3.y();
                double dz = victim.getZ() - vec3.z();
                BileProjectile bile = new BileProjectile(Matriarch.level(), Matriarch, Utilities.TARGET_SELECTOR_PREDICATE);
                bile.setDamage((float) (SConfig.SERVER.spit_damage_l.get() * SConfig.SERVER.global_damage.get()));
                bile.moveTo(vec3);
                bile.shoot(dx, dy, dz, 2f, 12.0F);
                Matriarch.level().addFreshEntity(bile);
            }
        });
        put(30,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                float dmg = (float) (SConfig.SERVER.spit_damage_l.get() * SConfig.SERVER.global_damage.get());
                for (int e = 0;e<2;e++){
                    AcidBall entityarrow = new AcidBall(Sentities.ACID_BALL.get(), Matriarch, Matriarch.level());
                    double dx = victim.getX() - vec3.x();
                    double dy = victim.getY() - vec3.y();
                    double dz = victim.getZ() - vec3.z();
                    entityarrow.shoot(dx, dy, dz, 1f * 2, 12.0F);
                    entityarrow.setBaseDamage(dmg);
                    entityarrow.setKnockback(1);
                    entityarrow.moveTo(vec3);
                    Matriarch.level().addFreshEntity(entityarrow);
                    Matriarch.playSound(Ssounds.SPITTER_SPIT.get());
                }
            }
        });
        put(31,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                float dmg = (float) (SConfig.SERVER.spit_damage_l.get() * SConfig.SERVER.global_damage.get()  * 1.5f);
                AcidBall entityarrow = new AcidBall(Sentities.ACID_BALL.get(), Matriarch, Matriarch.level());
                double dx = victim.getX() - vec3.x();
                double dy = victim.getY() - vec3.y();
                double dz = victim.getZ() - vec3.z();
                entityarrow.shoot(dx, dy , dz, 1f * 2, 12.0F);
                entityarrow.setBaseDamage(dmg);
                entityarrow.setKnockback(1);
                entityarrow.moveTo(vec3);
                Matriarch.level().addFreshEntity(entityarrow);
                Matriarch.playSound(Ssounds.SPITTER_SPIT.get());
            }
        });
        put(32,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.sla_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.knockback(2F, -Mth.sin(Matriarch.getYRot() * ((float) Math.PI / 180F)), Mth.cos(Matriarch.getYRot() * ((float) Math.PI / 180F)));
            }
        });
        put(33,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.sla_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                if (victim instanceof Player player){
                    player.getInventory().hurtArmor(SdamageTypes.slasher_piercing_damage(Matriarch),35.0f, Inventory.ALL_ARMOR_SLOTS);
                }
            }
        });
        put(34,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.sla_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.hurtMarked = true;
                victim.knockback((2f),  Mth.sin(Matriarch.getYRot() * ((float) Math.PI / 180F)), (double) (-Mth.cos(Matriarch.getYRot() * ((float) Math.PI / 180F))));

            }
        });
        put(35,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.sla_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                if (Math.random() <0.15){
                    dropItems(victim,Math.random() < 0.5f ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND,victim.getOnPos());
                }
            }
            private void dropItems(LivingEntity living, InteractionHand hand, BlockPos pos){
                ItemStack stack = living.getItemInHand(hand);
                if (stack == ItemStack.EMPTY){
                    return;
                }
                ItemEntity entity = new ItemEntity(living.level(),pos.getX(),pos.getY(),pos.getZ(),stack);
                living.level().addFreshEntity(entity);
                living.setItemInHand(hand,ItemStack.EMPTY);
            }
        });
        put(36,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.sla_damage.get() * SConfig.SERVER.global_damage.get() * 2) + amount));
            }
        });
        put(37,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.stalker_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(38,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.brute_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(39,new AbsorbedMobEffects(false,true,0,80){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.how_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                int val = 6;
                AABB aabb = new AABB(vec3.x-val,vec3.y-val,vec3.z-val,vec3.x+val,vec3.y+val,vec3.z+val);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0,false,false));
                    living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 0,false,false));
                }
            }
        });
        put(40,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.how_damage.get() * SConfig.SERVER.global_damage.get() * 1.5f) + amount));
            }
        });
        put(41,new AbsorbedMobEffects(true,false,80,0){

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                Matriarch.level().playSound(
                        null,
                        vec3.x(),vec3.y(),vec3.z(),
                        SoundEvents.WARDEN_SONIC_BOOM,
                        SoundSource.HOSTILE,
                        3.0F,
                        1.0F
                );
                if (Matriarch.level() instanceof ServerLevel serverLevel) {
                    Vec3 end = victim.position().add(0, victim.getEyeHeight() * 0.5, 0);
                    Vec3 direction = end.subtract(vec3);
                    for (int i = 0; i <= 10; i++) {
                        double progress = i / 10.0;
                        double px = vec3.x + direction.x * progress;
                        double py = vec3.y + direction.y * progress;
                        double pz = vec3.z + direction.z * progress;

                        serverLevel.sendParticles(
                                ParticleTypes.SONIC_BOOM,
                                px, py, pz,
                                1, 0, 0, 0, 0
                        );
                    }
                    victim.hurt(Matriarch.damageSources().sonicBoom(Matriarch), (float)(SConfig.SERVER.how_damage.get() * SConfig.SERVER.global_damage.get()));
                }
            }
        });
        put(42,new AbsorbedMobEffects(false,true,0,80){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.how_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                int val = 6;
                AABB aabb = new AABB(vec3.x-val,vec3.y-val,vec3.z-val,vec3.x+val,vec3.y+val,vec3.z+val);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    living.addEffect(new MobEffectInstance(Seffects.UNEASY.get(), 3600, 0,false,false));
                    living.addEffect(new MobEffectInstance(Seffects.MADNESS.get(), 3600, 1,false,false));
                }
            }
        });
        put(43,new AbsorbedMobEffects(false,true,0,80){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.how_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                int val = 6;
                AABB aabb = new AABB(vec3.x-val,vec3.y-val,vec3.z-val,vec3.x+val,vec3.y+val,vec3.z+val);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0,false,false));
                    living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 0,false,false));
                }
            }
        });
        put(44,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.vola_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                List<? extends String> ev = SConfig.SERVER.vola_debuffs.get();
                int randomIndex = Matriarch.getRandom().nextInt(ev.size());
                ResourceLocation randomElement1 = new ResourceLocation(ev.get(randomIndex));
                MobEffect randomElement = ForgeRegistries.MOB_EFFECTS.getValue(randomElement1);
                if (randomElement != null){
                    victim.addEffect(new MobEffectInstance(randomElement,600,0));
                }
            }
        });
        put(45,new AbsorbedMobEffects(true,false,5,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                if (Matriarch.level() instanceof ServerLevel serverLevel) {
                    Vec3 end = victim.position().add(0, victim.getEyeHeight() * 0.5, 0);
                    Vec3 direction = end.subtract(vec3);
                    for (int i = 0; i <= 10; i++) {
                        double progress = i / 10.0;
                        double px = vec3.x + direction.x * progress;
                        double py = vec3.y + direction.y * progress;
                        double pz = vec3.z + direction.z * progress;

                        serverLevel.sendParticles(
                                Sparticles.SPORE_PARTICLE.get(),
                                px, py, pz,
                                1, 0, 0, 0, 0
                        );
                    }
                    if (!victim.isBlocking() && victim.hurt(Matriarch.level().damageSources().mobAttack(Matriarch),
                            (float)(SConfig.SERVER.gorgon_ranged_damage.get() * 1f))) {
                        tryToApply(victim, MobEffects.MOVEMENT_SLOWDOWN, 400, 2);
                        tryToApply(victim, Seffects.MYCELIUM.get(), 400, 1);
                    }
                }
            }
            private void tryToApply(LivingEntity living, MobEffect effect, int duration, int amp) {
                if (!living.hasEffect(effect)) {
                    living.addEffect(new MobEffectInstance(effect, duration, amp));
                }
            }
        });
        put(46,new AbsorbedMobEffects(true,false,40,0){

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY()  - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                List<? extends String> ev = SConfig.SERVER.harming_potions.get();
                for (int i = 0;i<3;i++){
                    int randomIndex = Matriarch.getRandom().nextInt(ev.size());
                    ResourceLocation randomElement1 = new ResourceLocation(ev.get(randomIndex));
                    Potion potion =  ForgeRegistries.POTIONS.getValue(randomElement1);
                    if (potion == null){
                        return;
                    }
                    ThrownPotion thrownpotion = new ThrownPotion(Matriarch.level(), Matriarch);
                    thrownpotion.setItem(PotionUtils.setPotion(new ItemStack(Math.random() < 0.2 ? Items.LINGERING_POTION : Items.SPLASH_POTION), potion));
                    thrownpotion.moveTo(vec3);
                    thrownpotion.shoot(d0, d1 + d3 * 0.1D, d2, 1.5F, 8.0F);
                    Matriarch.level().addFreshEntity(thrownpotion);
                }
            }
        });
        put(47,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.scavenger_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(48,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.jagd_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(49,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().thorns(Matriarch), (float) ((SConfig.SERVER.thorn_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(50,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().thorns(Matriarch), (float) ((SConfig.SERVER.thorn_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
                victim.addEffect(new MobEffectInstance(MobEffects.POISON,200,0));
                victim.addEffect(new MobEffectInstance(Seffects.CORROSION.get(),200,0));
            }
        });
        put(51,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().thorns(Matriarch), (float) ((SConfig.SERVER.thorn_damage.get() * SConfig.SERVER.global_damage.get() * 1.4f) + amount));
            }
        });
        put(52,new AbsorbedMobEffects(true,false,20,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                StingerProjectile stinger = new StingerProjectile(Matriarch.level(), Matriarch, 5);
                stinger.moveTo(vec3);
                stinger.setPoison(false);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                stinger.shoot(d0, d1 + d3 * 0.1D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(stinger);
            }
        });
        put(53,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().thorns(Matriarch), (float) ((SConfig.SERVER.thorn_damage.get() * SConfig.SERVER.global_damage.get() * 1.4f) + amount));
            }
        });
        put(54,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getX(),victim.getY()+(victim.getBbHeight() * 0.5),victim.getZ(),2, Level.ExplosionInteraction.NONE);
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),200,2));
                victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS,200,0));
            }
        });
        put(55,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.naiad_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(56,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.naiad_damage.get() * SConfig.SERVER.global_damage.get() * 1.5f) + amount));
            }
        });
        put(57,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.naiad_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(58,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.naiad_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(59,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                if (!(Matriarch.level() instanceof ServerLevel serverLevel)){
                    return;
                }
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),100,1));
                Vec3 end = victim.position().add(0, victim.getEyeHeight() * 0.5, 0);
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
        });
        put(60,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.inf_evo_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(61,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.inf_vin_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(62,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.ineb_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
            }
        });
        put(63,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.chemist_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
                victim.setRemainingFireTicks(200);
            }
        });
        put(64,new AbsorbedMobEffects(true,false,20,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                TarBall projectile = new TarBall(Matriarch, Matriarch.level(), Utilities.TARGET_SELECTOR_PREDICATE,1f,1);
                projectile.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                projectile.shoot(d0, d1 + d3 * 0.1D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(projectile);
            }
        });
        put(65,new AbsorbedMobEffects(true,false,20,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                TarBall projectile = new TarBall(Matriarch, Matriarch.level(), Utilities.TARGET_SELECTOR_PREDICATE,1f,1);
                projectile.setIgnited(true);
                projectile.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                projectile.shoot(d0, d1 + d3 * 0.1D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(projectile);
            }
        });
        put(66,new AbsorbedMobEffects(false,true,0,20){

            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.chemist_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
                victim.setRemainingFireTicks(200);
            }
            @Override
            public boolean canCast(Level level, Vec3 vec3) {
                if (level instanceof ServerLevel serverLevel){
                    float randomX = (float) (vec3.x + (random.nextFloat() -random.nextFloat()) * 4);
                    float randomY = (float) (vec3.y  + (random.nextFloat() -random.nextFloat()) * 4);
                    float randomZ = (float) (vec3.z + (random.nextFloat() -random.nextFloat()) * 4);
                    serverLevel.sendParticles(ParticleTypes.SMALL_FLAME,
                            randomX, randomY, randomZ
                            ,1,1,0, 0, 0);

                }
                return super.canCast(level, vec3);
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                AABB aabb = new AABB(vec3.x-4,vec3.y-4,vec3.z-4,vec3.x+4,vec3.y+4,vec3.z+4);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    living.setRemainingFireTicks(40);
                }
            }
        });
        put(67,new AbsorbedMobEffects(false,true,0,40){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) ((SConfig.SERVER.chemist_damage.get() * SConfig.SERVER.global_damage.get()) + amount));
                victim.setRemainingFireTicks(200);
            }
            @Override
            public boolean canCast(Level level, Vec3 vec3) {
                if (level instanceof ServerLevel serverLevel){
                    float randomX = (float) (vec3.x + (random.nextFloat() -random.nextFloat()) * 4);
                    float randomY = (float) (vec3.y  + (random.nextFloat() -random.nextFloat()) * 4);
                    float randomZ = (float) (vec3.z + (random.nextFloat() -random.nextFloat()) * 4);
                    serverLevel.sendParticles(ParticleTypes.SOUL,
                            randomX, randomY, randomZ
                            ,1,1,0, 0, 0);

                }
                return super.canCast(level, vec3);
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                AABB aabb = new AABB(vec3.x-4,vec3.y-4,vec3.z-4,vec3.x+4,vec3.y+4,vec3.z+4);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb);
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    if ((living instanceof UtilityEntity || living instanceof Infected)){
                        living.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,600,0));
                    }else {
                        if (Utilities.TARGET_SELECTOR.Test(living) && !Utilities.helmetList().contains(living.getItemBySlot(EquipmentSlot.HEAD).getItem())){
                            living.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),400,1));
                            living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,600,0));
                        }
                    }
                }
            }
        });
        put(68,new AbsorbedMobEffects(true,false,30,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                int voltageModifier = victim instanceof IronGolem ? 3 : 1;
                float dmg = (float) (SConfig.SERVER.conductor_el_discharge_damage.get() * SConfig.SERVER.global_damage.get() * voltageModifier);
                sendSparkToClient(Matriarch,vec3,victim.position().add(0,victim.getBbHeight() * 0.5f,0));
                if (victim.hurt(Matriarch.damageSources().lightningBolt(), dmg)) {
                    victim.setRemainingFireTicks(100);
                    Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), Ssounds.ELECTRIC_DISCHARGE.get(), Matriarch.getSoundSource(), 1f, 1f);
                }
            }
        });
        put(69,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().lightningBolt(), (float) (SConfig.SERVER.conductor_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(70,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                int voltageModifier = victim instanceof IronGolem ? 3 : 1;
                float dmg = (float) (SConfig.SERVER.conductor_el_discharge_damage.get() * SConfig.SERVER.global_damage.get() * voltageModifier * 2);
                sendSparkToClient(Matriarch,vec3,victim.position().add(0,victim.getBbHeight() * 0.5f,0));
                if (victim.hurt(Matriarch.damageSources().lightningBolt(), dmg)) {
                    victim.setRemainingFireTicks(100);
                    Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), Ssounds.ELECTRIC_DISCHARGE.get(), Matriarch.getSoundSource(), 1f, 1f);
                }
            }
        });
        put(71,new AbsorbedMobEffects(true,false,30,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                List<LivingEntity> victims = victim.level().getEntitiesOfClass(
                        LivingEntity.class, victim.getBoundingBox().inflate(6, 1, 6),
                        entity -> entity != victim && Utilities.TARGET_SELECTOR.Test(entity));
                victims.sort(Comparator.comparingDouble(victim::distanceToSqr));
                float voltageModifier = victim instanceof IronGolem ? 1.5f : 0.5f;
                float dmg = (float) (SConfig.SERVER.conductor_el_discharge_damage.get() * SConfig.SERVER.global_damage.get() * voltageModifier);
                int chains = Math.min(victims.size(), 3);
                Vec3 vec4 = vec3;
                for (int i = 0; i < chains; i++) {
                    LivingEntity living = victims.get(i);
                    Vec3 vec5 = living.position().add(0,living.getBbHeight() * 0.5f,0);
                    sendSparkToClient(Matriarch,vec4,vec5);
                    vec4 = vec5;
                    if (living.hurt(Matriarch.damageSources().lightningBolt(), dmg)) {
                        living.setRemainingFireTicks(40);
                        Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), Ssounds.ELECTRIC_DISCHARGE.get(), Matriarch.getSoundSource(), 1f, 1f);
                    }
                }
            }
        });
        put(72,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                Item item = Math.random() < 0.5f ? Items.IRON_AXE : Math.random() < 0.5f ? Items.IRON_SWORD : Items.IRON_PICKAXE;
                ThrownItemProjectile thrownItemProjectile = new ThrownItemProjectile(Matriarch.level(),Matriarch, 5f,new ItemStack(item));
                thrownItemProjectile.setLivingEntityPredicate(Utilities.TARGET_SELECTOR_PREDICATE);
                thrownItemProjectile.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                thrownItemProjectile.shoot(d0, d1 + d3 * 0.1D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(thrownItemProjectile);
            }
        });
        put(73,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.nuckelave_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(74,new AbsorbedMobEffects(true,false,60,0){

            @Override
            public boolean protectorRound() {
                return true;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ProtectorEnderPearl enderPearl = new ProtectorEnderPearl(0,Matriarch.level());
                enderPearl.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                enderPearl.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(enderPearl);
            }
        });
        put(75,new AbsorbedMobEffects(true,false,60,0){

            @Override
            public boolean protectorRound() {
                return true;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ProtectorEnderPearl enderPearl = new ProtectorEnderPearl(1,Matriarch.level());
                enderPearl.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                enderPearl.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(enderPearl);
            }
        });
        put(76,new AbsorbedMobEffects(true,false,60,0){

            @Override
            public boolean protectorRound() {
                return true;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ProtectorEnderPearl enderPearl = new ProtectorEnderPearl(2,Matriarch.level());
                enderPearl.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                enderPearl.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(enderPearl);
            }
        });
        put(77,new AbsorbedMobEffects(true,false,60,0){

            @Override
            public boolean protectorRound() {
                return true;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ProtectorEnderPearl enderPearl = new ProtectorEnderPearl(3,Matriarch.level());
                enderPearl.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                enderPearl.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(enderPearl);
            }
        });
        put(78,new AbsorbedMobEffects(true,false,60,0){

            @Override
            public boolean protectorRound() {
                return true;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                ProtectorEnderPearl enderPearl = new ProtectorEnderPearl(4,Matriarch.level());
                enderPearl.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                enderPearl.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(enderPearl);
            }
        });
        put(79,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().fall(), (float) (SConfig.SERVER.gargoyle_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addDeltaMovement(new Vec3(0,-1,0));
            }
        });
        put(80,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().fall(), (float) (SConfig.SERVER.gargoyle_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addDeltaMovement(new Vec3(0,-1,0));
                victim.addEffect(new MobEffectInstance(MobEffects.POISON,400,1));
            }
        });
        put(81,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().fall(), (float) ((SConfig.SERVER.gargoyle_damage.get() * SConfig.SERVER.global_damage.get() * 1.5f) + amount));
                victim.addDeltaMovement(new Vec3(0,-1,0));
            }
        });
        put(82,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                Matriarch.level().explode(Matriarch,victim.getBlockX(),victim.getBlockY(),victim.getBlockZ(),2, Level.ExplosionInteraction.NONE);
                victim.addDeltaMovement(new Vec3(0,-1,0));
            }
        });
        put(83,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().fall(), (float) (SConfig.SERVER.gargoyle_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addDeltaMovement(new Vec3(0,-1,0));
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),400,1),Matriarch);
                for (MobEffectInstance instance : BileLiquid.bileEffects()){
                    victim.addEffect(instance);
                }
            }
        });
        put(84,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.plagued_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,200,1));
                victim.addEffect(new MobEffectInstance(MobEffects.WITHER,200,1));
                victim.addEffect(new MobEffectInstance(MobEffects.POISON,200,1));
            }
        });
        put(85,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.lacerator_damage.get() * SConfig.SERVER.global_damage.get()  + amount));
                victim.hurtTime = 5;
                victim.invulnerableTime = 5;
                if (Math.random() < 0.1f){victim.addEffect(new MobEffectInstance(MobEffects.WITHER,200,0));}
            }
        });
        put(86,new AbsorbedMobEffects(true,false,60,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                float dmg = (float) (SConfig.SERVER.biobloob__ranged_damage.get() * SConfig.SERVER.global_damage.get());
                double dx = victim.getX() - vec3.x();
                double dy = victim.getY() - vec3.y();
                double dz = victim.getZ() - vec3.z();
                if (Math.random() <= 0.5){
                    BileProjectile bileProjectile = new BileProjectile(Matriarch.level(),Matriarch,Utilities.TARGET_SELECTOR_PREDICATE);
                    bileProjectile.setDamage(dmg);
                    bileProjectile.moveTo(vec3);
                    bileProjectile.shoot(dx, dy, dz, 2f, 12.0F);
                    Matriarch.level().addFreshEntity(bileProjectile);

                }else {
                    AcidBall entityarrow = new AcidBall(Sentities.ACID_BALL.get(), Matriarch, Matriarch.level());
                    entityarrow.shoot(dx, dy , dz, 2f, 12.0F);
                    entityarrow.setBaseDamage(dmg);
                    entityarrow.setKnockback(1);
                    Matriarch.level().addFreshEntity(entityarrow);
                    Matriarch.playSound(Ssounds.SPITTER_SPIT.get());
                }
            }
        });
        put(87,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.sau_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(88,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.charger_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(89,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.inquisitor_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(90,new AbsorbedMobEffects(false,true,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.brot_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
            @Override
            public boolean canCast(Level level, Vec3 vec3) {
                if (level instanceof ServerLevel serverLevel){
                    for (int i = 0; i < 360; i++) {
                        if (i % 20 == 0) {
                            serverLevel.sendParticles(ParticleTypes.SMOKE,
                                    vec3.x , vec3.y, vec3.z
                                    ,1,1,Math.cos(i) * 0.15d, Math.sin(i) * Math.cos(i) * 0.15d, Math.sin(i) * 0.15d);
                        }
                    }
                }
                return super.canCast(level, vec3);
            }

            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                AABB aabb = new AABB(vec3.x-8,vec3.y-8,vec3.z-8,vec3.x+8,vec3.y+8,vec3.z+8);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                for (LivingEntity living : entities){
                    if (!Utilities.helmetList().contains(living.getItemBySlot(EquipmentSlot.HEAD).getItem())){
                        for (String str : SConfig.SERVER.brot_effects.get()){
                            String[] string = str.split("\\|" );
                            MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation(string[0]));
                            if (effect != null && !living.hasEffect(effect)){
                                int i = Integer.parseUnsignedInt(string[1]);
                                int e = Integer.parseUnsignedInt(string[2]);
                                living.addEffect(new MobEffectInstance(effect , i, e));
                            }
                        }
                    }
                }
            }
        });
        put(91,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.wendigo_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                undressTarget(victim);
            }
            private void undressTarget(LivingEntity livingEntity){
                dropItem(livingEntity,livingEntity.getItemBySlot(EquipmentSlot.HEAD),EquipmentSlot.HEAD);
                dropItem(livingEntity,livingEntity.getItemBySlot(EquipmentSlot.CHEST),EquipmentSlot.CHEST);
                dropItem(livingEntity,livingEntity.getItemBySlot(EquipmentSlot.LEGS),EquipmentSlot.LEGS);
                dropItem(livingEntity,livingEntity.getItemBySlot(EquipmentSlot.FEET),EquipmentSlot.FEET);
            }
            private void dropItem(LivingEntity livingEntity,ItemStack stack,EquipmentSlot slot){
                if (Math.random() < 0.02f && SConfig.SERVER.wendigo_disarmor.get()){
                    if (livingEntity instanceof Player player){
                        player.addItem(stack);
                    }else {
                        ItemEntity entity = new ItemEntity(livingEntity.level(),livingEntity.getX(),livingEntity.getY(),livingEntity.getZ(),stack);
                        livingEntity.level().addFreshEntity(entity);
                        livingEntity.setItemSlot(slot,ItemStack.EMPTY);
                    }
                }
            }
        });
        put(92,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.grober_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(93,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.berserker_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(94,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.hevoker_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(95,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.hollen_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addEffect(new MobEffectInstance(MobEffects.HUNGER, 1200, 0));
                if (Math.random() < 0.25) {
                    victim.teleportTo(
                            victim.getX(),
                            victim.getY() - victim.getBbHeight() * 1.25,
                            victim.getZ()
                    );
                }
            }
        });
        put(96,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.hindicator_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(97,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.ogre_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(98,new AbsorbedMobEffects(false,true,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.specter_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
            @Override
            public void castAttack(LivingEntity Matriarch, Vec3 vec3) {
                AABB aabb = new AABB(vec3.x-8,vec3.y-8,vec3.z-8,vec3.x+8,vec3.y+8,vec3.z+8);
                List<LivingEntity> entities = Matriarch.level().getEntitiesOfClass(LivingEntity.class, aabb,entity -> {return Utilities.TARGET_SELECTOR.Test(entity);
                });
                if (entities.isEmpty()){
                    return;
                }
                LivingEntity entity = entities.get(Matriarch.getRandom().nextInt(entities.size()));
                entity.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY,200,0,false,false));
                Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), Ssounds.SPECTER_CLOAK.get(), Matriarch.getSoundSource(), 1f, 1.0F / (Matriarch.getRandom().nextFloat() * 0.4F + 0.8F));

            }
        });
        put(99,new AbsorbedMobEffects(true,false,20,0){
            private ItemStack createExplosiveRocket() {
                ItemStack rocket = new ItemStack(Items.FIREWORK_ROCKET);
                CompoundTag fw = rocket.getOrCreateTagElement("Fireworks");
                fw.putByte("Flight", (byte) 1);

                ListTag list = new ListTag();
                list.add(makeExplosionNBT(0, new int[]{3887386}, new int[]{4312372}));
                list.add(makeExplosionNBT(1, new int[]{15435844}, new int[]{14602026}));
                list.add(makeExplosionNBT(4, new int[]{2437522}, new int[]{2651799}));
                fw.put("Explosions", list);

                return rocket;
            }

            private CompoundTag makeExplosionNBT(int shape, int[] colors, int[] fades) {
                CompoundTag n = new CompoundTag();
                n.putByte("Type", (byte) shape);
                n.putIntArray("Colors", colors);
                n.putIntArray("FadeColors", fades);
                n.putBoolean("Trail", true);
                n.putBoolean("Flicker", true);
                return n;
            }

            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY()  - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                ItemStack stack = createExplosiveRocket();
                FireworkRocketEntity fireworkRocket = new FireworkRocketEntity(Matriarch.level(), stack, vec3.x, vec3.y, vec3.z, false);
                fireworkRocket.moveTo(vec3);
                fireworkRocket.shoot(d0, d1 + d3 * 0.1D, d2, 2, 8.0F);
                Matriarch.level().playSound((Player)null, vec3.x(), vec3.y(), vec3.z(), Ssounds.VANGUARD_FIREWORKS.get(), Matriarch.getSoundSource(), 1f, 1.0F / (Matriarch.getRandom().nextFloat() * 0.4F + 0.8F));
                Matriarch.level().addFreshEntity(fireworkRocket);
            }
        });
        put(100,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.reaper_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addEffect(new MobEffectInstance(MobEffects.POISON,200,0));
                victim.addEffect(new MobEffectInstance(MobEffects.CONFUSION,200,0));
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),200,1));
            }
        });
        put(101,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.scamper_damage.get() * SConfig.SERVER.global_damage.get() + amount));
            }
        });
        put(102,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.scamper_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                victim.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),120,2));
            }
        });
        put(103,new AbsorbedMobEffects(false,false,0,0){
            @Override
            public void doMeleeDamage(LivingEntity victim, LivingEntity Matriarch, float amount) {
                victim.hurt(Matriarch.damageSources().mobAttack(Matriarch), (float) (SConfig.SERVER.uber_damage.get() * SConfig.SERVER.global_damage.get() + amount));
                stealPositiveEffects(victim);
            }
            public void stealPositiveEffects(LivingEntity livingEntity){
                List<MobEffect> effects = new ArrayList<>();
                for (MobEffectInstance instance : livingEntity.getActiveEffects()){
                    MobEffect effect = instance.getEffect();
                    ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect);
                    if (effect.isBeneficial() && id != null && !SConfig.SERVER.uber_blacklist.get().contains(id.toString())){
                        effects.add(effect);
                    }
                }
                if (effects.isEmpty()){
                    return;
                }
                for (MobEffect effect : effects){
                    livingEntity.removeEffect(effect);
                }
            }
        });
        put(104,new AbsorbedMobEffects(true,false,40,0){
            @Override
            public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3) {
                VomitPteroBall pteroBall = new VomitPteroBall(Matriarch.level());
                pteroBall.setBaseDamage(SConfig.SERVER.ptero_damage.get() * SConfig.SERVER.global_damage.get());
                pteroBall.moveTo(vec3);
                double d0 = victim.getX() - vec3.x;
                double d1 = victim.getY() - vec3.y;
                double d2 = victim.getZ() - vec3.z;
                double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                pteroBall.shoot(d0, d1 + d3 * 0.2D, d2, 2F, 8.0F);
                Matriarch.level().addFreshEntity(pteroBall);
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
        public final RandomSource random = RandomSource.create();

        public AbsorbedMobEffects(boolean isRanged, boolean hasAOEEffects, int shoot, int castAOE) {
            this.isRanged = isRanged;
            this.hasAOEEffects = hasAOEEffects;
            this.shoot = shoot;
            this.castAOE = castAOE;
        }
        public boolean protectorRound(){
            return false;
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
        public boolean canCast(Level level,Vec3 vec3){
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
        public void sendSparkToClient(LivingEntity matriarch,Vec3 start,Vec3 end){
            Level level = matriarch.level();
            if (!(level instanceof ServerLevel serverLevel)) return;

            List<ServerPlayer> players = serverLevel.players();
            if (players.isEmpty()) return;
            for (ServerPlayer player : players) {
                if (player.position().distanceTo(matriarch.position()) < 128) {
                    SporePacketHandler.sendToClient(
                            new MatriarchElectricityPackage(matriarch.getId(),start,end), player);
                }
            }
        }

        public void rangeAttack(LivingEntity victim, LivingEntity Matriarch, Vec3 vec3){

        }
        public void castAttack(LivingEntity Matriarch,Vec3 vec3){

        }

        public void doMeleeDamage(LivingEntity victim,LivingEntity Matriarch,float amount){

        }
    }
}
