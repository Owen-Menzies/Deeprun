package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import seng201.team0.models.Adventurer;
import seng201.team0.models.Biome;
import seng201.team0.models.State;

public class StartAdventureScreenController extends ScreenController {
    public Label errorMessageLabel;
    public Button mountainsButton;
    public Button cityButton;
    public Button forestButton;

    private Biome selectedBiome = null;

    protected StartAdventureScreenController(State state) {
        super(state);
    }

    @FXML
    public void StartAdventure() {
        if (biomeSelected()) {
            getState().onStartAdventureCompete(selectedBiome);
        }

    }

    @FXML
    public void onForestClicked() {
        selectedBiome = Biome.FOREST;
        forestButton.setDisable(true);
        mountainsButton.setDisable(false);
        cityButton.setDisable(false);
    }

    @FXML
    public void onMountainsClicked() {
        selectedBiome = Biome.MOUNTAINS;
        forestButton.setDisable(false);
        mountainsButton.setDisable(true);
        cityButton.setDisable(false);
    }

    @FXML
    public void onCityClicked() {
        selectedBiome = Biome.CITY;
        forestButton.setDisable(false);
        mountainsButton.setDisable(false);
        cityButton.setDisable(true);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/start_adventure.fxml";
    }


    @Override
    protected String getTitle() {
        return "Start Adventure";
    }
    public boolean biomeSelected() {
        if (getState().getDifficulty() == null) {
            errorMessageLabel.setText("Please select a difficulty.");
            return false;
        }
        return true;
    }
}
