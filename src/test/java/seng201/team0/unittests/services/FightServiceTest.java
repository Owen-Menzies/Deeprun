package seng201.team0.unittests.services;

import javafx.application.Application;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import seng201.team0.gui.FXAppEntry;
import seng201.team0.gui.FightScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.FightService;
import javafx.stage.Stage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test Counter implementation
 * @author seng201 teaching team
 */
class FightServiceTest {
    private FightService fightService;
    private State state;
    private List<Creature> monsters = new ArrayList<>();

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

        for (int i = 0; i < 5; i++) {

            monsters.add(new Creature(i));
//            System.out.println("monsters = " + monsters.getLast());
        }


        fightService = new FightService(state,monsters, null);
    }

    /**
     * Test incrementing the counter by one, normal JUnit test
     */
   @Test
   void testLaunchScreen(){
       FXAppEntry.launch(FXAppEntry.class);
       Stage primaryStage = new Stage();
       state = new State(new ScreenNavigator(primaryStage));
       state.startFightScreen(fightService);
   }

    @RepeatedTest(5)
    void testAddGold() {
        System.out.println("fightService = " + fightService.getTurnOrder());
        System.out.println("fightService.getPositionsOfMonsters() = " + fightService.getPositionsOfMonsters());
    }

}
