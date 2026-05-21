package seng201.team0.models;

import java.util.ArrayList;

/**
 * A model for handling all the information held inside the guild, like storage items, reserve adventurers, shop items,
 * and adventurers for hire.
 */
public class Guild {
    private static final int MAX_RESERVE_SIZE = 5;
    private final State state;
    private ArrayList<Item> shopItems;
    private final ArrayList<Item> storageItems =  new ArrayList<>();
    private ArrayList<Adventurer> availableAdventurers;
    private final ArrayList<Adventurer> reserveAdventurers = new ArrayList<>();

    /**
     * instantiates the guild
     * @param state the current state of the game.
     */
    public Guild(State state) {
        this.state = state;
    }

    public ArrayList<Item> getStorageItems() { return storageItems; }

    public int getStorageSize() { return storageItems.size(); }

    public Item getStorageItem(int index) { return storageItems.get(index); }

    public Adventurer getAvailableAdventurer(int i) { return availableAdventurers.get(i); }

    public Item getShopItem(int i) { return shopItems.get(i); }

    public ArrayList<Adventurer> getReserveAdventurers() { return reserveAdventurers; }

    public int getReserveSize() { return reserveAdventurers.size(); }

    public int getShopItemsSize() { return shopItems.size(); }

    public int getAvailableAdventurersSize() {return availableAdventurers.size();}

    /**
     * Randomly generates 5 items to be sold in the market.
     */
    public void refreshItems() {
        shopItems = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            shopItems.add(state.generateItem());
        }
    }

    /**
     * Randomly generates 5 adventurers to be hired in the market.
     */
    public void refreshAdventurers() {
        availableAdventurers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(new Adventurer(state.getRand()));
        }
    }

    /**
     * generates the items and adventurers in the shop.
     */
    public void initializeMarket() {
        refreshItems();
        refreshAdventurers();
    }

    /**
     * gets the adventurer at index in reserves.
     * @param index the index of the desired adventurer
     * @return the adventurer at index
     * @throws IndexOutOfBoundsException if index is larger than the size of reserves
     */
    public Adventurer getReserveAdventurer(int index) throws IndexOutOfBoundsException {
        try {
            return reserveAdventurers.get(index);
        }  catch (IndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    /**
     * replaces the adventurer in storage at index with the supplied adventurer.
     * @param index the index of the item that is being replaced
     * @param adventurer the adventurer that is replacing the adventurer in reserves
     * @return the adventurer that was replaced
     */
    public Adventurer swapAdventurer(int index, Adventurer adventurer) {
        Adventurer temp = getReserveAdventurer(index);
        reserveAdventurers.set(index, adventurer);
        return temp;
    }

    /**
     * replaces the item in storage at index with the supplied item.
     * @param index the index of the item that is being replaced
     * @param item the item that is replacing the item in storage
     * @return the item that was replaced
     */
    public Item swapItem(int index, Item item) {
        Item temp = getStorageItem(index);
        storageItems.set(index, item);
        return temp;
    }

    /**
     * Purchases the supplied adventurer.
     * @param adventurer the adventurer to be purchased
     * @return false if players gold is less than the price or the party and reserves are full, true otherwise
     */
    public boolean purchaseAdventurer(Adventurer adventurer) {
        int price = adventurer.getCost();
        if (state.getGold() < price) {
            return false;
        }
        if (!state.addAdventurerToParty(adventurer)) {
            if (!addToReserves(adventurer)) {
                return false;
            }
        }
        availableAdventurers.remove(adventurer);
        state.spendGold(price);
        return true;
    }

    /**
     * Purchases the supplied item.
     * @param item the item to be purchased
     * @return false if players gold is less than the price, true otherwise
     */
    public boolean purchaseItem(Item item) {
        int price = item.cost();
        if (state.spendGold(price)) {
            shopItems.remove(item);
            if (!state.addItemToInventory(item)) {
                storageItems.add(item);
            }
            return true;
        } else { return false; }
    }

    /**
     * Adds supplied adventurer to reserves if there is space.
     * @param adventurer the adventurer to be added
     * @return returns false if there is no space for the adventurer, true otherwise
     */
    public boolean addToReserves(Adventurer adventurer) {
        if (getReserveSize() < MAX_RESERVE_SIZE) {
            reserveAdventurers.add(adventurer);
            return true;
        } else {
            return false;
        }
    }

    /**
     * adds supplied item to storage.
     * @param item the item to be added to storage
     */
    public void addItemToStorage(Item item) {
        storageItems.add(item);
    }

    /**
     * removes the adventurer at index from reserve adventurer.
     * @param index the index of the adventurer to remove
     */
    public void fireReserveAdventurer(int index) {
        reserveAdventurers.remove(index);
    }

    public int getMinCostOfAdventurer() {
        int currentMin = 10000000;
        for (Adventurer adventurer : availableAdventurers){
            currentMin = Math.min(currentMin,adventurer.getCost());
        }
        return currentMin;

    }
}
