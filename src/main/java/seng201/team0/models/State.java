package seng201.team0.models;

import seng201.team0.gui.ScreenNavigator;
//import seng201.team0.services.AdventureService;
import seng201.team0.services.EncounterService;
import seng201.team0.services.FightService;

import java.util.List;
import java.util.Random;

public class State {
    private int gold;
    private String guildName;
    private int expeditionNumber;
    private int maxExpeditions;
    private int points;
    private Random rand = new Random(1);
    private Storable party;
    private Guild guild;
    private Difficulty difficulty;
    private ScreenNavigator navigator;
    private Storable inventory;
    private EncounterService encounterService;
    private final int MAX_PARTY_SIZE = 5;
    private final int MAX_INVENTORY_SIZE = 5;

    // Instantiating state in the game
    public State(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
        party = new Storable(MAX_PARTY_SIZE);
        guild = new Guild(this);
        inventory = new Storable(MAX_INVENTORY_SIZE);
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));
    }

    // for testing so that you can create a State and thus a party without launching the screen
    public State(Storable party){
        this.party = party;
    }
    public State() {
        party = new Storable(MAX_PARTY_SIZE);
        guild = new Guild(this);
        inventory = new Storable(MAX_INVENTORY_SIZE);
    }
    public State(boolean a ) {
        this.rand = new Random();
    }

    public void onSetupComplete(String name, int numExpeditions) {
        setGuildName(name);
        setMaxExpeditions(numExpeditions);
        navigator.launchSetupContinuedScreen(this);
    }

    public void onSetupContinuedComplete() {
        setGold(difficulty.startingGold);
        startGuildScreen();
    }

    public void startGuildScreen() {
        navigator.launchGuildScreen(this);
    }

    public void onAdventureBegin() {
        navigator.launchStartAdventure(this);
        healEntirePartyFull();
    }

    public void onAdventureEnd() {
        navigator.launchEndAdventure(this);
    }

    public void startGameOverScreen(boolean win, boolean cannotAffordExpedition) {
        navigator.launchEndGame(this, win, cannotAffordExpedition);
    }

    public void startFightScreen(FightService fightService){
        navigator.launchFightScreen(this,fightService);
    }
    public void startTextEncounter(Choice choice ){
        navigator.launchTextEncounterScreen(this,choice);
    }
    public void startRewardScreen(int rewardGold, List<Item> rewardItems, String description) {navigator.launchRewardScreen(this, rewardGold, rewardItems, description);}

    public void onStartAdventureCompete(Biome biome) {
        encounterService = new EncounterService(this,biome);
        encounterService.startAdventure();
    }

    private void adventureService() {
    }

    public EncounterService getEncounterService() { return encounterService;}
    public Random getRand() { return rand; }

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

    public void incrementExpeditionNumber() {setExpeditionNumber(getExpeditionNumber()+1);}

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

    public void checkDeaths(){
        int count = 0;
        int totalPartySize = getPartySize();
        for (int i = 0; i < totalPartySize; i++) {
            Adventurer adventurer = (Adventurer) party.getObject(count);
            if ( adventurer.getCurrentHealth() <= 0){
                party.removeObject(count);
                count -= 1;
            }
            count += 1;


        }
    }

    public void healEntirePartyFull(){
        for (Object adventurer : party.getAllObjects()){
            Adventurer tempAdventurer = (Adventurer) adventurer;
            tempAdventurer.healToFull();
        }
    }

    //Returns true and adds adventurer to party if size of party is not at capacity, false otherwise.
    public boolean addAdventurerToParty(Adventurer adventurer) {
        try {
            getParty().addObject(adventurer);
            return true;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }

    //Returns true and removes adventurer from party if there is one at the index, false otherwise
    public boolean removeAdventurerFromParty(int index) {
        if (getPartySize() != 1) {
            getParty().removeObject(index);
            return true;
        } else {
            return false;
        }
    }

    //Returns true and swaps adventurers if valid index, returns false otherwise
    public boolean swapAdventurers(int index, Adventurer adventurer) {
        try {
            getParty().swapObject(index, adventurer);
            return true;
        } catch  (IndexOutOfBoundsException e) {
            return false;
        }
    }

    public Adventurer getAdventurer(int index) {
        return (Adventurer) party.getObject(index);
    }

    public boolean spendGold(int price) {
        if (gold >= price) {
            gold -= price;
            return true;
        }
        return false;
    }

    public void gainGold(int gold) {
        this.gold += gold;
    }

    public Item generateItem() {
        ItemGenerator generator = new ItemGenerator(rand);
        return generator.generateItem();
    }

    public int getPartySize() {
        return party.getSize();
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

    public Storable getInventory() {
        return inventory;
    }

    public Item getInventoryItem(int index) {return (Item) inventory.getObject(index);}

    public int getInventorySize() {return inventory.getSize();}

    public boolean addItemToInventory(Item item) {
        try  {
            getInventory().addObject(item);
            return true;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }

}
