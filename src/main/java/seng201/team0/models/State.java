package seng201.team0.models;

import seng201.team0.gui.ScreenNavigator;

import java.util.List;

public class State {
    private int gold;
    private String guildName;
    private int expeditionNumber;
    private int maxExpeditions;
    private int points;
    private Storable party;
    private Guild guild;
    private Difficulty difficulty;
    private ScreenNavigator navigator;
    private List<Item> inventory;

    private final int MAX_PARTY_SIZE = 5;

    public State(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
        party = new Storable(MAX_PARTY_SIZE);
    }

    public State() {}

    public void onSetupComplete(String name, int numExpeditions) {
        setGuildName(name);
        setMaxExpeditions(numExpeditions);
        navigator.launchSetupContinuedScreen(this);
    }

    public void onSetupContinuedComplete() {
        navigator.launchGuildScreen(this);
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public String getGuildName() {
        return guildName;
    }

    public void setGuildName(String guildName) {
        this.guildName = guildName;
    }

    public int getExpeditionNumber() {
        return expeditionNumber;
    }

    public void setExpeditionNumber(int expeditionNumber) {
        this.expeditionNumber = expeditionNumber;
    }

    public int getMaxExpeditions() {
        return maxExpeditions;
    }

    public void setMaxExpeditions(int maxExpeditions) {
        this.maxExpeditions = maxExpeditions;
    }

    public int getPoints() {
        return points;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    public Storable getParty() {
        return party;
    }

    public Guild getGuild() {
        return guild;
    }

    public void setGuild(Guild guild) {
        this.guild = guild;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public ScreenNavigator getNavigator() {
        return navigator;
    }

    public void setNavigator(ScreenNavigator navigator) {
        this.navigator = navigator;
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public void setInventory(List<Item> inventory) {
        this.inventory = inventory;
    }
}
