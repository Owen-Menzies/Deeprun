package seng201.team0.services;

import seng201.team0.models.Biome;
import seng201.team0.models.Creature;
import seng201.team0.models.Encounter;
import seng201.team0.models.State;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EncounterService {
    private List<Encounter> encounters;
    private final Set<Encounter> previousEncounters = new HashSet<Encounter>();
    private Encounter currentEncounter;
    private final State state;

    public EncounterService(State state) {
        this.state = state;
        generateNextEncounter();
    }

    public void generateNextEncounter() {
        previousEncounters.add(currentEncounter);

    }

    public void runNextEncounter() {

    }

    public void startFight(List<Creature> monsters){
        FightService fightService = new FightService(state,monsters);
    }

}
