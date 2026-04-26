package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team0.models.Difficulty;
import seng201.team0.models.State;

public class SetupContinuedScreenController extends ScreenController {

    @FXML
    private Button easyButton;

    @FXML
    private Button normalButton;

    @FXML
    private Button hardButton;

    @FXML
    private Label errorMessageLabel;

    protected SetupContinuedScreenController(State state) {
        super(state);
    }

    @FXML
    public void initialize() {

    }

    @FXML
    public void onSetupConfirmed() {
        if (difficultySelected()) {
            getState().onSetupContinuedComplete();
        }
    }

    @FXML
    public void easySelected() {
        getState().setDifficulty(Difficulty.EASY);
        easyButton.setDisable(true);
        normalButton.setDisable(false);
        hardButton.setDisable(false);
    }

    @FXML
    public void normalSelected() {
        getState().setDifficulty(Difficulty.NORMAL);
        easyButton.setDisable(false);
        normalButton.setDisable(true);
        hardButton.setDisable(false);
    }

    @FXML
    public void hardSelected() {
        getState().setDifficulty(Difficulty.HARD);
        easyButton.setDisable(false);
        normalButton.setDisable(false);
        hardButton.setDisable(true);
    }

    public boolean difficultySelected() {
        if (getState().getDifficulty() == null) {
            errorMessageLabel.setText("Please select a difficulty.");
            return false;
        }
        return true;
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/setup_continued.fxml";
    }

    @Override
    protected String getTitle() {
        return "Setup Screen";
    }


}
