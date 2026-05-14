package seng201.team0.services;

import seng201.team0.gui.FightScreenController;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Creature;
import seng201.team0.models.State;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class FightService {
    private List<Creature> turnOrder = new ArrayList<>();
    private final State state;
    private List<Creature> monsters;
    private List<Adventurer> adventurers = new ArrayList<>();
    private int numMonsters;
    private int numAdventurers;
    private int turnOrderPosition = 0;
    private FightScreenController fightScreenController;
    private final Random rand;

    public FightService(State state, List<Creature> monsters) {
        this.state = state;
        this.rand = state.getRand();
        this.numMonsters = monsters.size();
        // shuffle the order of monsters for more unique fights
        Collections.shuffle(monsters);
        this.monsters = monsters;
        ArrayList<Creature> tempTurnOrder = new ArrayList<>(monsters);
        // cast List<Object> to List<Adventurer> add to positionsOfAdventurers and add to turn order for shuffling
        for (Object object : state.getParty().getAllObjects()) {
            adventurers.add((Adventurer) object);
            tempTurnOrder.add((Creature) adventurers.getLast());
        }
        this.numAdventurers = state.getPartySize();
        int totalPerception = 0;
        for(Creature creature : tempTurnOrder){
            totalPerception += creature.getPerception();
//            System.out.println("creature = " + creature);
        }
//        System.out.println("totalPerception = " + totalPerception);

        // generate a random ordering of adventurers and monsters weighted by perception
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

    private int weightedTarget(){
        int totalTaunt = 0;
        for (Adventurer adventurer : adventurers){
            totalTaunt += adventurer.getTaunt();
        }
        int roll = rand.nextInt(totalTaunt);
        roll -= adventurers.getFirst().getTaunt();
        int target = 0;
        while (roll > 0){
            target += 1;
            roll -= adventurers.get(target).getTaunt();
        }
        return target;
    }
    private int weightedMonsterAttackDamage(Creature creature){
        int maxRoll = creature.getDamage()/3;
        maxRoll *= (int) state.getDifficulty().multiplier;

        int damage = rand.nextInt(maxRoll+1) + creature.getDamage();
        return damage;
    }


    // uses recursion to run the actual fight until someone wins
    public void runFight(){
        Creature creature = turnOrder.get(turnOrderPosition);

        if (creature.getClass() ==  Adventurer.class){

            fightScreenController.adventurerTurn(adventurers.indexOf(turnOrder.get(turnOrderPosition)));

        }
        // if the creature is a monster
        else{
            int target = weightedTarget();
            int damage = weightedMonsterAttackDamage(creature);
            adventurers.get(target).takeDamage(damage);
            String updatedHealth = adventurers.get(target).getName() + " " + adventurers.get(target).getCurrentHealth();
            fightScreenController.getAdventurerButtons().get(target).setText(updatedHealth);
            turnOrderPosition += 1;
            runFight();

        }





    }

    // for testing purposes
    public List<Creature> getTurnOrder() {
        return turnOrder;
    }

    public List<Creature> getPositionsOfMonsters() {
        return monsters;
    }

    public void attackMonster(int position){
        int damage = turnOrder.get(turnOrderPosition).getDamage();
        boolean dead = turnOrder.get(position).takeDamage(damage);
        if(dead){
            if (turnOrderPosition > position){
                turnOrderPosition -= 1;
            }
        }
        // fix later
    }


    public void setFightScreenController(FightScreenController fightScreenController) {
        this.fightScreenController = fightScreenController;
    }
}

