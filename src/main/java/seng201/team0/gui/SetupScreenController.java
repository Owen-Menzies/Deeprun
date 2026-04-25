package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team0.models.State;

import java.util.Arrays;
import java.util.Objects;

public class SetupScreenController extends ScreenController {

    private State state;
    @FXML
    private Label numExpeditionText;

    @FXML
    private Button setupConfirm;

    @FXML
    private TextField nameTextField;

    @FXML
    private Slider expeditionNumSlider;

    protected SetupScreenController(State state) {
        super(state);
    }

    @FXML
    public void initialize() {
        expeditionNumSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            numExpeditionText.setText(String.valueOf(newValue.intValue()));
        });
    }

    @FXML
    public void onSetupConfirmed() {
        int numExpeditions = (int) expeditionNumSlider.getValue();
        String guildName = nameTextField.getText();
        getState().onSetupComplete(nameTextField.getText(), (int) expeditionNumSlider.getValue());
    }

    public State getState() {
        return state;
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/setup.fxml";
    }

    @Override
    protected String getTitle() {
        return "Setup Screen";
    }


}
