package seng201.team0.models;

public enum DamageType {
    SINGLE(1), SPASH_3(2),SPLASH_5(3),SPLASH_ALL(5);
    public int targetArea;

    DamageType(int targetArea) {
        this.targetArea = targetArea;
    }
}
