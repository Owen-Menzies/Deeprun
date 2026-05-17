package seng201.team0.services;

import seng201.team0.models.*;

import java.util.*;

public class EncounterService {
    private List<Encounter> encounters;
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private Encounter currentEncounter;
    private final State state;
    private Random rand;
    private int score = 0;
    private EncounterGenerator encounterGenerator;
    public EncounterService(State state, Random rand) {
        this.state = state;
        this.encounterGenerator =  new EncounterGenerator(this,state);

//        generateNextEncounter();

    }

    public void generateNextEncounter() {
        Encounter encounter = encounterGenerator.GoblinBridge();
        Choice choice = encounter.getChoice();
        choice.runEvent();
        previousEncounters.add(encounter);

    }

    public void runNextEncounter() {

    }

    public void startFight(List<Creature> monsters, ChoiceFight choiceFight){

        FightService fightService = new FightService(state, monsters,choiceFight);
        state.startFightScreen(fightService);
    }

    public int getScore() {
        return (int) (score * state.getDifficulty().multiplier);
    }

    public void addScore(int score){
        this.score += score;
    }
}
