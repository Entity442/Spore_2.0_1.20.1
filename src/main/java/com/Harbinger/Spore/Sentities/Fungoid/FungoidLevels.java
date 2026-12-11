package com.Harbinger.Spore.Sentities.Fungoid;

public enum FungoidLevels {
    SMALL(0),
    MEDIUM(1),
    LARGE(2);

    private final int level;
    FungoidLevels(int level) {
        this.level = level;
    }
    public int getLevel(){
        return level;
    }
}
