package seng201.team0.services;

import seng201.team0.models.*;

import java.util.Random;

public class AdventureService {
    private final Storable inventory;
    private int adventureDepth;
    private EncounterService encounterService;
    private int adventureScore;
    private final State state;
    private final Biome biome;

    public AdventureService(State state, Storable inventory, Biome biome){
        this.state = state;
        this.inventory = state.getInventory();
        this.biome = biome;
    }

    public Biome getBiome() {
        return biome;
    }

    public void nextEncounter(){
        encounterService.generateNextEncounter();
    }

    public void usePotion(int itemPosition,int adventurerPosition){
        Item potion = (Item) inventory.removeObject(itemPosition);
        Adventurer adventurer = (Adventurer) state.getParty().getObject(adventurerPosition);
        adventurer.usePotion(potion);
    }

    public void finishAdventure(){

    }
    public void startAdventure(){
        this.encounterService = new EncounterService(state);
        nextEncounter();
    }

    public void addItem(Item item){
        if (inventory.getSize() < inventory.getMaxSize()) {
            inventory.addObject(item);
        }

    }

    public void removeItem(int itemPosition) {
        inventory.removeObject(itemPosition);
    }

    public void swapItem(int itemPosition,Item item){
        removeItem(itemPosition);
        addItem(item);
    }

    public int getAdventureDepth() {
        return adventureDepth;
    }

    public EncounterService getEncounterService() {
        return encounterService;
    }
}
