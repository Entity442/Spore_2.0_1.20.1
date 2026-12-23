package com.Harbinger.Spore.sEvents;

import com.Harbinger.Spore.Sentities.Calamities.Hohlfresser;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Utility.NukeEntity;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


import java.util.List;

@Mod.EventBusSubscriber(modid = Spore.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ForgeEvents {
    @SubscribeEvent
    public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player != null) {
            float maxShakeDistance = 25.0f; // Max distance for shake
            float maxShakeIntensity = 2.0f; // Max shake intensity
            List<Entity> entities = player.level().getEntities(player, player.getBoundingBox().inflate(maxShakeDistance), entity -> {return (entity instanceof NukeEntity || entity instanceof Hohlfresser || entity instanceof Matriarch);});
            for (Entity nuke : entities) {
                if (nuke instanceof NukeEntity nukeEntity){
                    double distance = player.distanceTo(nukeEntity);
                    shakeCamera(distance,maxShakeDistance,maxShakeIntensity,event);
                }
                if (nuke instanceof Hohlfresser worm && worm.isUnderground() && worm.isMoving() && worm.isInWall(worm)){
                    double distance = player.distanceTo(worm);
                    shakeCamera(distance,maxShakeDistance,4,event);
                }
                if (nuke instanceof Matriarch matriarch && (matriarch.getSpawnTick() > 0 || !matriarch.isAlive() || matriarch.isScreaming())){
                    double distance = player.distanceTo(matriarch);
                    int scream = matriarch.isScreaming() ? 1 : matriarch.isAlive() ? 8 : 2;
                    shakeCamera(distance,50,scream,event);
                }
            }
        }
    }
    private static void shakeCamera(double distance , float maxShakeDistance,float maxShakeIntensity,ViewportEvent.ComputeCameraAngles event){
        if (distance < maxShakeDistance) {
            RandomSource randomSource = RandomSource.create();
            float intensity = (1.0f - (float) (distance / maxShakeDistance)) * maxShakeIntensity;

            float shakeX = (randomSource.nextFloat() - 0.5f) * intensity;
            float shakeY = (randomSource.nextFloat() - 0.5f) * intensity;

            event.setYaw(event.getYaw() + shakeX);
            event.setPitch(event.getPitch() + shakeY);
        }
    }
}
