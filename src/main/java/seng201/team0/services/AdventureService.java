package seng201.team0.services;

import seng201.team0.models.*;

import java.util.Random;

public class AdventureService {

    private int adventureDepth;
    private EncounterService encounterService;

    private final State state;
    private final Biome biome;

    public AdventureService(State state, Biome biome){
        this.state = state;

        this.biome = biome;
    }

    public Biome getBiome() {
        return biome;
    }

    public void nextEncounter(){
        encounterService.generateNextEncounter();
    }

    public void startAdventure(){
        this.encounterService = new EncounterService(state);
        nextEncounter();
    }



    public int getAdventureDepth() {
        return adventureDepth;
    }

    public void addAdventureDepth(int depth){
        adventureDepth += depth;
    }

    public EncounterService getEncounterService() {
        return encounterService;
    }
}
