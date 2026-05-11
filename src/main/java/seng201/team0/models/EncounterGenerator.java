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
    public EncounterGenerator(Random rand, EncounterService encounterService, State state) {
        this.rand = rand;
        this.encounterService = encounterService;
        this.state = state;


    }

    private Encounter GoblinBridge(){
        // Goblin Toll bridge
        String goblinBridge = "A rickety wooden bridge spans a muddy river gorge. " +
                "Seated across it are five goblins, feet dangling, eating something unidentifiable." +
                " A hand-painted sign reads: TOLl — 5 GOLD. One goblin waves cheerfully.";
        ChoiceReward rewardFightGoblins = new ChoiceReward(null,0,null,null
                ,10,5,null,null,rand,state);

        List<Creature> monsters = new ArrayList<>();
        monsters.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monsters.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());


        Choice fightGoblins = new ChoiceFight("Battle the goblins",5,null,
                null,0,monsters,encounterService,rewardFightGoblins);

        Choice payToll = new ChoiceReward("Pay the toll",2,null,
                "You bite the bullet and pay the goblins",-5,0,null,null,rand,state);

        List<Choice> goblinBridgeSubchoices = new ArrayList<>();
        goblinBridgeSubchoices.add(fightGoblins);
        goblinBridgeSubchoices.add(payToll);

        return new Encounter(Biome.FOREST,5,goblinBridge,"",goblinBridgeSubchoices);
    }
}
