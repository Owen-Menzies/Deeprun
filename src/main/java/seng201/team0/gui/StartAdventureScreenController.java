package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Biome;
import seng201.team0.models.State;

/**
 * Allows the user to select a Biome, which an adventure is then started in.
 */
public class StartAdventureScreenController extends ScreenController {
    @FXML private Label errorMessageLabel;
    @FXML private Button mountainsButton;
    @FXML private Button cityButton;
    @FXML private Button forestButton;

    private Biome selectedBiome = null;

    /**
     * Calls state.onStartAdventureCompete(Biome) once complete which starts an adventure in the specified biome.
     * @param state the game state
     */
    protected StartAdventureScreenController(State state) {
        super(state);
    }

    /**
     * Checks if the biome is selected, then starts an adventure in the specified biome.
     */
    @FXML
    public void startAdventure() {
        if (biomeSelected()) {
            getState().onStartAdventureCompete(selectedBiome);
        }

    }

    /**
     * Set the selected biome to FOREST and display this to the user.
     */
    @FXML
    public void onForestClicked() {
        selectedBiome = Biome.FOREST;
        forestButton.setDisable(true);
        mountainsButton.setDisable(false);
        cityButton.setDisable(false);
    }

    /**
     * Set the selected biome to MOUNTAINS and display this to the user.
     */
    @FXML
    public void onMountainsClicked() {
        selectedBiome = Biome.MOUNTAINS;
        forestButton.setDisable(false);
        mountainsButton.setDisable(true);
        cityButton.setDisable(false);
    }
    /**
     * Set the selected biome to CITY and display this to the user.
     */
    @FXML
    public void onCityClicked() {
        selectedBiome = Biome.CITY;
        forestButton.setDisable(false);
        mountainsButton.setDisable(false);
        cityButton.setDisable(true);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/startAdventure.fxml";
    }


    @Override
    protected String getTitle() {
        return "Start Adventure";
    }

    private boolean biomeSelected() {
        if (selectedBiome == null) {
            errorMessageLabel.setText("Please select a biome.");
            return false;
        }
        return true;
    }
}
