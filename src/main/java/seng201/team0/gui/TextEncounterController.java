package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Choice;
import seng201.team0.models.State;

import java.util.List;

/**
 * Displays text and possible choices to the user.
 * Gets data from a Choice object.
 */
public class TextEncounterController extends ScreenController{
    @FXML
    public Label titleLabel;
    @FXML
    public Label descriptionLabel;
    @FXML
    public Button Option1Button;
    @FXML
    public Button Option2Button;
    @FXML
    public Button Option3Button;
    private List<Button> optionButtons;
    private Choice choice;

    /**
     * Instantiates the TextEncounterController.
     * @param state the current State of the game
     * @param choice a Choice describing the text encounter to be displayed
     */
    protected TextEncounterController(State state, Choice choice) {
        super(state);
        this.choice = choice;
    }

    /**
     * Sets the title and the description and each option button to display
     * their respective information. Disables and makes invisible the Option buttons that
     * are not set.
     */
    @FXML
    public void initialize(){
        titleLabel.setText(choice.getTitle());
        descriptionLabel.setText(choice.getDescription());
        optionButtons = List.of(Option1Button,Option2Button,Option3Button);
        // disable unused buttons
        for (int i = 2; i >= choice.getSubchoices().size(); i--) {
            optionButtons.get(i).setDisable(true);
            optionButtons.get(i).setVisible(false);

        }
        // set the title of used buttons to the options choice
        for (int i = 0; i < choice.getSubchoices().size(); i++) {
            optionButtons.get(i).setText(choice.getSubchoices().get(i).getTitle());
        }



    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/text_encounter.fxml";
    }

    @Override
    protected String getTitle() {
        return "Encounter";
    }

    @FXML
    public void onOption1Pressed() {
        choice.getSubchoices().getFirst().runEvent();
    }

    @FXML
    public void onOption2Pressed() {
        choice.getSubchoices().get(1).runEvent();
    }

    @FXML
    public void onOption3Pressed() {
        choice.getSubchoices().getLast().runEvent();

    }
}
