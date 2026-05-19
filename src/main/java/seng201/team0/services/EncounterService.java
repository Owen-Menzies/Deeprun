package seng201.team0.services;

import seng201.team0.models.*;

import java.util.*;

public class EncounterService {
    private final List<Encounter> encounters = new ArrayList<>();
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private final State state;
    private Random rand;
    private int points = 0;
    private EncounterGenerator encounterGenerator;
    private AdventureService adventureService;

    public EncounterService(State state) {
        this.state = state;
        this.rand = state.getRand();
        this.adventureService = state.getAdventureService();
        this.encounterGenerator =  new EncounterGenerator(this,state);
        createAllEncounters();

    }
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

    }

    public void generateNextEncounter() {

        int depth = adventureService.getAdventureDepth();
        depth += rand.nextInt(-4,3);
        Encounter currentClosest = null;

        for (Encounter encounter : encounters){
            if (encounter.getBiome() == adventureService.getBiome()){
                if (previousEncounters.contains(encounter)){
                // make sure the encounter has not been run this adventure
                } else if (currentClosest == null){
                    currentClosest = encounter;
                } else if (Math.abs(currentClosest.getEncounterDepth() - depth ) > Math.abs(encounter.getEncounterDepth()-depth)) {
                    currentClosest = encounter;
                }
            }
        }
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
            Choice choice = currentClosest.getChoice();
            choice.runEvent();
        }


    }

    public void startFight(List<Creature> monsters, ChoiceFight choiceFight){

        FightService fightService = new FightService(state, monsters,choiceFight);
        state.startFightScreen(fightService);
    }

    public int getPoints() {
        return (int) (points * state.getDifficulty().multiplier);
    }

    public void addScore(int points){
        this.points += points;
    }
}
