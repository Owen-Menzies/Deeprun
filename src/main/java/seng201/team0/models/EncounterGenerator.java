package seng201.team0.models;

import seng201.team0.services.EncounterService;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EncounterGenerator {
    private List<Encounter> encounters;
    private Random rand;
    private EncounterService encounterService;
    private State state;
    public EncounterGenerator(EncounterService encounterService, State state) {
        this.encounterService = encounterService;
        this.state = state;
        this.rand = state.getRand();


    }

    public Encounter GoblinBridge(){
        // Goblin Toll bridge
        String goblinBridge = "A rickety wooden bridge spans a muddy river gorge. " +
                "Seated across it are five goblins, feet dangling, eating something rottern." +
                " A hand-painted sign reads: TOLl — 5 GOLD. One goblin waves cheerfully.";
        ChoiceReward rewardFightGoblins = new ChoiceReward(null,0,null,null
                ,10,5,null,null,state,20);

        List<Creature> monsters = new ArrayList<>();
        monsters.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monsters.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());


        Choice fightGoblins = new ChoiceFight("Battle the goblins",5,null,
                null,0,monsters,encounterService,rewardFightGoblins,state);

        Choice payToll = new ChoiceReward("Pay the toll",2,null,
                "You bite the bullet and pay the goblins",-5,0,null,null,state,5);

        List<Choice> goblinBridgeSubchoices = new ArrayList<>();
        goblinBridgeSubchoices.add(fightGoblins);
        goblinBridgeSubchoices.add(payToll);
        Choice goblinBridgeChoice = new Choice("Toll bridge",10,goblinBridgeSubchoices,goblinBridge,state);
        return new Encounter(Biome.FOREST,5, "", goblinBridgeChoice);
    }
}
