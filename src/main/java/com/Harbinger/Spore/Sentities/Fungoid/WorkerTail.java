package com.Harbinger.Spore.Sentities.Fungoid;

public enum WorkerTail {
    NORMAL(0),
    WATER(1),
    RANGED(2);

    private final int level;
    WorkerTail(int level) {
        this.level = level;
    }
    public int getLevel(){
        return level;
    }
}
