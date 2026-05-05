package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Difficulty;
import seng201.team0.models.State;

import java.util.ArrayList;

public class SetupContinuedScreenController extends ScreenController {
    @FXML
    private Button easyButton;
    @FXML
    private Button normalButton;
    @FXML
    private Button hardButton;
    @FXML
    private Label errorMessageLabel;
    @FXML
    private Button adventurerButton1;
    @FXML
    private Button adventurerButton2;
    @FXML
    private Button adventurerButton3;
    @FXML
    private Button adventurerButton4;
    @FXML
    private Button adventurerButton5;
    @FXML
    private Button adventurerButton6;
    @FXML
    private Label healthLabel;
    @FXML
    private Label damageLabel;
    @FXML
    private Label perceptionLabel;
    @FXML
    private Label tauntLabel;
    @FXML
    private Label payLabel;

    private ArrayList<Adventurer> adventurerOptions = new ArrayList<>();
    private ArrayList<Adventurer> selectedAdventurers = new ArrayList<>();

    protected SetupContinuedScreenController(State state) {
        super(state);
    }

    @FXML
    public void initialize() {
        for (int i = 0; i < 7; i ++) {
            adventurerOptions.add(new Adventurer(getState().getRand()));
        }
        adventurerButton1.setText(adventurerOptions.get(0).getName());
        adventurerButton2.setText(adventurerOptions.get(1).getName());
        adventurerButton3.setText(adventurerOptions.get(2).getName());
        adventurerButton4.setText(adventurerOptions.get(3).getName());
        adventurerButton5.setText(adventurerOptions.get(4).getName());
        adventurerButton6.setText(adventurerOptions.get(5).getName());
    }

    @FXML
    public void onSetupConfirmed() {
        System.out.println(selectedAdventurers);
        if (difficultySelected() && threeSelected()) {
            for (Adventurer adventurer : selectedAdventurers) {
                getState().addAdventurerToParty(adventurer);
            }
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

    @FXML
    public void onHover1() {
        changeStatsLabels(adventurerOptions.get(1));
    }

    @FXML
    public void onHover2() {
        changeStatsLabels(adventurerOptions.get(2));
    }

    @FXML
    public void onHover3() {
        changeStatsLabels(adventurerOptions.get(3));
    }

    @FXML
    public void onHover4() {
        changeStatsLabels(adventurerOptions.get(4));
    }

    @FXML
    public void onHover5() {
        changeStatsLabels(adventurerOptions.get(5));
    }

    @FXML
    public void onHover6() {
        changeStatsLabels(adventurerOptions.get(6));
    }

    @FXML
    public void selectAdventurer(int index) {
        selectedAdventurers.add(adventurerOptions.get(index));
    }

    public void unselectAdventurer(int index) {
        selectedAdventurers.remove(adventurerOptions.get(index));
    }

    @FXML
    public void onAdventurerButton1Clicked() {
        if (adventurerButton1.getOpacity() == 0.5) {
            unselectAdventurer(0);
            adventurerButton1.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(0);
            adventurerButton1.setOpacity(0.5);
        }
    }

    @FXML
    public void onAdventurerButton2Clicked() {
        if (adventurerButton2.getOpacity() == 0.5) {
            unselectAdventurer(1);
            adventurerButton2.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(1);
            adventurerButton2.setOpacity(0.5);
        }
    }

    @FXML
    public void onAdventurerButton3Clicked() {
        if (adventurerButton3.getOpacity() == 0.5) {
            unselectAdventurer(2);
            adventurerButton3.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(2);
            adventurerButton3.setOpacity(0.5);
        }
    }

    @FXML
    public void onAdventurerButton4Clicked() {
        if (adventurerButton4.getOpacity() == 0.5) {
            unselectAdventurer(3);
            adventurerButton4.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(3);
            adventurerButton4.setOpacity(0.5);
        }
    }

    @FXML
    public void onAdventurerButton5Clicked() {
        if (adventurerButton5.getOpacity() == 0.5) {
            unselectAdventurer(4);
            adventurerButton5.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(4);
            adventurerButton5.setOpacity(0.5);
        }
    }

    @FXML
    public void onAdventurerButton6Clicked() {
        if (adventurerButton6.getOpacity() == 0.5) {
            unselectAdventurer(5);
            adventurerButton6.setOpacity(1);
        } else if (selectedAdventurers.size() != 3) {
            selectAdventurer(5);
            adventurerButton6.setOpacity(0.5);
        }
    }

    @FXML
    public void changeStatsLabels(Adventurer adventurer) {
        healthLabel.setText("Max Health: " + adventurer.getMaxHealth());
        damageLabel.setText("Damage: " + adventurer.getDamage());
        perceptionLabel.setText("Perception: " + adventurer.getPerception());
        tauntLabel.setText("Taunt: " + adventurer.getTaunt());
        payLabel.setText("Pay: " + adventurer.getPay());
    }

    public boolean threeSelected() {
        if (selectedAdventurers.size() != 3) {
            errorMessageLabel.setText("Please select three adventurers");
            return false;
        }
        return true;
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
