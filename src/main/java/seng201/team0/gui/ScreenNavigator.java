package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.models.Choice;
import seng201.team0.models.Item;
import seng201.team0.models.State;
import seng201.team0.services.FightService;

import java.io.IOException;
import java.util.List;

/**
 * A class used for launching individual screens and holding the window that the game takes place in.
 */
public class ScreenNavigator {

    private final Stage stage;

    private final BorderPane rootPane;


    /**
     * Instantiates the ScreenNavigator.
     * @param stage The window the game takes place in
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    /**
     * Launches the first setup screen.
     * @param state the current state of the game
     */
    public void launchSetupScreen(State state) {
        ScreenController controller = new SetupScreenController(state);
        launchScreen(controller);
    }

    /**
     * Launches the second setup screen.
     * @param state the current state of the game
     */
    public void launchSetupContinuedScreen(State state) {
        ScreenController controller = new SetupContinuedScreenController(state);
        launchScreen(controller);
    }

    /**
     * Launches the guild screen.
     * @param state the current state of the game
     */
    public void launchGuildScreen(State state) {
        ScreenController controller = new GuildScreenController(state);
        launchScreen(controller);
    }

    /**
     * Launches the text encounter screen.
     * @param state the current state of the game
     * @param choice a Choice that contains all the relevant information for an event or fight
     */
    public void launchTextEncounterScreen(State state, Choice choice) {
        ScreenController controller = new TextEncounterController(state, choice);
        launchScreen(controller);
    }

    /**
     * Launches the start adventure screen.
     * @param state the current state of the game
     */
    public void launchStartAdventure(State state) {
        ScreenController controller = new StartAdventureScreenController(state);
        launchScreen(controller);
    }

    /**
     * Launches the fight screen.
     * @param state the current state of the game
     * @param fightService a service that handles all of the logic for the fight
     */
    public void launchFightScreen(State state, FightService fightService){
        FightScreenController fightScreenController = new FightScreenController(state,fightService);
        fightService.setFightScreenController(fightScreenController);
        ScreenController controller = fightScreenController;
        launchScreen(controller);
    }

    /**
     * Launches the reward screen.
     * @param state the current state of the game
     * @param rewardGold the gold obtained from the fight or event
     * @param rewardItems the items obtained from the fight or event
     * @param description the flavour text from the fight or event describing what happened after
     */
    public void launchRewardScreen(State state, int rewardGold, List<Item> rewardItems, String description) {
        ScreenController controller = new RewardScreenController(state, rewardGold, rewardItems, description);
        launchScreen(controller);
    }

    /**
     * Launches the end of adventure screen.
     * @param state the current state of the game
     */
    public void launchEndAdventure(State state) {
        ScreenController controller = new EndOfAdventureScreenController(state);
        launchScreen(controller);
    }

    /**
     * Launches the end of game screen.
     * @param state the current state of the game
     * @param win true if player won game, false if they lost
     * @param cannotAffordExpedition true if the player lost by not being able to afford the next adventure, false
     *                               otherwise
     */
    public void launchEndGame(State state, boolean win, boolean cannotAffordExpedition) {
        ScreenController controller = new EndGameScreenController(state, win, cannotAffordExpedition);
        launchScreen(controller);
    }

    private void launchScreen(ScreenController controller) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            setupLoader.setControllerFactory(param -> controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}