package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Creature;
import seng201.team0.models.Object;
import seng201.team0.models.State;
import seng201.team0.services.FightService;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows the information to the user about a fight.
 * Has monsters and Adventurers that attack and kill each other.
 * Allows the user to select a monster for a given adventurer to attack.
 * Displays dead monsters and the current health and turn order for the fight.
 *
 *
 */
public class FightScreenController extends ScreenController{
    private final int MAX_PARTY_SIZE = 5;
    private final int MAX_MONSTER_SIZE = 10;

    @FXML
    public Button Adventurer0;
    @FXML
    public Button Adventurer1;
    @FXML
    public Button Adventurer2;
    @FXML
    public Button Adventurer3;
    @FXML
    public Button Adventurer4;

    @FXML
    public Button Monster0;
    @FXML
    public Button Monster1;
    @FXML
    public Button Monster2;
    @FXML
    public Button Monster3;
    @FXML
    public Button Monster4;
    @FXML
    public Button Monster5;
    @FXML
    public Button Monster6;
    @FXML
    public Button Monster7;
    @FXML
    public Button Monster8;
    @FXML
    public Button Monster9;
    @FXML
    public Label errorLabel;
    @FXML
    public Label titleLabel;
    public Label turnOrderString;
    private int selectedMonster = -1;
    private final FightService fightService;
    private List<Button> adventurerButtons;
    private List<Button> monsterButtons;
    private State state;
    private List<Button> turnOrderButtons;


    protected FightScreenController(State state, FightService fightService) {
        super(state);
        this.state = state;
        this.fightService = fightService;

    }

    /**
     * Disables the buttons of unused Adventurer and Monster slots, and sets the titles of the rest.
     * Sets up a TurnOrderButtons list for easier indexing from FightService.
     * Then starts the main combat loop in FightService
     */
    @FXML
    public void initialize() {
        List<Object> adventurersTemp = state.getParty().getAllObjects();
        List<Adventurer> adventurers = new ArrayList<>();
        for (Object object : adventurersTemp) {
            adventurers.add((Adventurer) object);
        }
        titleLabel.setText(fightService.getTitle());
        List<Creature> monsters = fightService.getMonsters();
        List<Creature> turnOrder = fightService.getTurnOrder();
        adventurerButtons = List.of(Adventurer0,Adventurer1,Adventurer2,Adventurer3,Adventurer4);
        monsterButtons = List.of(Monster0, Monster1, Monster2, Monster3, Monster4, Monster5, Monster6, Monster7, Monster8, Monster9);
        turnOrderButtons = new ArrayList<>();
        for(Creature creature : turnOrder){
            if(creature.getClass() == Adventurer.class) {
                int position = adventurers.indexOf(creature);
                turnOrderButtons.add(adventurerButtons.get(position));
            } else {
                int position = monsters.indexOf(creature);
                turnOrderButtons.add(monsterButtons.get(position));
            }

        }
        for (int i = MAX_PARTY_SIZE-1; i >= adventurers.size(); i--) {
            adventurerButtons.get(i).setDisable(true);
            adventurerButtons.get(i).setVisible(false);
        }
        for (int i = MAX_MONSTER_SIZE-1; i >= monsters.size(); i--) {
            monsterButtons.get(i).setDisable(true);
            monsterButtons.get(i).setVisible(false);
        }

        for (int i = 0; i < adventurers.size(); i++) {
            adventurerButtons.get(i).setText(adventurers.get(i).getName());
        }
        for (int i = 0; i < monsters.size(); i++) {
            monsterButtons.get(i).setText(monsters.get(i).getName());
        }
        generateTurnOrder(turnOrder);
        fightService.runFight();
    }

    public void setErrorLabel(String message){
        errorLabel.setText(message);
    }

    public void setTitle(String message){
        titleLabel.setText(message);
    }

    public void onMonsterButtonClicked(){
        fightService.playerAttack(selectedMonster);
    }

    /**
     * Displays a dead creature by disabling the button and changing the style.
     * @param index The index of the creature in the turnOrder, can be a Monster or and Adventurer
     */
    public void displayDeadCreature(int index){
        turnOrderButtons.get(index).setDisable(true);
        turnOrderButtons.get(index).setOpacity(0.5);
        turnOrderButtons.get(index).setStyle("-fx-background-color: #880000");
    }

    public void onAdventurer0Clicked(ActionEvent actionEvent) { }
    public void onAdventurer1Clicked(ActionEvent actionEvent) { }
    public void onAdventurer2Clicked(ActionEvent actionEvent) { }
    public void onAdventurer3Clicked(ActionEvent actionEvent) { }
    public void onAdventurer4Clicked(ActionEvent actionEvent) { }

    public void onMonster0Clicked(ActionEvent actionEvent) { selectedMonster = 0; onMonsterButtonClicked();}
    public void onMonster1Clicked(ActionEvent actionEvent) { selectedMonster = 1; onMonsterButtonClicked();}
    public void onMonster2Clicked(ActionEvent actionEvent) { selectedMonster = 2; onMonsterButtonClicked();}
    public void onMonster3Clicked(ActionEvent actionEvent) { selectedMonster = 3; onMonsterButtonClicked();}
    public void onMonster4Clicked(ActionEvent actionEvent) { selectedMonster = 4; onMonsterButtonClicked();}
    public void onMonster5Clicked(ActionEvent actionEvent) { selectedMonster = 5; onMonsterButtonClicked();}
    public void onMonster6Clicked(ActionEvent actionEvent) { selectedMonster = 6; onMonsterButtonClicked();}
    public void onMonster7Clicked(ActionEvent actionEvent) { selectedMonster = 7; onMonsterButtonClicked();}
    public void onMonster8Clicked(ActionEvent actionEvent) { selectedMonster = 8; onMonsterButtonClicked();}
    public void onMonster9Clicked(ActionEvent actionEvent) { selectedMonster = 9; onMonsterButtonClicked();}

    /**
     * Creates and displays String consisting of a list of Creatures and their current healths
     * that are alive, in the order given by turnOrder.
     * @param turnOrder The order of the creatures to be displayed in.
     */
    public void generateTurnOrder(List<Creature> turnOrder){
        String generateTurnOrderString = "";
        for(Creature creature : turnOrder) {
            if (creature.getCurrentHealth() > 0) {
                generateTurnOrderString = generateTurnOrderString + creature.getName() + " " + creature.getCurrentHealth() + "\n";
            }
        }
        turnOrderString.setText(generateTurnOrderString);
    }

    public void styleCreature(int index, String style){
        turnOrderButtons.get(index).setStyle(style);

    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/fight.fxml";
    }

    @Override
    protected String getTitle() {
        return "Fight";
    }
}
