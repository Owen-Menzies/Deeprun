package seng201.team0.services;

import seng201.team0.gui.FightScreenController;
import seng201.team0.models.Adventurer;
import seng201.team0.models.ChoiceFight;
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
    private List<Integer> adventurerPositons = List.of(-1,-1,-1,-1,-1);
    private List<Integer> monsterPositons = List.of(-1,-1,-1,-1,-1,-1,-1,-1,-1,-1);
    private ChoiceFight choiceFight;

    public FightService(State state, List<Creature> monsters,ChoiceFight choiceFight) {
        this.state = state;
        this.rand = state.getRand();
        this.choiceFight = choiceFight;
        this.numMonsters = monsters.size();
        // shuffle the order of monsters for more unique fights
//        Collections.shuffle(monsters);
        int count = 0;
        for (Creature creature : monsters){
            count += 1;
            creature.setName(creature.getName() + count);
        }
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
            if (turnOrder.getLast().getClass() == Adventurer.class){

            } else{
//


            }
            tempTurnOrder.remove(i);

        }


    }

    private int weightedTarget(){
        List<Adventurer> tempAdventurers = new ArrayList<>();

        int totalTaunt = 0;
        for (Adventurer adventurer : adventurers){
            if (adventurer.getCurrentHealth() > 0){
                totalTaunt += adventurer.getTaunt();
                tempAdventurers.add(adventurer);
            }
        }
        int roll = rand.nextInt(totalTaunt+1);
        roll -= tempAdventurers.getFirst().getTaunt();
        int target = 0;
        while (roll > 0){
            target += 1;
            roll -= tempAdventurers.get(target).getTaunt();
        }
        return adventurers.indexOf(tempAdventurers.get(target));

    }

    private int weightedMonsterAttackDamage(Creature creature){
        int maxRoll = creature.getDamage()/3;
        maxRoll *= (int) state.getDifficulty().multiplier;

        int damage = rand.nextInt(maxRoll+1) + creature.getDamage();
        return damage;
    }


    // uses recursion to run the actual fight until someone wins
    public void runFight() {
        if(numMonsters == 0){
//            fightScreenController.setTitle("You Win!");
            state.checkDeaths();
            choiceFight.runReward();

        } else if (numAdventurers == 0) {
            fightScreenController.setTitle("You Lose!");
            state.startGameOverScreen(false);
        }
        else {
        fightScreenController.setErrorLabel("");
        fightScreenController.generateTurnOrder(turnOrder);

        Creature creature = turnOrder.get(turnOrderPosition);
        if (creature.getCurrentHealth() <= 0){
            turnOrderPosition = (turnOrderPosition + 1) % turnOrder.size();
            runFight();

        }
        else if (creature.getClass() ==  Adventurer.class){

            fightScreenController.styleCreature(turnOrderPosition,"-fx-background-color: #00fff0");

        }
        // if the creature is a monster
        else{
//            fightScreenController.styleCreature(turnOrderPosition,"-fx-background-color: #880000");
//            wait(1000);
//            fightScreenController.styleCreature(turnOrderPosition,"");

            int target = weightedTarget();
            int damage = weightedMonsterAttackDamage(creature);
            System.out.println(creature.getName() + " attacked "+ adventurers.get(target).getName() + " with health of "+ adventurers.get(target).getCurrentHealth() +" for damage " +  damage);;
            boolean dead =  adventurers.get(target).takeDamage(damage);
            if(dead){
                killCreature(turnOrder.indexOf(adventurers.get(target)));
            }
//            System.out.println("dead = " + dead);
//            String updatedHealth = adventurers.get(target).getName() + " " + adventurers.get(target).getCurrentHealth();
//            fightScreenController.getAdventurerButtons().get(target).setText(updatedHealth);
            turnOrderPosition += 1;
            turnOrderPosition = turnOrderPosition % turnOrder.size();
            runFight();

        }
        }

    }
    // for testing purposes
    public List<Creature> getTurnOrder() {
        return turnOrder;
    }

    public List<Creature> getPositionsOfMonsters() {
        return monsters;
    }

    public void killCreature(int targetPos){
        fightScreenController.displayDeadCreature(targetPos);
        if (turnOrder.get(targetPos).getClass() == Adventurer.class){
            numAdventurers -= 1;
        } else{
            numMonsters -= 1;
        }
    }

    public void playerAttack(int position){
        Creature creature = turnOrder.get(turnOrderPosition);
        if (creature.getClass() == Adventurer.class){
            fightScreenController.setErrorLabel("");
            int damage = creature.getDamage();
            boolean dead = monsters.get(position).takeDamage(damage);
            if(dead){
                position = turnOrder.indexOf(monsters.get(position));
                killCreature(position);
            }
        } else{
            fightScreenController.setErrorLabel("Please wait for your turn");
        }

        fightScreenController.styleCreature(turnOrderPosition,"");
        turnOrderPosition += 1;
        turnOrderPosition = turnOrderPosition % turnOrder.size();
        runFight();

        // fix later
    }


    public void setFightScreenController(FightScreenController fightScreenController) {
        this.fightScreenController = fightScreenController;
    }
}

