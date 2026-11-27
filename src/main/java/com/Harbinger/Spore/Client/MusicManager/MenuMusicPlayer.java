package com.Harbinger.Spore.Client.MusicManager;

import com.Harbinger.Spore.Core.Ssounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;


@OnlyIn(Dist.CLIENT)
public class MenuMusicPlayer {

    private static SoundInstance currentMusic;


    public static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (currentMusic != null && mc.getSoundManager().isActive(currentMusic)) return;
        SoundEvent track = Ssounds.ONCE_HERE.get();

        currentMusic = SimpleSoundInstance.forMusic(track);
        mc.getSoundManager().play(currentMusic);
    }
}