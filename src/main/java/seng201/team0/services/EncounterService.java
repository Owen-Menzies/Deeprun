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
        encounters.add(encounterGenerator.GoblinBridge());
        encounters.add(encounterGenerator.MerchantUnderAttack());
        encounters.add(encounterGenerator.AbandonedTavern());
        encounters.add(encounterGenerator.CollapsedBridge());
        encounters.add(encounterGenerator.GraveyardShift());
        encounters.add(encounterGenerator.AbandonedMineEntrance());
        encounters.add(encounterGenerator.TheForger());
        encounters.add(encounterGenerator.TheHermitsHut());
        encounters.add(encounterGenerator.TheWoundedHunter());
        encounters.add(encounterGenerator.SpiderSilkAndWarnings());
        encounters.add(encounterGenerator.TheThornwoodHeart());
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
