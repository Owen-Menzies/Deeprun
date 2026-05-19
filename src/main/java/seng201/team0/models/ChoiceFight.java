package seng201.team0.models;

import seng201.team0.services.AdventureService;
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
    private final AdventureService adventureService;
    private final ChoiceReward reward;

    /**
     * A choice that starts a fight between the player and their Adventurers from the party,
     * and the Monsters in this FightChoice
     * @param title of the fight
     * @param depthIncrement increase the depth of the adventurer
     * @param subchoices potential subChoices to run after the fight, not implemented
     * @param description description of fight
     * @param perceptionMonsterBonus give the monsters a higher perception in the fight
     * @param monsters a List of monsters to fight
     * @param adventureService
     * @param reward reward for winning the fight
     * @param state
     */
    public ChoiceFight(String title, int depthIncrement, List<Choice> subchoices, String description,
                       int perceptionMonsterBonus, List<Creature> monsters, AdventureService adventureService, ChoiceReward reward, State state) {

        super(title, depthIncrement, subchoices, description,state);
        this.perceptionMonsterBonus = perceptionMonsterBonus;
        this.monsters = monsters;
        this.adventureService = adventureService;
        this.reward = reward;
    }

    public int getPerceptionMonsterBonus() {
        return perceptionMonsterBonus;
    }

    @Override
    public String getTitle() {
        return super.getTitle();
    }

    /**
     * Increment the depth in the game state.
     * Start the fight encounter
     */
    @Override
    public void runEvent() {
        super.getState().getAdventureService().addAdventureDepth(super.getDepthIncrement());
        adventureService.startFight(this);
        // run the reward for the fight
    }

    /**
     * run the reward for the fight
     */
    public void runReward(){
        reward.runEvent();
    }

    public List<Creature> getMonsters() { return monsters; }
}
