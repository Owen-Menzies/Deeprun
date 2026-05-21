package seng201.team0.services;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import seng201.team0.gui.FightScreenController;
import seng201.team0.models.*;

import java.lang.Object;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * FightService contains all the logic needed for a fight, targeting, damaging, killing and storing both monsters
 * and adventurers. It does this by the runFight() which runs monster's turns and highlights the
 * active adventurer when it is the player's turn.
 */
public class FightService {
    private final List<Creature> turnOrder = new ArrayList<>();
    private final State state;

    private final List<Creature> monsters;
    private final List<Adventurer> adventurers = new ArrayList<>();
    private int numMonsters;
    private int numAdventurers;
    private int turnOrderPosition = 0;
    private FightScreenController fightScreenController;
    private final Random rand;
    private final ChoiceFight choiceFight;

    /**
     * Sets up the fight:
     * creates turn order, which is the order of which different Adventurers and Monsters will take turns in
     * creates adventurer and monster lists for easier targeting and damaging.
     * @param state the current state of the game
     * @param choiceFight the fight information to be processed into a fight
     */
    public FightService(State state, ChoiceFight choiceFight) {
        this.state = state;
        this.rand = state.getRand();

        this.choiceFight = choiceFight;

        this.numAdventurers = state.getPartySize();
        this.monsters = choiceFight.getMonsters();
        this.numMonsters = monsters.size();
        // shuffle the order of monsters for more unique fights
        Collections.shuffle(monsters,rand);
        int count = 0;
        // add all the monsters to the monster list, and make their names unique
        for (Creature creature : monsters){
            count += 1;
            creature.setName(creature.getName() + count);
            creature.addPerception(choiceFight.getPerceptionMonsterBonus());
        }
        ArrayList<Creature> tempTurnOrder = new ArrayList<>(monsters);
        // cast List<Object> to List<Adventurer> add to positionsOfAdventurers and add to turn order for shuffling
        for (Object object : state.getParty().getAllObjects()) {
            adventurers.add((Adventurer) object);
            tempTurnOrder.add(adventurers.getLast());
        }
        int totalPerception = 0;
        for(Creature creature : tempTurnOrder){
            totalPerception += creature.getPerception();
        }

        // generate a random ordering of adventurers and monsters weighted by perception
        while (!tempTurnOrder.isEmpty()) {
            // select the next adventurer/monster
            int nextItemIndex = rand.nextInt(totalPerception) - tempTurnOrder.getFirst().getPerception();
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

    /**
     * Generate the target of a monsters attack using a weighted random choice,
     * weighted by an Adventurers taunt. High taunt means more likely to be attacked by the monster linearly.
     * @return a specified target in the Adventurers list to be attacked by a monster
     */
    public int weightedTarget(){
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
    public int weightedMonsterAttackDamage(){
        Creature creature = turnOrder.get(turnOrderPosition);
        double maxRoll = (double) creature.getDamage() /3;
        maxRoll *= (int) state.getDifficulty().multiplier;
        return rand.nextInt((int) (maxRoll+1)) + creature.getDamage();
    }


    // the main fight loop,
    // checks if the fight is over,
    // runs the monster attack and recurses until it's the players turn,
    // then highlights the active Adventurer

    /**
     * The main fight loop:
     * Checks if the fight is over and if not who's turn it is. If the fight is over and the player
     * won, reward the player and update the game state. Else if the fight is lost,
     * update the game state and end the adventure through state.
     * Then checks if it is the player's turn, if it is, highlights the active adventurer.
     * Else it is the monster's turn.
     * Firstly use weightedTarget and getValidTargets to find the targets the monster will attack.
     * Then loop through each target attacked by the monster,dealing weightedMonsterAttackDamage damage
     * to each Adventure, calculated every time. Then checks if the adventurer is dead, and recurses runFight
     * until the fight is over, or it is the players turn.
     *
     */
    public void runFight() {
        if (numAdventurers == 0) {
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(event -> {
            state.addPoints(state.getAdventureService().getPoints());
            if (state.getGold() < state.getGuild().getMinCostOfAdventurer()) {
                state.startGameOverScreen(false, false);

            } else {
                state.checkDeaths();
                state.onAdventureEnd();
            }
            });
            pause.play();

        } else if(numMonsters == 0){
            // remove the Adventurers that are dead from the party
            state.checkDeaths();
            choiceFight.runReward();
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
            fightScreenController.styleCreature(turnOrderPosition,"-fx-background-color: #00fff0");
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(event -> {
                // Code to execute after 1 second (e.g., change scene, update text)
                fightScreenController.styleCreature(turnOrderPosition,"");
                // select a target
                int target = weightedTarget();
                List<Integer> targetList = getValidTargets(target);
                // attack each target
                for(Integer i : targetList){
                    fightScreenController.styleCreature(turnOrder.indexOf(adventurers.get(i)),"-fx-background-color: #fc9749");

                    int damage = weightedMonsterAttackDamage();
                    // apply the damage and check if the target died
                    boolean dead =  adventurers.get(i).takeDamage(damage);
                    if(dead){
                        killCreature(turnOrder.indexOf(adventurers.get(i)));
                    }
                }
                PauseTransition pause2 = new PauseTransition(Duration.seconds(0.2));
                pause2.setOnFinished(event2 -> {turnOrderPosition += 1;
                    // increment the turn order and run the fight loop
                    for (Integer j : targetList){
                        if (adventurers.get(j).getCurrentHealth() > 0) {
                            fightScreenController.styleCreature(turnOrder.indexOf(adventurers.get(j)), "");
                        }
                    }
                    turnOrderPosition = turnOrderPosition % turnOrder.size();
                    runFight(); });
                pause2.play();

            });
            pause.play();
        }

        }

    }

    // create the possible targets for different splash types

    /**
     * Determine the targets of an attack based on the damage type (single,splash_3,etc.)
     * @param target the specified target of an attack, the centre of where the splash spreads from if appropriate
     * @return a list of valid targets. Targets are alive and within the range of the attack
     */
    public List<Integer> getValidTargets(int target) {
        List<Integer> tempTargetList = switch (turnOrder.get(turnOrderPosition).getDamageType()) {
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
        if (turnOrder.get(turnOrderPosition).getClass() == Adventurer.class){
            targetList.removeIf(t -> t < 0 || t >= this.monsters.size() || this.monsters.get(t).getCurrentHealth() <= 0);
        } else {
            targetList.removeIf(t -> t< 0 || t >= adventurers.size() || adventurers.get(t).getCurrentHealth() <= 0);
        }

        return targetList;
    }

    /**
     * Kill a creature, and decrement the respective counts of numAdventures or numMonsters appropriately.
     * @param targetPos the turnOrder position of the dead creature
     */
    public void killCreature(int targetPos){
        // display the death
        fightScreenController.displayDeadCreature(targetPos);
        // decrement the adventurer count or monster count depending on who was killed
        if (turnOrder.get(targetPos).getClass() == Adventurer.class){
            numAdventurers -= 1;
        } else{
            numMonsters -= 1;
        }
    }
    // make the player attack a monster

    /**
     * Execute the players turn, attacking a specified monster and
     * dealing the appropriate damage to each appropriate target.
     * Then runs the main combat loop, runFight() to progress the fight.
     * @param target the target of the attack
     *
     */

    public void playerAttack(int target){
        Creature creature = turnOrder.get(turnOrderPosition);

        // ensure that it is the player's turn
        if (creature.getClass() == Adventurer.class){
            fightScreenController.setErrorLabel("");

            List<Integer> targetList = getValidTargets(target);

            // apply the damage to each target
            for(Integer i : targetList){
                // get the damage and each target
                int damage = creature.getDamage();
                boolean dead = monsters.get(i).takeDamage(damage);
                if(dead){
                    i = turnOrder.indexOf(monsters.get(i));
                    killCreature(i);
                }
            }
            // unhighlight the active Adventurer and increment the turnOrderPosition, then run the fight loop
            fightScreenController.styleCreature(turnOrderPosition,"");
            turnOrderPosition += 1;
            turnOrderPosition = turnOrderPosition % turnOrder.size();
            runFight();
        } else{
            fightScreenController.setErrorLabel("Please wait for your turn");
        }


    }

    public List<Creature> getTurnOrder() { return turnOrder; }
    public List<Creature> getMonsters() { return monsters; }

    // set the fightScreenController. Has to be done like this as they both depend on each other.
    public void setFightScreenController(FightScreenController fightScreenController) {
        this.fightScreenController = fightScreenController;
    }

    public String getTitle(){
        return choiceFight.getTitle();
    }

    public int getTurnOrderPosition() {
        return turnOrderPosition;
    }
}

