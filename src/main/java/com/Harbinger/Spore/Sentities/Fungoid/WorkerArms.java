package com.Harbinger.Spore.Sentities.Fungoid;

public enum WorkerArms {
    NORMAL(0),
    ATTACK(1);

    private final int level;
    WorkerArms(int level) {
        this.level = level;
    }
    public int getLevel(){
        return level;
    }
}
