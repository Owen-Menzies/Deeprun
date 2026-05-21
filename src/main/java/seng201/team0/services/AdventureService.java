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
    private final Set<Encounter> previousEncounters = new HashSet<>();
    private final State state;
    private final Random rand;
    private int points = 0;
    private final Biome biome;
    private int adventureDepth = 0;
    private final EncounterGenerator encounterGenerator;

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
        this.encounterGenerator =  new EncounterGenerator(state);
        this.biome = biome;
        state.getGuild().initializeMarket();

        createAllEncounters();

    }
    // regenerate every encounter

    /**
     * Creates a list of all the possible encounters using EncounterGenerator.
     * These encounters can be run for the main gameplay loop of the player.
     */
    public void createAllEncounters(){
        encounters.add(encounterGenerator.goblinBridge()); // Forrest
        encounters.add(encounterGenerator.merchantUnderAttack()); // City
        encounters.add(encounterGenerator.abandonedTavern()); // City
        encounters.add(encounterGenerator.collapsedBridge()); // Mountains
        encounters.add(encounterGenerator.graveyardShift()); // City
        encounters.add(encounterGenerator.abandonedMineEntrance()); // Mountains
        encounters.add(encounterGenerator.theForger()); // City
        encounters.add(encounterGenerator.theHermitsHut()); // Forrest
        encounters.add(encounterGenerator.theWoundedHunter()); // Forrest
        encounters.add(encounterGenerator.spiderSilkAndWarnings()); // Forrest
        encounters.add(encounterGenerator.theThornwoodHeart()); // Forrest
        encounters.add(encounterGenerator.arachnidsTheBossEncounter()); // Forrest
        encounters.add(encounterGenerator.twinMatriarchs()); // Forrest
        encounters.add(encounterGenerator.theBurningLibrary()); // City
        encounters.add(encounterGenerator.theCollectorsManor()); // City
        encounters.add(encounterGenerator.theNorthernVault()); // City
        encounters.add(encounterGenerator.theCarryingFamily()); // City
        encounters.add(encounterGenerator.mordecaiTheUnmaking()); // City
        encounters.add(encounterGenerator.theFrozenPass()); // Mountains
        encounters.add(encounterGenerator.theScorchedVillage()); // Mountains
        encounters.add(encounterGenerator.theSummitCache()); // Mountains
        encounters.add(encounterGenerator.whatMovesInTheDark()); // Mountains
        encounters.add(encounterGenerator.theBreachingPoint()); // Mountains
        encounters.add(encounterGenerator.theBoneColossus()); // Mountains
        encounters.add(encounterGenerator.varathTheAncient()); // Mountains
        encounters.add(encounterGenerator.theBoneColossus()); // Mountains
        encounters.add(encounterGenerator.theTrollsBridge()); // Forrest
        encounters.add(encounterGenerator.theWerewolfQuarter()); // City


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
    public Choice generateNextEncounter() {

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
            return currentClosest.choice();
        }
        // never reaches
        return null;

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
                if (!previousEncounters.contains(encounter)) {
                    if (currentClosest == null){
                        currentClosest = encounter;
                    } else if (Math.abs(currentClosest.encounterDepth() - depth) > Math.abs(encounter.encounterDepth()- depth)) {
                        currentClosest = encounter;
                    }
                }
            }
        }
        return currentClosest;
    }




    /**
     * returns the points achieved by the run.
     * @return points accumulated by the adventure * (Difficulty multiplier + 2*(Difficulty multiplier -1))
     */
    public int getPoints() {
        return (int) (points * ((state.getDifficulty().multiplier-1)*2+1));
    }
    // add points to the current encounter's total
    public void addPoints(int points){
        this.points += points;
    }

    public void addAdventureDepth(int depth){
        adventureDepth += depth;
    }

}
