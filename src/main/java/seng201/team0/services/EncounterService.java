package seng201.team0.services;

import seng201.team0.models.*;

import java.util.*;

public class EncounterService {
    private final List<Encounter> encounters = new ArrayList<>();
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private Encounter currentEncounter;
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
//        generateNextEncounter();
        createAllEncounters();

    }
    public void createAllEncounters(){
        encounters.add(encounterGenerator.GoblinBridge());

    }

    public void generateNextEncounter() {

        int depth = adventureService.getAdventureDepth();
        depth += rand.nextInt(-10,11);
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
                state.startGameOverScreen(true);
            } else {
                state.onAdventureEnd();
            }
        } else{
            // run the encounter
            previousEncounters.add(currentClosest);
            Choice choice = currentClosest.getChoice();
            choice.runEvent();
        }
        // If every single encounter has been done before, then just do the closest one
        // Note this will mean that once the players done them all, they will keep repeating the encounter
        // with the highest depth

//        if (currentClosest == null){
//            for (Encounter encounter : encounters){
//                if (encounter.getBiome() == adventureService.getBiome()){
//                    if (currentClosest == null){
//                        currentClosest = encounter;
//                    } else if (Math.abs(currentClosest.getEncounterDepth() - depth ) > Math.abs(encounter.getEncounterDepth()-depth)) {
//                        currentClosest = encounter;
//                    }
//                }
//            }
//        }


    }

    public void runNextEncounter() {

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
