package seng201.team0.models;

import java.util.List;

/**
 * Extends Choice to a fight.
 * Has monsters to fight and a perception bonus to apply to monsters.
 * Can run the reward for the fight.
 *
 */
public class ChoiceFight extends Choice {

    private final int perceptionMonsterBonus;
    private final List<Creature> monsters;
    private final ChoiceReward reward;

    /**
     * A choice that starts a fight between the player and their Adventurers from the party,
     * and the Monsters in this FightChoice.
     * @param title of the fight
     * @param depthIncrement increase the depth of the adventurer
     * @param perceptionMonsterBonus give the monsters a higher perception in the fight
     * @param monsters a List of monsters to fight
     * @param reward reward for winning the fight
     * @param state the current state of the game
     */
    public ChoiceFight(String title, int depthIncrement,
                       int perceptionMonsterBonus, List<Creature> monsters, ChoiceReward reward, State state) {

        super(title, depthIncrement, null, null,state);
        this.perceptionMonsterBonus = perceptionMonsterBonus;
        this.monsters = monsters;
        this.reward = reward;
    }

    public int getPerceptionMonsterBonus() {
        return perceptionMonsterBonus;
    }


    /**
     * Increment the depth in the game state.
     * Start the fight encounter.
     */
    @Override
    public void runEvent() {
        //
        getState().getAdventureService().addAdventureDepth(super.getDepthIncrement());
        getState().startFight(this);
        // run the reward for the fight
    }

    /**
     * run the reward for the fight.
     */
    public void runReward(){
        reward.runEvent();
    }

    public List<Creature> getMonsters() { return monsters; }
}
