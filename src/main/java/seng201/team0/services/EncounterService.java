package seng201.team0.services;

import seng201.team0.models.*;

import java.util.*;

public class EncounterService {
    private final List<Encounter> encounters = new ArrayList<>();
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private final State state;
    private Random rand;
    private int points = 0;
    private final Biome biome;
    private int adventureDepth = 0;
    private EncounterGenerator encounterGenerator;
//    private AdventureService adventureService;

    public EncounterService(State state, Biome biome) {
        this.state = state;
        this.rand = state.getRand();
//        this.adventureService = state.getAdventureService();
        this.encounterGenerator =  new EncounterGenerator(this,state);
        this.biome = biome;
        createAllEncounters();

    }
    // regenerate every encounter
    public void createAllEncounters(){
        encounters.add(encounterGenerator.GoblinBridge()); // Forrest
        encounters.add(encounterGenerator.MerchantUnderAttack()); // City
        encounters.add(encounterGenerator.AbandonedTavern()); // City
        encounters.add(encounterGenerator.CollapsedBridge()); // Mountains
        encounters.add(encounterGenerator.GraveyardShift()); // City
        encounters.add(encounterGenerator.AbandonedMineEntrance()); // Mountains
        encounters.add(encounterGenerator.TheForger()); // City
        encounters.add(encounterGenerator.TheHermitsHut()); // Forrest
        encounters.add(encounterGenerator.TheWoundedHunter()); // Forrest
        encounters.add(encounterGenerator.SpiderSilkAndWarnings()); // Forrest
        encounters.add(encounterGenerator.TheThornwoodHeart()); // Forrest
        encounters.add(encounterGenerator.ArachnisTheBossEncounter()); // Forrest
        encounters.add(encounterGenerator.TwinMatriarchs()); // Forrest
        encounters.add(encounterGenerator.TheBurningLibrary()); // City
        encounters.add(encounterGenerator.TheCollectorsManor()); // City
        encounters.add(encounterGenerator.TheNorthernVault()); // City
        encounters.add(encounterGenerator.TheCarryingFamily()); // City
        encounters.add(encounterGenerator.MordecaiTheUnmaking()); // City
        encounters.add(encounterGenerator.TheFrozenPass()); // Mountains
        encounters.add(encounterGenerator.TheScorchedVillage()); // Mountains
        encounters.add(encounterGenerator.TheSummitCache()); // Mountains
        encounters.add(encounterGenerator.WhatMovesInTheDark()); // Mountains
        encounters.add(encounterGenerator.TheBreachingPoint()); // Mountains
        encounters.add(encounterGenerator.TheBoneColossus()); // Mountains
        encounters.add(encounterGenerator.VarathTheAncient()); // Mountains
        encounters.add(encounterGenerator.TheBoneColossus()); // Mountains
        encounters.add(encounterGenerator.TheTrollsBridge()); // Forrest
        encounters.add(encounterGenerator.TheWerewolfQuarter()); // City


    }
    // select the next encounter
    public void generateNextEncounter() {

        int depth = adventureDepth;
        depth += rand.nextInt(-4,3);
        Encounter currentClosest = getEncounter(depth);
        // end the adventure if all the encounters have been done
        if (currentClosest == null) {
            state.incrementExpeditionNumber();
            if (state.getExpeditionNumber() == state.getMaxExpeditions()) {
                state.startGameOverScreen(true, false);
            } else {
                state.onAdventureEnd();
            }
        } else{
            // run the encounter
            previousEncounters.add(currentClosest);
            Choice choice = currentClosest.choice();
            choice.runEvent();
        }


    }

    private Encounter getEncounter(int depth) {
        Encounter currentClosest = null;
        // loop through every possible encounter
        for (Encounter encounter : encounters){
            // check if the encounter is in the correct biome
            if (encounter.biome() == biome){
                // make sure the encounter has not been run this adventure
                // set the Closest to the current encounter if its more appropriate
                if (previousEncounters.contains(encounter)){
                } else if (currentClosest == null){
                    currentClosest = encounter;
                } else if (Math.abs(currentClosest.encounterDepth() - depth) > Math.abs(encounter.encounterDepth()- depth)) {
                    currentClosest = encounter;
                }
            }
        }
        return currentClosest;
    }

    public void startAdventure(){
        generateNextEncounter();
    }

    public void nextEncounter(){
        generateNextEncounter();
    }
    // start a fight
    public void startFight(List<Creature> monsters, ChoiceFight choiceFight){

        FightService fightService = new FightService(state, monsters,choiceFight);
        state.startFightScreen(fightService);
    }
    // return the total points multiplied by the difficulty multiplier
    public int getPoints() {
        return (int) (points * state.getDifficulty().multiplier);
    }
    // add points to the current encounter's total
    public void addPoints(int points){
        this.points += points;
    }
    public void addAdventureDepth(int depth){
        adventureDepth += depth;
    }

    public int getAdventureDepth() {
        return adventureDepth;
    }
}
