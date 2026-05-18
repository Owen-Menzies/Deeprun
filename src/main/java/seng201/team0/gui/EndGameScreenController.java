package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.models.State;

public class EndGameScreenController extends ScreenController {
    @FXML Label winLabel;
    @FXML Label expeditionLabel;
    @FXML Label goldLabel;
    @FXML Label scoreLabel;
    private boolean win;

    protected EndGameScreenController(State state, boolean win) {
        super(state);
        this.win = win;
    }

    @FXML void initialize() {
        if (win) {
            winLabel.setText("You win!");
        } else {
            winLabel.setText("You lose!");
        }
        expeditionLabel.setText("Expeditions completed: "+getState().getExpeditionNumber()+"/"+getState().getMaxExpeditions());
        goldLabel.setText("Final gold: "+getState().getGold());
        scoreLabel.setText("Final score: "+getState().getPoints());
    }

    // Starts a new game
    @FXML void onPlayAgain() {
        new State(getState().getNavigator());
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/end_game.fxml";
    }

    @Override
    protected String getTitle() {
        return "The End";
    }


}
