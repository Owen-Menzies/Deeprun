package seng201.team0.models;

import seng201.team0.gui.ScreenNavigator;
//import seng201.team0.services.AdventureService;
import seng201.team0.services.AdventureService;
import seng201.team0.services.FightService;

import java.util.List;
import java.util.Random;

/**
 * A class for controlling and containing the game state.
 */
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
    private AdventureService adventureService;
    private final int MAX_PARTY_SIZE = 5;
    private final int MAX_INVENTORY_SIZE = 5;

    /**
     * Instantiates state, launches the setup screen, and creates party, inventory and guild.
     * @param navigator the navigator used to launch all the screens in the game
     */
    public State(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
        party = new Storable(MAX_PARTY_SIZE);
        guild = new Guild(this);
        inventory = new Storable(MAX_INVENTORY_SIZE);
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));
        inventory.addObject(new Item(10,10,0,100,1,1,ItemType.WEAPON,DamageType.SPLASH_5,ItemRarity.LEGENDARY,"Biggus Blaster"));

    }

    /**
     * Alternate ways of instantiating state for testing so that you can create a State without launching the screen.
     */
    public State(Storable party){
        this.party = party;
    }
    public State() {
        party = new Storable(MAX_PARTY_SIZE);
        guild = new Guild(this);
        inventory = new Storable(MAX_INVENTORY_SIZE);
    }
    public State(Random rand ) {
        this.rand = rand;
    }

    /**
     * Saves player input on first setup screen and launches the second.
     * @param name the name of the players guild
     * @param numExpeditions the amount of expeditions the player has chosen to play
     */
    public void onSetupComplete(String name, int numExpeditions) {
        setGuildName(name);
        setMaxExpeditions(numExpeditions);
        navigator.launchSetupContinuedScreen(this);
    }

    /**
     * Sets the players gold based on selected difficulty and launches the guild screen.
     */
    public void onSetupContinuedComplete() {
        setGold(difficulty.startingGold);
        startGuildScreen();
    }

    /**
     * Launches the guild screen.
     */
    public void startGuildScreen() {
        navigator.launchGuildScreen(this);
    }

    /**
     * Heals the entire party and launches the start adventure screen.
     */
    public void onAdventureBegin() {
        navigator.launchStartAdventure(this);
        healEntirePartyFull();
    }

    /**
     * Launches the end of adventure screen.
     */
    public void onAdventureEnd() {
        navigator.launchEndAdventure(this);
    }

    /**
     * Launches the game over screen with information about why the game is over.
     * @param win A boolean that is true if the player won the game and false if they lost
     * @param cannotAffordExpedition a boolean that is true if the game ended because the player could not afford to pay
     *                               any of their adventurers for the next expedition
     */
    public void startGameOverScreen(boolean win, boolean cannotAffordExpedition) {
        navigator.launchEndGame(this, win, cannotAffordExpedition);
    }

    /**
     * Launches the fight screen.
     * @param fightService the service class used for fight logic
     */
    public void startFightScreen(FightService fightService){
        navigator.launchFightScreen(this,fightService);
    }

    /**
     * start a fight between the player and the monsters.
     * @param choiceFight the choiceFight with the fight information
     */
    public void startFight(ChoiceFight choiceFight){
        FightService fightService = new FightService(this,choiceFight);
        startFightScreen(fightService);
    }
    /**
     * Launches the text encounter screen.
     * @param choice A Choice containing all the relevant information to run the text encounter
     */
    public void startTextEncounter(Choice choice ){
        navigator.launchTextEncounterScreen(this,choice);
    }

    /**
     * Launches the reward screen.
     * @param rewardGold the amount of gold gained in the event or fight
     * @param rewardItems the items gained in the event or fight
     * @param description the flavour text describing what happened after the event or fight
     */
    public void startRewardScreen(int rewardGold, List<Item> rewardItems, String description) {navigator.launchRewardScreen(this, rewardGold, rewardItems, description);}

    /**
     * Creates an adventure service based on biome and starts the adventure.
     * @param biome the players selected biome
     */
    public void onStartAdventureCompete(Biome biome) {
        adventureService = new AdventureService(this,biome);
        generateNextEncounter();
    }

    /**
     * Generates the next encounter in an adventure.
     */
    public void generateNextEncounter(){
        Choice choice = adventureService.generateNextEncounter();
        choice.runEvent();
    }

    public AdventureService getAdventureService() { return adventureService;}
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

    /**
     * Checks if any of the adventurers in party have 0 or less health, removes them from party if so.
     */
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

    /**
     * Sets entire party's current health to their max health.
     */
    public void healEntirePartyFull(){
        for (Object adventurer : party.getAllObjects()){
            Adventurer tempAdventurer = (Adventurer) adventurer;
            tempAdventurer.healToFull();
        }
    }

    /**
     * adds an adventurer to party if there is space.
     * @param adventurer the adventurer to be added
     * @return true if there is space for the adventurer, false otherwise
     */
    public boolean addAdventurerToParty(Adventurer adventurer) {
        try {
            getParty().addObject(adventurer);
            return true;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }

    /**
     * Removes the adventurer at index if there is more than 1 adventurer in party.
     * @param index the index of the adventurer to be removed
     * @return true if there is more than 1 adventurer in the party, false otherwise
     */
    public boolean removeAdventurerFromParty(int index) {
        if (getPartySize() != 1) {
            getParty().removeObject(index);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Swaps the adventurer at index with the supplied adventurer.
     * @param index the index of the adventurer to be swapped
     * @param adventurer the adventurer to replace the swapped adventurer
     * @return the adventurer at index
     */
    public boolean swapAdventurers(int index, Adventurer adventurer) {
        try {
            getParty().swapObject(index, adventurer);
            return true;
        } catch  (IndexOutOfBoundsException e) {
            return false;
        }
    }

    /**
     * Gets the adventurer at the supplied index.
     * @param index the index of the desired adventurer
     * @return the adventurer at index
     */
    public Adventurer getAdventurer(int index) {
        return (Adventurer) party.getObject(index);
    }

    /**
     * Removes gold if the player has more than or equal to the price.
     * @param price the price of the purchase
     * @return true if gold is greater or equal to the price, false otherwise
     */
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

    /**
     * Generates a random item.
     * @return a random item
     */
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


    public Storable getInventory() {
        return inventory;
    }

    public Item getInventoryItem(int index) {return (Item) inventory.getObject(index);}

    public int getInventorySize() {return inventory.getSize();}

    /**
     * Adds item to inventory if there is space.
     * @param item the item to be added
     * @return true if there is space, else otherwise
     */
    public boolean addItemToInventory(Item item) {
        try  {
            getInventory().addObject(item);
            return true;
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
    }

}
