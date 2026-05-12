package seng201.team0.models;

public enum Difficulty {
    EASY(1,200), NORMAL(1.25,10), HARD(1.5,5);
    public final double multiplier;
    public final int startingGold;

    Difficulty(double multiplier, int startingGold) {
        this.multiplier = multiplier;
        this.startingGold = startingGold;
    }
}
