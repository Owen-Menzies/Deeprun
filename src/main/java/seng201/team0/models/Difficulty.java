package seng201.team0.models;

/**
 * Holds possible difficulties and how much harder they are.
 */
public enum Difficulty {
    EASY(1,200), NORMAL(1.25,150), HARD(1.5,100);
    public final double multiplier;
    public final int startingGold;

    Difficulty(double multiplier, int startingGold) {
        this.multiplier = multiplier;
        this.startingGold = startingGold;
    }
}
