package seng201.team0.models;

import seng201.team0.services.EncounterService;
import java.util.List;

/**
 * Extends Choice to a fight.
 * Has monsters to fight and a perception bonus to apply to monsters.
 * Can run the reward for the fight.
 *
 */
public class ChoiceFight extends Choice implements RunnableEvent{

    private final int perceptionMonsterBonus;
    private final List<Creature> monsters;
    private final EncounterService encounterService;
    private final ChoiceReward reward;

    /**
     *
     * @param title of the fight
     * @param depthIncrement increase the depth of the adventurer
     * @param subchoices potential subChoices to run after the fight, not implemented
     * @param description decription of fight
     * @param perceptionMonsterBonus give the monsters a higher perception in the fight
     * @param monsters a List of monsters to fight
     * @param encounterService
     * @param reward reward for winning the fight
     * @param state
     */
    public ChoiceFight(String title, int depthIncrement, List<Choice> subchoices, String description,
                           int perceptionMonsterBonus, List<Creature> monsters, EncounterService encounterService, ChoiceReward reward,State state) {

        super(title, depthIncrement, subchoices, description,state);
        this.perceptionMonsterBonus = perceptionMonsterBonus;
        this.monsters = monsters;
        this.encounterService = encounterService;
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
        super.getState().getEncounterService().addAdventureDepth(super.getDepthIncrement());
        encounterService.startFight(monsters,this);
        // run the reward for the fight
    }

    /**
     * run the reward for the fight
     */
    public void runReward(){
        reward.runEvent();
    }

}
