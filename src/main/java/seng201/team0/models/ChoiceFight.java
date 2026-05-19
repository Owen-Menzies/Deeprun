package seng201.team0.models;

import seng201.team0.services.EncounterService;
import seng201.team0.services.FightService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ChoiceFight extends Choice implements RunnableEvent{

    private final int perceptionMonsterBonus;
    private final List<Creature> monsters;
    private final EncounterService encounterService;
    private final ChoiceReward reward;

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

    public List<Creature> getMonsters() {
        return monsters;
    }


    @Override
    public void runEvent() {
        super.getState().getEncounterService().addAdventureDepth(super.getDepthIncrement());
        encounterService.startFight(monsters,this);
        // run the reward for the fight
    }
    public void runReward(){
        reward.runEvent();
    }

}
