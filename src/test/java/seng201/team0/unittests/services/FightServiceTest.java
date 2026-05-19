package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import seng201.team0.gui.FXAppEntry;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.EncounterService;
import seng201.team0.services.FightService;
import javafx.stage.Stage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test Counter implementation
 * @author seng201 teaching team
 */
class FightServiceTest {
    private FightService fightService;
    private State state;

    /**
     * Setup before each test, we create two objects, one an actual
     * instance of our CounterService class, and another a mocked version
     * that has overridden methods.
     */

    @BeforeEach
    public void setupTest() {
        Random rand = new Random(1);
        // Use CounterService directly
        state = new State(new Storable(5));
        for (int i = 0; i < 5; i++) {
            state.addAdventurerToParty(new Adventurer(rand));
//            System.out.println("state.getParty().getAllObjects().getLast() = " + state.getParty().getAllObjects().getLast());
        }
        List<Creature> monsters = new ArrayList<>();
        monsters.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monsters.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());

        ChoiceFight fightGoblins = new ChoiceFight("Battle the goblins",5,null,
                null,0,monsters,new EncounterService(state,Biome.FOREST),null,state);
        fightService = new FightService(state,monsters, fightGoblins);
    }

    /**
     * Test incrementing the counter by one, normal JUnit test
     */
//    @Test
//    void testRunFight(){
//        fightService.runFight();
//    }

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
