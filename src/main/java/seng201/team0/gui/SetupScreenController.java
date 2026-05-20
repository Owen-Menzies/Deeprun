package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team0.models.State;

/**
 * A class for controlling the gui on the first setup screen.
 */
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

    /**
     * Instantiates the SetupScreenController.
     * @param state the current state of the game.
     */
    protected SetupScreenController(State state) {
        super(state);
    }

    /**
     * Initializes a listener on the expeditionNumSlider that changes the numExpeditionText when it's value changes.
     */
    @FXML
    public void initialize() {
        expeditionNumSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            numExpeditionText.setText(String.valueOf(newValue.intValue()));
        });
    }

    /**
     * Saves the users name if it is valid and their number of expeditions, then launches the second setup screen.
     */
    @FXML
    public void onSetupConfirmed() {
        if (isNameValid()) {
            int numExpeditions = (int) expeditionNumSlider.getValue();
            String guildName = nameTextField.getText();
            getState().onSetupComplete(guildName, numExpeditions);
        }
    }

    /**
     * Determines if a players guild name is value.
     * @return true if the name is between 3 and 15 characters and contains only letters and digits, false otherwise
     */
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
