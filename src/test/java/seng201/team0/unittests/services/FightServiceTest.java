package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.gui.FightScreenController;
import seng201.team0.models.*;
import seng201.team0.services.FightService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Counter implementation
 * @author seng201 teaching team
 */
public class FightServiceTest {
    private FightService fightService;
    private State state;
    int maxHealth = 1;
    int damage = 1;
    int perception = 9;
    int taunt = 1;
    int pay = 1 ;
    int cost = 1;
    String name = "John";
    DamageType damageType = DamageType.SINGLE;
    private FightScreenController fightScreenController;

    Adventurer a1 = new Adventurer(maxHealth,damage,perception,taunt,name+"1", damageType,pay,cost);
    Adventurer a2 = new Adventurer(maxHealth,damage,perception,taunt,name+"2", damageType,pay,cost);
    Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name+"3", damageType,pay,cost);
    Adventurer a4 = new Adventurer(maxHealth,damage,perception,taunt,name+"4", damageType,pay,cost);
    Adventurer a5 = new Adventurer(maxHealth,damage,perception,taunt,name+"5", damageType,pay,cost);

    /**
     * Setup before each test, we create two objects, one an actual
     * instance of our CounterService class, and another a mocked version
     * that has overridden methods.
     */

    @BeforeEach
    public void setupTest() {
        state = new State(new Storable(5));
        state.addAdventurerToParty(a1);
        state.addAdventurerToParty(a2);
        state.addAdventurerToParty(a3);
        state.addAdventurerToParty(a4);
        state.addAdventurerToParty(a5);

        List<Creature> monsters = new ArrayList<>(MonsterGenerator.GOBLIN.getMonster(4));
        monsters.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());

        ChoiceFight fightGoblins = new ChoiceFight("Battle the goblins",5,0,
                monsters,null,state);
        fightService = new FightService(state, fightGoblins);

        fightScreenController = new FightScreenController(state,fightService);
        fightService.setFightScreenController(fightScreenController);

    }

    /**
     * Test incrementing the counter by one, normal JUnit test
     */
    @Test
    void testGetValidTargets() {
        assertEquals(List.of(2),fightService.getValidTargets(2));
//        System.out.println("fightService = " + fightService.getTurnOrder());
        fightService.getTurnOrder().getFirst().setDamageType(DamageType.SPLASH_3);
        assertEquals(List.of(3,4,2),fightService.getValidTargets(3));
        assertEquals(List.of(4,3),fightService.getValidTargets(4));
        a4.takeDamage(100);
        assertEquals(List.of(4),fightService.getValidTargets(4));
        fightService.getTurnOrder().getFirst().setDamageType(DamageType.SPLASH_5);
        assertEquals(List.of(4,2),fightService.getValidTargets(4));
        fightService.getTurnOrder().getFirst().setDamageType(DamageType.SPLASH_ALL);
        assertEquals(List.of(0,1,2,4),fightService.getValidTargets(4));
    }

    @Test
    void testGetWeightedTarget(){
        assertEquals(0,fightService.weightedTarget());
        a5.addTaunt(100000);
        assertEquals(4,fightService.weightedTarget());
        a5.takeDamage(100);
        a4.addTaunt(1000);
        assertEquals(3,fightService.weightedTarget());

    }

    // make sure that the weighted target never produces an index-out-of-bounds exception, even with a bad roll
//    @RepeatedTest(100)
//    void testWeightedTarget() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
//        assertDoesNotThrow(() -> fightService.weightedTarget());
//
//
//    }
//    @RepeatedTest(100)
//    void testValidTarget() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
//        assertDoesNotThrow(() -> fightService.());
//
//
//    }

//   void testLaunchScreen(){
//       FXAppEntry.launch(FXAppEntry.class);
//       Stage primaryStage = new Stage();
//       state = new State(new ScreenNavigator(primaryStage));
//       state.startFightScreen(fightService);
//   }

//    @RepeatedTest(5)
//    void testAddGold() {
//        System.out.println("fightService = " + fightService.getTurnOrder());
//        System.out.println("fightService.getPositionsOfMonsters() = " + fightService.getMonsters());
//    }

}
