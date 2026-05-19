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

public class ScreenNavigator {

    private final Stage stage;

    private final BorderPane rootPane;


    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    public void launchSetupScreen(State state) {
        ScreenController controller = new SetupScreenController(state);
        launchScreen(controller);
    }

    public void launchSetupContinuedScreen(State state) {
        ScreenController controller = new SetupContinuedScreenController(state);
        launchScreen(controller);
    }

    public void launchGuildScreen(State state) {
        ScreenController controller = new GuildScreenController(state);
        launchScreen(controller);
    }
    public void launchTextEncounterScreen(State state, Choice choice) {
        ScreenController controller = new TextEncounterController(state, choice);
        launchScreen(controller);
    }

    public void launchStartAdventure(State state) {
        ScreenController controller = new StartAdventureScreenController(state);
        launchScreen(controller);
    }
    public void launchFightScreen(State state, FightService fightService){
        FightScreenController fightScreenController = new FightScreenController(state,fightService);
        fightService.setFightScreenController(fightScreenController);
        ScreenController controller = fightScreenController;
        launchScreen(controller);
    }

    public void launchRewardScreen(State state, int rewardGold, List<Item> rewardItems, String description) {
        ScreenController controller = new RewardScreenController(state, rewardGold, rewardItems, description);
        launchScreen(controller);
    }

    public void launchEndAdventure(State state) {
        ScreenController controller = new EndOfAdventureScreenController(state);
        launchScreen(controller);
    }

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