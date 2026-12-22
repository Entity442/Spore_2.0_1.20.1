package com.Harbinger.Spore.Client.MusicManager;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class MatriarchMusicHandler {

    public static int active = 0;
    public static SporeMusicInstance musicInstance = null;
    public static PHASE currentPhase = PHASE.INTRO;
    private static PHASE introPlayedForPhase = null;
    public static SoundEvent oldMusic = null;


    private static boolean playTmrIntroNext = false;

    public static void tickMusic() {
        if (active > 0) {
            active--;
        }
        if (active <= 0) {
            stopAll();
            return;
        }

        if (currentPhase == null) currentPhase = PHASE.INTRO;

        Minecraft mc = Minecraft.getInstance();
        mc.getSoundManager();

        boolean playing = musicInstance != null && mc.getSoundManager().isActive(musicInstance);
        if (playing) return;


        if (playTmrIntroNext) {
            playTmrIntroNext = false;
            playMusic(Ssounds.TMR_INTRO.get());
            return;
        }


        SoundEvent next;
        if (introPlayedForPhase != currentPhase) {
            next = getIntroPerPhase(currentPhase);
            introPlayedForPhase = currentPhase;
        } else {
            next = getLoopForPhase(currentPhase);
            if (next == null) next = getIntroPerPhase(currentPhase);
        }

        if (!next.equals(oldMusic)) {
            playMusic(next);
        }
    }

    public static void handler(double health, boolean far, boolean death, int activeTicks) {
        double maxHp = MatriarchConfig.SERVER.matriarch_hp.get() * SConfig.SERVER.global_health.get();
        SporeMusicPlayer.setTimeOutTicks(activeTicks);
        PHASE target;
        if (far) {
            target = PHASE.FAR;
        } else if (death) {
            target = PHASE.DEATH;
        } else if (maxHp <= 0) {
            return;
        } else {
            double ratio = health / maxHp;
            if (ratio > 0.75)       target = PHASE.PHASE_1;
            else if (ratio > 0.50)  target = PHASE.PHASE_2;
            else if (ratio > 0.35)  target = PHASE.PHASE_3;
            else                    target = PHASE.FINAL_STAND;
        }

        if (currentPhase == PHASE.FAR && target != PHASE.FAR) {
            playTmrIntroNext = true;
            introPlayedForPhase = null;
        } else if (currentPhase != target) {
            introPlayedForPhase = null;
        }

        currentPhase = target;
        active = activeTicks;
    }

    private static void playMusic(SoundEvent music) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof TitleScreen) return;
        mc.getSoundManager();
        if (music == null) return;
        if (musicInstance != null && mc.getSoundManager().isActive(musicInstance)) return;

        stopMusic();
        oldMusic = music;
        musicInstance = new SporeMusicInstance(music);
        musicInstance.fadeIn();
        mc.getSoundManager().play(musicInstance);
    }

    private static void stopMusic() {
        if (musicInstance != null) {
            musicInstance.fadeOut();
            musicInstance = null;
        }
    }

    public static void stopAll() {
        stopMusic();
        oldMusic = null;
        currentPhase = PHASE.INTRO;
        introPlayedForPhase = null;
        playTmrIntroNext = false;
        active = 0;
    }

    public static SoundEvent getIntroPerPhase(PHASE phase) {
        if (phase == null) return Ssounds.TMR_INTRO.get();
        return switch (phase) {
            case FAR -> Ssounds.EMINENCE_INTRO.get();
            case PHASE_1 -> Ssounds.TMR_PHASE_1.get();
            case PHASE_2 -> Ssounds.TMR_PHASE_2.get();
            case PHASE_3 -> Ssounds.TMR_PHASE_3.get();
            case FINAL_STAND -> Ssounds.TMR_END_LEAD.get();
            case DEATH -> Ssounds.TMR_DEATH.get();
            default -> Ssounds.TMR_INTRO.get();
        };
    }

    private static SoundEvent getLoopForPhase(PHASE phase) {
        if (phase == null) return null;
        return switch (phase) {
            case FAR -> Ssounds.EMINENCE_LOOP.get();
            case PHASE_1 -> Ssounds.TMR_PART_1_LOOP.get();
            case PHASE_2 -> Ssounds.TMR_PART_2_LOOP.get();
            case PHASE_3 -> Ssounds.TMR_PART_3_LOOP.get();
            case FINAL_STAND -> Ssounds.TMR_FINAL_STAND.get();
            case DEATH -> Ssounds.ONCE_HERE_REPRISED.get();
            default -> null;
        };
    }

    public enum PHASE {
        FAR,
        INTRO,
        PHASE_1,
        PHASE_2,
        PHASE_3,
        FINAL_STAND,
        DEATH
    }
}