package seng201.team0.services;

import seng201.team0.gui.FightScreenController;
import seng201.team0.models.*;

import java.lang.Object;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class FightService {
    private final List<Creature> turnOrder = new ArrayList<>();
    private final State state;

    private final List<Creature> monsters = new ArrayList<>();
    private final List<Adventurer> adventurers = new ArrayList<>();
    private int numMonsters;
    private int numAdventurers;
    private int turnOrderPosition = 0;
    private FightScreenController fightScreenController;
    private final Random rand;
    private final ChoiceFight choiceFight;

    public FightService(State state, List<Creature> monsters,ChoiceFight choiceFight) {
        this.state = state;
        this.rand = state.getRand();

        this.choiceFight = choiceFight;

        this.numAdventurers = state.getPartySize();
        this.numMonsters = monsters.size();
        // shuffle the order of monsters for more unique fights
        Collections.shuffle(monsters);
        int count = 0;
        // add all the monsters to the monster list, and make their names unique
        for (Creature creature : monsters){
            count += 1;
            creature.setName(creature.getName() + count);
            this.monsters.add(creature);
            creature.addPerception(choiceFight.getPerceptionMonsterBonus());
        }
        ArrayList<Creature> tempTurnOrder = new ArrayList<>(monsters);
        // cast List<Object> to List<Adventurer> add to positionsOfAdventurers and add to turn order for shuffling
        for (Object object : state.getParty().getAllObjects()) {
            adventurers.add((Adventurer) object);
            tempTurnOrder.add((Creature) adventurers.getLast());
        }
        int totalPerception = 0;
        for(Creature creature : tempTurnOrder){
            totalPerception += creature.getPerception();
        }

        // generate a random ordering of adventurers and monsters weighted by perception
        while (!tempTurnOrder.isEmpty()) {
            // select the next adventurer/monster
            int nextItemIndex = rand.nextInt(totalPerception) - tempTurnOrder.getFirst().getPerception();;
            int i = 0;
            while (nextItemIndex > 0) {
                i += 1;
                nextItemIndex -= tempTurnOrder.get(i).getPerception();
            }

            // add the adventurer/monster to the list and decrement the total perception
            totalPerception -= tempTurnOrder.get(i).getPerception();
            turnOrder.add(tempTurnOrder.get(i));
            tempTurnOrder.remove(i);

        }


    }
    // generate the monster's target, weighted by taunt
    private int weightedTarget(){
        List<Adventurer> tempAdventurers = new ArrayList<>();
        // ensure that only alive adventurer's taunt are added to the total
        int totalTaunt = 0;
        for (Adventurer adventurer : adventurers){
            if (adventurer.getCurrentHealth() > 0){
                totalTaunt += adventurer.getTaunt();
                tempAdventurers.add(adventurer);
            }
        }
        // select the next target
        int roll = rand.nextInt(totalTaunt+1);
        roll -= tempAdventurers.getFirst().getTaunt();
        int target = 0;
        while (roll > 0){
            target += 1;
            roll -= tempAdventurers.get(target).getTaunt();
        }
        return adventurers.indexOf(tempAdventurers.get(target));

    }
    // get the monster damage affected by the difficulty
    private int weightedMonsterAttackDamage(Creature creature){
        double maxRoll = (double) creature.getDamage() /3;
        maxRoll *= (int) state.getDifficulty().multiplier;
        return rand.nextInt((int) (maxRoll+1)) + creature.getDamage();
    }


    // the main fight loop,
    // checks if the fight is over,
    // runs the monster attack and recurses until it's the players turn,
    // then highlights the active Adventurer
    public void runFight() {
        if(numMonsters == 0){
            // remove the Adventurers that are dead from the party
            state.checkDeaths();
            choiceFight.runReward();

        } else if (numAdventurers == 0) {
            state.startGameOverScreen(false, false);
        }
        else {
        fightScreenController.setErrorLabel("");
        fightScreenController.generateTurnOrder(turnOrder);

        Creature creature = turnOrder.get(turnOrderPosition);
        // if the current creature is dead, skip it
        if (creature.getCurrentHealth() <= 0){
            turnOrderPosition = (turnOrderPosition + 1) % turnOrder.size();
            runFight();

        }
        // If it is the players turn, highlight the active adventurer
        else if (creature.getClass() ==  Adventurer.class){

            fightScreenController.styleCreature(turnOrderPosition,"-fx-background-color: #00fff0");

        }
        // if the creature is a monster
        else{
            // select a target
            int target = weightedTarget();
            List<Integer> targetList = getValidTargets(creature, target);
            // attack each target
            for(Integer i : targetList){
                int damage = weightedMonsterAttackDamage(creature);
//                System.out.println(creature.getName() + " attacked "+ adventurers.get(target).getName() + " with health of "+ adventurers.get(target).getCurrentHealth() +" for damage " +  damage);;
                // apply the damage and check if the target died
                boolean dead =  adventurers.get(i).takeDamage(damage);
                if(dead){
                    killCreature(turnOrder.indexOf(adventurers.get(i)));
                }
            }
            // increment the turn order and run the fight loop
            turnOrderPosition += 1;
            turnOrderPosition = turnOrderPosition % turnOrder.size();
            runFight();
            }
        }

    }

    // create the possible targets for different splash types
    private List<Integer> getValidTargets(Creature creature, int target) {
        List<Integer> tempTargetList = switch (creature.getDamageType()) {
            case SINGLE -> List.of(target);
            case SPLASH_3 -> switch (target) {
                case 0, 5 -> List.of(target, target + 1, target + 5, target - 5);
                case 4, 9 -> List.of(target, target - 1, target + 5, target - 5);
                default -> List.of(target, target + 1, target - 1, target + 5, target - 5);
            };
            case SPLASH_5 -> switch (target) {
                case 0, 5 -> List.of(target, target + 1, target + 2, target + 5, target - 5, target + 6, target - 4);
                case 4, 9 -> List.of(target, target - 1, target - 2, target + 5, target - 5, target - 6, target + 4);
                case 1, 6 ->
                        List.of(target, target + 1, target - 1, target + 2, target + 5, target - 5, target + 6, target - 4, target + 4, target - 6);
                case 3, 8 ->
                        List.of(target, target + 1, target - 1, target - 2, target + 5, target - 5, target + 6, target - 4, target + 4, target - 6);
                default ->
                        List.of(target, target + 1, target - 1, target + 2, target - 2, target + 5, target - 5,
                                target + 6, target - 4, target + 4, target - 6);
            };
            case SPLASH_ALL -> List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);
        };
        // validate the targets are within the alive, possible targets
        List<Integer> targetList = new ArrayList<>(tempTargetList);
        if (creature.getClass() == Adventurer.class){
            targetList.removeIf(t -> t < 0 || t >= this.monsters.size() || this.monsters.get(t).getCurrentHealth() <= 0);
        } else {
            targetList.removeIf(t -> t< 0 || t >= adventurers.size() || adventurers.get(t).getCurrentHealth() <= 0);
        }

        return targetList;
    }


    public void killCreature(int targetPos){
        // display the dealth
        fightScreenController.displayDeadCreature(targetPos);
        // decrement the adventurer count or monster count depending on who was killed
        if (turnOrder.get(targetPos).getClass() == Adventurer.class){
            numAdventurers -= 1;
        } else{
            numMonsters -= 1;
        }
    }
    // make the player attack a monster
    public void playerAttack(int target){
        Creature creature = turnOrder.get(turnOrderPosition);

        // ensure that it is the player's turn
        if (creature.getClass() == Adventurer.class){
            fightScreenController.setErrorLabel("");

            // get the damage and each target
            int damage = creature.getDamage();
            List<Integer> targetList = getValidTargets(creature, target);

            // apply the damage to each target
            for(Integer i : targetList){
                boolean dead = monsters.get(i).takeDamage(damage);
                if(dead){
                    i = turnOrder.indexOf(monsters.get(i));
                    killCreature(i);
                }
            }
        } else{
            fightScreenController.setErrorLabel("Please wait for your turn");
        }
        // unhighlight the active Adventurer and increment the turnOrderPosition, then run the fight loop
        fightScreenController.styleCreature(turnOrderPosition,"");
        turnOrderPosition += 1;
        turnOrderPosition = turnOrderPosition % turnOrder.size();
        runFight();

    }

    public List<Creature> getTurnOrder() { return turnOrder; }
    public List<Creature> getMonsters() { return monsters; }

    // set the fightScreenController. Has to be done like this as they both depend on each other.
    public void setFightScreenController(FightScreenController fightScreenController) {
        this.fightScreenController = fightScreenController;
    }

    public int getTurnOrderPosition() {
        return turnOrderPosition;
    }

    public void setTurnOrderPosition(int turnOrderPosition) {
        this.turnOrderPosition = turnOrderPosition;
    }

    public String getTitle(){
        return choiceFight.getTitle();
    }
}

