package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.Creature;
import seng201.team0.models.State;
import seng201.team0.models.Storable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class FightService {
    private List<Creature> turnOrder = new ArrayList<>();
    private final State state;
    private List<Creature> positionsOfMonsters;
    private List<Adventurer> positionsOfAdventurers = new ArrayList<>();
    private int numMonsters;
    private int numAdventurers;

    public FightService(State state, List<Creature> monsters) {
        this.state = state;
        this.numMonsters = monsters.size();

        // shuffle the order of monsters for more unique fights
        Collections.shuffle(monsters);
        this.positionsOfMonsters = monsters;
        ArrayList<Creature> tempTurnOrder = new ArrayList<>(monsters);
        // cast List<Object> to List<Adventurer> add to positionsOfAdventurers and add to turn order for shuffling
        for (Object object : state.getParty().getAllObjects()) {
            positionsOfAdventurers.add((Adventurer) object);
            tempTurnOrder.add((Creature) positionsOfAdventurers.getLast());
        }
        this.numAdventurers = state.getPartySize();
        int totalPerception = 0;
        for(Creature creature : tempTurnOrder){
            totalPerception += creature.getPerception();
//            System.out.println("creature = " + creature);
        }
//        System.out.println("totalPerception = " + totalPerception);

        // generate a random ordering of adventurers and monsters weighted by perception
        Random rand = new Random();
        while (!tempTurnOrder.isEmpty()) {
            int nextItemIndex = rand.nextInt(totalPerception) - tempTurnOrder.getFirst().getPerception();;
            int i = 0;
            while (nextItemIndex > 0) {
                i += 1;
                nextItemIndex -= tempTurnOrder.get(i).getPerception();
            }
            totalPerception -= tempTurnOrder.get(i).getPerception();

            turnOrder.add(tempTurnOrder.get(i));
            tempTurnOrder.remove(i);

        }


    }
    // for testing purposes
    public List<Creature> getTurnOrder() {
        return turnOrder;
    }

    public List<Creature> getPositionsOfMonsters() {
        return positionsOfMonsters;
    }


}

