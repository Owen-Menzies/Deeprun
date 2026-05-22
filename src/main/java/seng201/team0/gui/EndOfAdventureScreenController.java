package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Item;
import seng201.team0.models.State;
import seng201.team0.services.EndOfAdventureService;

import java.util.ArrayList;

/**
 * A class for controlling the gui of the end of adventure screen.
 */
public class EndOfAdventureScreenController extends ScreenController {

    @FXML private Label infoLabel1;
    @FXML private Label infoLabel2;
    @FXML private Label infoLabel3;
    @FXML private Label infoLabel4;
    @FXML private Label infoLabel5;
    @FXML private Label infoLabel6;
    @FXML private Label scoreLabel;
    @FXML private Label goldLabel;
    @FXML private Label adventureLabel;
    @FXML private Button partyButton1;
    @FXML private Button partyButton2;
    @FXML private Button partyButton3;
    @FXML private Button partyButton4;
    @FXML private Button partyButton5;
    @FXML private Button inventoryButton1;
    @FXML private Button inventoryButton2;
    @FXML private Button inventoryButton3;
    @FXML private Button inventoryButton4;
    @FXML private Button inventoryButton5;
    private final ArrayList<Button> partyButtons = new ArrayList<>();
    private final ArrayList<Button> inventoryButtons = new ArrayList<>();


    /**
     * Instantiates the EndOfAdventureScreenController.
     * @param state the state of the game.
     */
    protected EndOfAdventureScreenController(State state) {
        super(state);
    }

    /**
     * Initializes gui to display current expedition, max expeditions, gold, points, score, party, and inventory.
     */
    @FXML
    public void initialize() {
        adventureLabel.setText("End of adventure "+ getState().getExpeditionNumber() + "/" + getState().getMaxExpeditions());
        goldLabel.setText("Gold: " + getState().getGold());
        int points = getState().getAdventureService().getPoints();
        scoreLabel.setText("Score: " + points);
        getState().addPoints(points);
        partyButtons.add(partyButton1);
        partyButtons.add(partyButton2);
        partyButtons.add(partyButton3);
        partyButtons.add(partyButton4);
        partyButtons.add(partyButton5);
        inventoryButtons.add(inventoryButton1);
        inventoryButtons.add(inventoryButton2);
        inventoryButtons.add(inventoryButton3);
        inventoryButtons.add(inventoryButton4);
        inventoryButtons.add(inventoryButton5);
        resetText();
        infoLabel3.setText(new EndOfAdventureService(getState()).getMessage());
        setButtons();
    }


    /**
     * Sets the buttons to display party and inventory.
     */
    public void setButtons() {
        for (int i = 0; i < 5; i++) {
            if (i < getState().getPartySize()) {
                partyButtons.get(i).setText(getState().getAdventurer(i).getName());
                partyButtons.get(i).setDisable(false);
                partyButtons.get(i).setOpacity(1);
            } else {
                partyButtons.get(i).setText("");
                partyButtons.get(i).setDisable(true);
                partyButtons.get(i).setOpacity(0.5);
            }
            if (i < getState().getInventorySize()) {
                inventoryButtons.get(i).setText(getState().getInventoryItem(i).name());
                inventoryButtons.get(i).setDisable(false);
                inventoryButtons.get(i).setOpacity(1);
            } else {
                inventoryButtons.get(i).setText("");
                inventoryButtons.get(i).setDisable(true);
                inventoryButtons.get(i).setOpacity(0.5);
            }
        }
    }


    /**
     * Calls onHoverInventory with the item at the index of the hovered button.
     */
    @FXML public void onHoverInventory1() {onHoverInventory(getState().getInventoryItem(0));}
    @FXML public void onHoverInventory2() {onHoverInventory(getState().getInventoryItem(1));}
    @FXML public void onHoverInventory3() {onHoverInventory(getState().getInventoryItem(2));}
    @FXML public void onHoverInventory4() {onHoverInventory(getState().getInventoryItem(3));}
    @FXML public void onHoverInventory5() {onHoverInventory(getState().getInventoryItem(4));}

    /**
     * Changes gui to display information about the item.
     * @param item the item being displayed
     */
    public void onHoverInventory(Item item) {
        infoLabel1.setText("Max Health: " + item.maxHealth());
        infoLabel2.setText("Damage: " + item.damage());
        infoLabel3.setText("Perception: " + item.perception());
        infoLabel4.setText("Taunt: " + item.taunt());
        infoLabel5.setText("Type: " + item.type());
        infoLabel6.setText("");
        switch (item.type()) {
            case POTION:
                infoLabel1.setText("");
                infoLabel2.setText("Damage Increase: " + item.damage());
                infoLabel3.setText("Max Health Increase: " + item.maxHealth());
                infoLabel4.setText("Healing: " + item.currentHealth());
                infoLabel5.setText("");
                infoLabel6.setText("");
                break;
            case ENCHANTMENT:
                infoLabel5.setText("Type: Enchantment");
                break;
            case ARMOUR:
                infoLabel5.setText("Type: Armour");
                break;
            case WEAPON:
                infoLabel5.setText("Type: Weapon");
                infoLabel6.setText("Damage Type: " + item.damageType());
        }
    }

    /**
     * Calls onHoverParty with the adventurer at the index of the hovered button.
     */
    @FXML public void onHoverParty1() {onHoverParty(getState().getAdventurer(0));}
    @FXML public void onHoverParty2() {onHoverParty(getState().getAdventurer(1));}
    @FXML public void onHoverParty3() {onHoverParty(getState().getAdventurer(2));}
    @FXML public void onHoverParty4() {onHoverParty(getState().getAdventurer(3));}
    @FXML public void onHoverParty5() {onHoverParty(getState().getAdventurer(4));}

    /**
     * Changes gui to display information about the supplied adventurer.
     * @param adventurer the adventurer being displayed
     */
    public void onHoverParty(Adventurer adventurer) {
        infoLabel1.setText("");
        infoLabel5.setText("");
        infoLabel2.setText("Current Health: " + adventurer.getCurrentHealth());
        infoLabel3.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel4.setText("Damage:  " + adventurer.getDamage());
        infoLabel6.setText("");
    }

    /**
     * Resets the gui to blank.
     */
    @FXML public void resetText() {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setText("");
        infoLabel4.setText("");
        infoLabel5.setText("");
        infoLabel6.setText("");
    }

    /**
     * Launches guild screen.
     */
    @FXML public void onContinue() {
        getState().startGuildScreen();
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/endOfAdventure.fxml";
    }

    @Override
    protected String getTitle() {
        return "End Of Adventure";
    }

}
