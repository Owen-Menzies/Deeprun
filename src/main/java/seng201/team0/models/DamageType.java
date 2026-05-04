package seng201.team0.models;

public enum DamageType {
    SINGLE(1), SPLASH_3(2),SPLASH_5(3),SPLASH_ALL(5);
    public final int targetArea;

    DamageType(int targetArea) {
        this.targetArea = targetArea;
    }
}
