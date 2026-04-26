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

    @FXML
    private Label numExpeditionText;

    @FXML
    private Label nameErrorLabel;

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
        if (isNameValid()) {
            int numExpeditions = (int) expeditionNumSlider.getValue();
            String guildName = nameTextField.getText();
            getState().onSetupComplete(guildName, numExpeditions);
        }
    }

    public boolean isNameValid() {
        String name = nameTextField.getText();
        if (name.length() < 3) {
            nameErrorLabel.setText("Name must have at least 3 characters");
            return false;
        } else if (name.length() > 15) {
            nameErrorLabel.setText("Name must have at most 15 characters");
            return false;
        } else {
            for (int i = 0; i < name.length(); i++) {
                char ch = name.charAt(i);
                if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
                    nameErrorLabel.setText("Name must contain only letters and digits");
                    return false;
                }
            }
        }
        return true;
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
