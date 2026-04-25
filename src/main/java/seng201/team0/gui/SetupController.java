package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import seng201.team0.models.State;

public class SetupController extends ScreenController {

    @FXML
    private Label numExpeditionText;

    @FXML
    private Button setupConfirm;

    @FXML
    private TextField nameTextField;

    @FXML
    private Slider expeditionNumSlider;

    protected SetupController(State state) {
        super(state);
    }

    public void init(Stage stage) {
        expeditionNumSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            numExpeditionText.setText(String.valueOf(newValue.intValue()));
        });
    }

    @FXML
    public void onSetupConfirmed() {
        int numExpeditions = (int) expeditionNumSlider.getValue();
        String guildName = nameTextField.getText();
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
