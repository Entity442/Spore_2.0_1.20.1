package com.Harbinger.Spore.Sentities.Fungoid;

public enum WorkerLegs {
    NORMAL(0),
    WATER(1),
    ROUGH(2);

    private final int level;
    WorkerLegs(int level) {
        this.level = level;
    }
    public int getLevel(){
        return level;
    }
}
