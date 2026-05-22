package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.models.State;

/**
 * A class for controlling the gui of the game over screen.
 */
public class EndGameScreenController extends ScreenController {
    @FXML public Label winLabel;
    @FXML public Label expeditionLabel;
    @FXML public Label goldLabel;
    @FXML public Label scoreLabel;
    @FXML public Label softlockLabel;
    @FXML public Label guildLabel;
    private final boolean win;
    private final boolean cannotAffordExpedition;

    /**
     * Instantiates EndGameScreenController.
     * @param state the current state of the game
     * @param win a boolean for whether the player won or not
     * @param cannotAffordExpedition a boolean for whether the player couldn't afford another adventure
     */
    protected EndGameScreenController(State state, boolean win, boolean cannotAffordExpedition) {
        super(state);
        this.win = win;
        this.cannotAffordExpedition = cannotAffordExpedition;
    }

    /**
     * Sets gui based on whether the player won or lost or whether they couldn't afford another adventure.
     */
    @FXML public void initialize() {
        if (win) {
            winLabel.setText("You win!");
        } else {
            winLabel.setText("You lose!");
        }
        softlockLabel.setVisible(false);
        if (cannotAffordExpedition) {
            softlockLabel.setVisible(true);
        }
        guildLabel.setText("Guild: " + getState().getGuildName());
        expeditionLabel.setText("Expeditions completed: "+getState().getExpeditionNumber()+"/"+getState().getMaxExpeditions());
        goldLabel.setText("Final gold: "+getState().getGold());
        scoreLabel.setText("Final score: "+getState().getPoints());
    }

    /**
     * Creates a new state with the old navigator in order to start a new game.
     */
    @FXML public void onPlayAgain() {
        new State(getState().getNavigator());
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/endGame.fxml";
    }

    @Override
    protected String getTitle() {
        return "The End";
    }


}
