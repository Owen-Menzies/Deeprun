package seng201.team0.unittests.services;

import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.AdventureService;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdventureServiceTest {
    private static State state;
    private final Biome biome = Biome.FOREST;
    private AdventureService adventureService;
    //
    static class FakeNavigator extends ScreenNavigator {

        public FakeNavigator(Stage stage) {
            super(stage);
        }

        public void launchTextEncounterScreen(State state, Choice choice){

        }
    }

    @BeforeAll
    static void setupStateNavigator(){
    }
//    @BeforeEach
//    void SetupTests(){
//        encounterService = new EncounterService(state,biome);
//    }
//
//    @Test
//    void TestNextEncounter(){
////        System.out.println("state.getNavigator() = " + state.getNavigator());
////        state.onStartAdventureCompete(biome);
////        adventureService.startAdventure();
//    }
}
