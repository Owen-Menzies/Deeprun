package seng201.team0.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Guild {
    static final int MAX_RESERVE_SIZE = 5;
    private State state;
    private ArrayList<Item> shopItems;
    private ArrayList<Item> storageItems =  new ArrayList<>();
    private ArrayList<Adventurer> availableAdventurers;
    private ArrayList<Adventurer> reserveAdventurers = new ArrayList<>();
    private Map<ItemRarity, Double> rarityChances = new HashMap<>();

    public Guild(State state) {
        rarityChances.put(ItemRarity.COMMON, 0.5);
        rarityChances.put(ItemRarity.UNCOMMON, 0.3);
        rarityChances.put(ItemRarity.RARE, 0.15);
        rarityChances.put(ItemRarity.LEGENDARY, 0.05);
        this.state = state;
    }

    public ArrayList<Item> getShopItems() {
        return shopItems;
    }

    public ArrayList<Item> getStorageItems() {
        return storageItems;
    }

    public int getStorageSize() { return storageItems.size(); }

    public Item getStorageItem(int index) { return storageItems.get(index); }

    public ArrayList<Adventurer> getAvailableAdventurers() {
        return availableAdventurers;
    }

    public Adventurer getAvailableAdventurer(int i) { return availableAdventurers.get(i); }

    public Item getShopItem(int i) { return shopItems.get(i); }

    public ArrayList<Adventurer> getReserveAdventurers() {
        return reserveAdventurers;
    }

    public Map<ItemRarity, Double> getRarityChances() {
        return rarityChances;
    }

    public int getReserveSize() {
        return reserveAdventurers.size();
    }

    public int getShopItemsSize() {
        return shopItems.size();
    }

    public int getAvailableAdventurersSize() {return availableAdventurers.size();}

    public void refreshItems() {
        shopItems = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            shopItems.add(state.generateItem());
        }
    }

    public void refreshAdventurers() {
        availableAdventurers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            availableAdventurers.add(new Adventurer(state.getRand()));
        }
    }

    public void initializeMarket() {
        refreshItems();
        refreshAdventurers();
    }

    public Adventurer getReserveAdventurer(int i) throws IndexOutOfBoundsException {
        try {
            return reserveAdventurers.get(i);
        }  catch (IndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    public Adventurer swapAdventurer(int i, Adventurer adventurer) {
        Adventurer temp = getReserveAdventurer(i);
        reserveAdventurers.set(i, adventurer);
        return temp;
    }

    public Item swapItem(int i, Item item) {
        Item temp = getStorageItem(i);
        storageItems.set(i, item);
        return temp;
    }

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

    public boolean addToReserves(Adventurer adventurer) {
        if (getReserveSize() < MAX_RESERVE_SIZE) {
            reserveAdventurers.add(adventurer);
            return true;
        } else {
            return false;
        }
    }

    public void addItemToStorage(Item item) {
        storageItems.add(item);
    }

    public void fireReserveAdventurer(int index) {
        reserveAdventurers.remove(index);
    }
}
