package com.Harbinger.Spore.Client.MusicManager;


import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static com.Harbinger.Spore.Core.Ssounds.*;

@OnlyIn(Dist.CLIENT)
public class SporeMusicPlayer {

    private static final SoundManager SoundManager = Minecraft.getInstance().getSoundManager();

    private static SporeMusicInstance currentMusic;
    private static SoundEvent oldMusic;

    // ===== MUSIC STATE =====
    private static SoundEvent battleMusic;
    private static int battleMusicTicks;
    private static int worldUpdateDelay;
    private static final RandomSource random = RandomSource.create();
    private static int timeOutTicks;


    public static void setTimeOutTicks(int e){
        timeOutTicks = e * 2;
    }
    // =========================================================
    // ===================== TICK LOOP ==========================
    // =========================================================

    public static void tickMusic() {
        if (timeOutTicks > 0){
            if (currentMusic != null){
                stopMusic();
            }
            timeOutTicks--;
            return;
        }

        // Tick currently playing music
        if (currentMusic != null) {
            currentMusic.tick();
        }

        if (worldUpdateDelay > 0) {
            if (worldUpdateDelay == 1){
                playMusic(MAKING_CLAIM.get());
            }
            worldUpdateDelay--;
            return;
        }
        if (battleMusicTicks > 0) {
            battleMusicTicks--;

            if (battleMusic != null && oldMusic != battleMusic) {
                playMusic(battleMusic);
            }
            if (battleMusicTicks == 60 && oldMusic == battleMusic) {
                stopMusic();
            }
        }
    }

    // =========================================================
    // ===================== PLAY HELPERS =======================
    // =========================================================

    private static void playRandomDefault() {
        List<SoundEvent> music = new java.util.ArrayList<>(getDefaultPlaylist());
        if (oldMusic != null){
            music.remove(oldMusic);
        }
        SoundEvent pick = music.get(random.nextInt(music.size()));
        playMusic(pick);
    }

    private static void playRandomPost() {
        List<SoundEvent> music = new java.util.ArrayList<>(getPostPlaylist());
        if (oldMusic != null){
            music.remove(oldMusic);
        }
        SoundEvent pick = music.get(random.nextInt(music.size()));
        playMusic(pick);
    }

    private static void playRandomPostMatriarch() {
        List<SoundEvent> music = new java.util.ArrayList<>(getMatriarchPostPlaylist());
        if (oldMusic != null){
            music.remove(oldMusic);
        }
        SoundEvent pick = music.get(random.nextInt(music.size()));
        playMusic(pick);
    }
    public static void setWorldUpdateDelay(int delay){
        worldUpdateDelay = delay;
    }

    private static void playMusic(SoundEvent music) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof TitleScreen) {
            return;
        }
        if (currentMusic != null && SoundManager.isActive(currentMusic) && music.equals(oldMusic))
            return;

        stopMusic();

        currentMusic = new SporeMusicInstance(music);
        currentMusic.fadeIn();

        SoundManager.play(currentMusic);
        oldMusic = music;
    }

    private static void stopMusic() {
        if (currentMusic != null && !currentMusic.isStopped()) {
            currentMusic.fadeOut();
        }
    }

    // =========================================================
    // ===================== NETWORK PACKET =====================
    // =========================================================

    public static void handlePacket(int pro, int id, boolean inCombat) {
        if (id == 10){
            setWorldUpdateDelay(1200);
        }
        if (pro == 1 && id == 3){
            stopMusic();
            playMusic(Ssounds.SOMETHING_ONCE_GREAT.get());
            return;
        }
        if (inCombat && id >= 0 && SConfig.SERVER.encounter_songs.get()) {
            SongVariantsPerEntity variants = SongVariantsPerEntity.getVariant(id);
            if (battleMusicTicks <= 0 || (currentMusic != null && currentMusic.getTickCount() >= (variants.getDuration()-10))){
                SoundEvent event = variants.getName();
                if (currentMusic != null){
                    currentMusic.fadeOut();
                }
                battleMusic = event;
                playMusic(event);
            }
            battleMusicTicks = 200;
            return;
        }
        battleMusicTicks = 0;
        battleMusic = null;
        if (currentMusic == null || !SoundManager.isActive(currentMusic)) {
            if (pro == 1) {
                playRandomPost();
            }else if(pro == 2){
                playRandomPostMatriarch();
            } else {
                playRandomDefault();
            }
        }
    }

    // =========================================================
    // ================= ENTITY COMBAT TRACKS ===================
    // =========================================================

    public enum SongVariantsPerEntity {
        CALAMITY(0, Ssounds.MYCOPHOBIA.get(),2720),
        VANGUARD(1, Ssounds.BANE_OF_SETTLEMENT.get(),1640),
        VIGIL(2, Ssounds.VIRULENT_VIGIL.get(),2880),
        PROTO(3, Ssounds.SOMETHING_ONCE_GREAT.get(),6000);

        private static final SongVariantsPerEntity[] BY_ID =
                Arrays.stream(values())
                        .sorted(Comparator.comparingInt(SongVariantsPerEntity::getId))
                        .toArray(SongVariantsPerEntity[]::new);

        private final int id;
        private final SoundEvent name;
        private final int duration;

        SongVariantsPerEntity(int id, SoundEvent name, int duration) {
            this.id = id;
            this.name = name;
            this.duration = duration;
        }


        public SoundEvent getName() {
            return name;
        }

        public int getId() {
            return id;
        }
        public int getDuration() {
            return duration;
        }

        public static SongVariantsPerEntity byId(int id) {
            return BY_ID[id % BY_ID.length];
        }

        public static SongVariantsPerEntity getVariant(int var) {
            return byId(var & 255);
        }
    }
}