package seng201.team0.services;

import seng201.team0.models.*;

import java.util.*;

/**
 * AdventureService Manages the Encounters that the player will view.
 * It holds the past, present and future encounters, picking one encounter for the player to do
 * when generateNextEncounter() is called.
 */
public class AdventureService {
    private final List<Encounter> encounters = new ArrayList<>();
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private final State state;
    private Random rand;
    private int points = 0;
    private final Biome biome;
    private int adventureDepth = 0;
    private EncounterGenerator encounterGenerator;

    /**
     * An AdventureService to store the current state of the encounters.
     * Creates a list of all possible encounters.
     * A new AdventureService should be made every time the
     * player goes on a new Adventure, so that each repeated encounter has
     * working, alive monsters.
     * @param state the current state of the game
     * @param biome the biome that the player picked for the next adventure
     */
    public AdventureService(State state, Biome biome) {
        this.state = state;
        this.rand = state.getRand();
        this.encounterGenerator =  new EncounterGenerator(this,state);
        this.biome = biome;
        createAllEncounters();

    }
    // regenerate every encounter

    /**
     * Creates a list of all the possible encounters using EncounterGenerator.
     * These encounters can be run for the main gameplay loop of the player.
     */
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
    /**
     * Selects the next Encounter from the encounters list.
     * Selects them based on the following criteria:
     * creates depth = adventureDepth + a random int from [-3,3] inclusive.
     * Then uses getEncounter to pick the encounter to be run,
     * and runs the encounter if the encounter is not null,
     * else ends the adventure.
     *
     */

    public void generateNextEncounter() {

        int depth = adventureDepth;
        depth += rand.nextInt(-3,4);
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

    /**
     * Find the encounter from the list closest to a specified depth,
     * with the conditions that the encounter has the same biome as the adventure,
     * and the encounter has not been done yet.
     * @param depth the depth to find the closest encounter
     * @return the encounter to be run. Can be null if no encounter satisfies the conditions
     */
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

    // start a fight

    /**
     * start a fight between the player and the monsters.
     * @param choiceFight the choiceFight with the fight information
     */
    public void startFight( ChoiceFight choiceFight){

        FightService fightService = new FightService(state,choiceFight);
        state.startFightScreen(fightService);
    }
    // return the total points multiplied by the difficulty multiplier

    /**
     * returns the points achieved by the run.
     * @return points accumulated by the adventure * (Difficulty multiplier + 2*(Difficulty multiplier -1))
     */
    public int getPoints() {
        return (int) (points * ((state.getDifficulty().multiplier-1)*2+state.getDifficulty().multiplier));
    }
    // add points to the current encounter's total
    public void addPoints(int points){
        this.points += points;
    }
    public void addAdventureDepth(int depth){
        adventureDepth += depth;
    }

}
