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
    private static final net.minecraft.client.sounds.SoundManager SoundManager = Minecraft.getInstance().getSoundManager();
    public static SporeMusicInstance musicInstance = null;
    public static PHASE currentPhase = PHASE.INTRO;
    public static PHASE oldPhase = null;
    public static SoundEvent oldMusic = null;


    public static void tickMusic() {
        if (active > 0){
            active--;
        }else {
            currentPhase = null;
            oldPhase = null;
            oldMusic = null;

            stopMusic();
            return;
        }
        if (currentPhase == null) currentPhase = PHASE.INTRO;

        SoundEvent desired = getFinalMusic();
        if (desired == null) return;

        boolean playing = musicInstance != null &&
        SoundManager.isActive(musicInstance);

        if (!playing || !desired.equals(oldMusic)) {
            playMusic(desired);
        }

        oldPhase = currentPhase;
    }

    private static void playMusic(SoundEvent music) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof TitleScreen) return;
        if (music == null) return;

        if (musicInstance != null && SoundManager.isActive(musicInstance)) return;

        stopMusic();
        oldMusic = music;
        musicInstance = new SporeMusicInstance(music);
        musicInstance.fadeIn();
        SoundManager.play(musicInstance);
    }

    private static void stopMusic() {
        if (musicInstance != null) {
            musicInstance.fadeOut();
            musicInstance = null;
        }
    }

    private static SoundEvent getFinalMusic() {
        SoundEvent intro = getIntroPerPhase(currentPhase);

        if (oldPhase != null && oldPhase == currentPhase && oldMusic != null) {
            return switch (currentPhase) {
                case FAR -> Ssounds.TMR_PART_1_LOOP.get();
                case PHASE_1 -> Ssounds.EMINENCE_LOOP.get();
                case PHASE_2 -> Ssounds.TMR_PART_2_LOOP.get();
                case PHASE_3 -> Ssounds.TMR_PART_3_LOOP.get();
                case FINAL_STAND -> Ssounds.TMR_FINAL_STAND.get();
                case DEATH -> Ssounds.ONCE_HERE_REPRISED.get();
                default -> intro;
            };
        }
        return intro;
    }

    public static void handler(double health,boolean far, boolean death,int activeTicks) {
        double maxHp = MatriarchConfig.SERVER.matriarch_hp.get() * SConfig.SERVER.global_health.get();
        PHASE target;
        if (!far && oldPhase == PHASE.FAR){
            stopMusic();
            oldPhase = null;
            target = PHASE.INTRO;
        }else if (far){
            target = PHASE.FAR;
        }else if (death) {
            stopMusic();
            target = PHASE.DEATH;
        } else if (maxHp <= 0) {
            return;
        } else {
            double ratio = health / maxHp;
            if (ratio > 0.75)       target = PHASE.PHASE_1;
            else if (ratio > 0.50)  target = PHASE.PHASE_2;
            else if (ratio > 0.25)  target = PHASE.PHASE_3;
            else                    target = PHASE.FINAL_STAND;
        }
        currentPhase = target;
        active = activeTicks;
    }

    public static SoundEvent getIntroPerPhase(PHASE phase){
        return switch (phase){
            case FAR -> Ssounds.EMINENCE_INTRO.get();
            case PHASE_1 -> Ssounds.TMR_PHASE_1.get();
            case PHASE_2 -> Ssounds.TMR_PHASE_2.get();
            case PHASE_3 -> Ssounds.TMR_PHASE_3.get();
            case FINAL_STAND -> Ssounds.TMR_END_LEAD.get();
            case DEATH -> Ssounds.TMR_DEATH.get();
            default -> Ssounds.TMR_INTRO.get();
        };
    }



    public enum PHASE{
        FAR,
        INTRO,
        PHASE_1,
        PHASE_2,
        PHASE_3,
        FINAL_STAND,
        DEATH
    }
}
