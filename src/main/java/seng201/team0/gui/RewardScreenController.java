package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Item;
import seng201.team0.models.ItemType;
import seng201.team0.models.State;

import java.util.ArrayList;
import java.util.List;

/**
 * A class for controlling the gui of the reward screen.
 */
public class RewardScreenController extends ScreenController {
    @FXML private Label infoLabel1;
    @FXML private Label infoLabel2;
    @FXML private Label infoLabel3;
    @FXML private Label infoLabel4;
    @FXML private Label infoLabel5;
    @FXML private Label infoLabel6;
    @FXML private Label goldGainedLabel;
    @FXML private Label errorLabel;
    @FXML private Button itemReward1;
    @FXML private Button itemReward2;
    @FXML private Button inventory1;
    @FXML private Button inventory2;
    @FXML private Button inventory3;
    @FXML private Button inventory4;
    @FXML private Button inventory5;
    @FXML private Button actionButton1;
    @FXML private Button actionButton2;
    @FXML private Button actionButton3;
    private final ArrayList<Button> inventoryButtons = new ArrayList<>();
    private boolean inventoryShowingItems = true;
    private int selectedInventoryItem = -1;
    private int selectedRewardItem = 3;
    private final int rewardGold;
    private Item itemToUse;
    private final List<Item> rewardItems;
    private final String description;

    /**
     * Instantiates the RewardScreenController.
     * @param state the state of the game
     * @param rewardGold the amount of gold gained from the previous fight or event
     * @param rewardItems the items gained from the previous fight or event
     * @param description flavour text from the previous fight or event
     */
    protected RewardScreenController(State state, int rewardGold, List<Item> rewardItems, String description) {
        super(state);
        this.rewardGold = rewardGold;
        this.rewardItems = rewardItems;
        this.description = description;
    }

    /**
     * Instantiates the gui to display current gold, rewardGold, and to display inventory and reward items.
     */
    public void initialize() {
        inventoryButtons.add(inventory1);
        inventoryButtons.add(inventory2);
        inventoryButtons.add(inventory3);
        inventoryButtons.add(inventory4);
        inventoryButtons.add(inventory5);
        String positive;
        getState().gainGold(rewardGold);
        if (rewardGold > 0) { positive = "+";} else { positive = "";}
        goldGainedLabel.setText("Gold: "+getState().getGold()+" (" + positive + rewardGold +")");
        setBottomButtons();
        setItemRewardButtons();
        resetText();
    }

    /**
     * Triggers the next encounter.
     */
    @FXML public void onContinue() {
        getState().generateNextEncounter();
    }

    /**
     * Triggers equipping mode and displays relevant gui if not in use mode. Exits use mode if already in it
     * and resets gui.
     */
    @FXML public void onUse() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem == -1) {
                // No inventory Item selected
                errorLabel.setText("Select an inventory item to use");
            } else if (getState().getInventoryItem(selectedInventoryItem).type() != ItemType.POTION) {
                // Item selected is not a potion and cannot be used on adventures
                errorLabel.setText("Only potion items can be used");
            } else {
                // Item is valid, save item and set action buttons to use mode
                inventoryShowingItems = false;
                itemToUse = getState().getInventoryItem(selectedInventoryItem);
                getState().getInventory().removeObject(selectedInventoryItem);
                deselectAll();
                setBottomButtons();
                actionButton1.setText("Cancel");
                actionButton2.setText("");
                actionButton3.setText("");
                actionButton2.setDisable(true);
                actionButton3.setDisable(true);
            }
        } else {
            // Leave use mode without using the item
            inventoryShowingItems = true;
            getState().addItemToInventory(itemToUse);
            itemToUse = null;
            deselectAll();
            setBottomButtons();
            setActionButtons();
        }
    }

    /**
     * Sets action buttons to their default state.
     */
    @FXML public void setActionButtons() {
        actionButton1.setDisable(false);
        actionButton2.setDisable(false);
        actionButton3.setDisable(false);
        actionButton1.setText("Use");
        actionButton2.setText("Discard");
        actionButton3.setText("Take");
    }

    /**
     * Uses and removes potion on party adventurer at index.
     * @param index the index of the party adventurer
     */
    @FXML public void usePotion(int index) {
        getState().getAdventurer(index).usePotion(itemToUse);
        setActionButtons();
        inventoryShowingItems = true;
        setBottomButtons();
        resetText();
        deselectAll();
        deselectReward();
        errorLabel.setText("");
    }

    /**
     * Discards the selected items.
     */
    @FXML public void onDiscard() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem == -1) {
                errorLabel.setText("Select an item to discard");
            } else {
                getState().getInventory().removeObject(selectedInventoryItem);
                setBottomButtons();
                errorLabel.setText("");
                deselectAll();
            }
        } else {
            errorLabel.setText("Select an adventurer");
        }
    }

    /**
     * Moves item reward into inventory if there is space.
     */
    @FXML public void onTake() {
        if (inventoryShowingItems) {
            if (selectedRewardItem == 3) {
                errorLabel.setText("Select a reward to take");
            } else if (getState().getInventorySize() == 5) {
                errorLabel.setText("Inventory is full");
            } else {
                if (selectedRewardItem == 0) {
                    getState().addItemToInventory(rewardItems.getFirst());
                    itemReward1.setText("");
                    itemReward1.setDisable(true);
                    itemReward1.setOpacity(0.5);
                    selectedRewardItem = 3;
                } else if (selectedRewardItem == 1) {
                    getState().addItemToInventory(rewardItems.get(1));
                    itemReward2.setText("");
                    itemReward2.setDisable(true);
                    itemReward2.setOpacity(0.5);
                    selectedRewardItem = 3;
                }
                setBottomButtons();
                errorLabel.setText("");
                deselectReward();
            }
        } else {
            errorLabel.setText("Select an adventurer");
        }
    }

    /**
     * Sets bottom buttons to display inventory items or Adventurers when in use mode
     */
    @FXML public void setBottomButtons() {
        if (inventoryShowingItems) {
            // Set buttons for inventory items
            for (int i=0; i < 5; i++) {
                if (i < getState().getInventorySize()) {
                    inventoryButtons.get(i).setFont(new Font(10));
                    inventoryButtons.get(i).setDisable(false);
                    inventoryButtons.get(i).setOpacity(1);
                    inventoryButtons.get(i).setText(getState().getInventoryItem(i).name());
                } else {
                    inventoryButtons.get(i).setDisable(true);
                    inventoryButtons.get(i).setOpacity(0.5);
                    inventoryButtons.get(i).setText("");
                }
            }
        } else {
            // Set buttons for party Adventurers
            for (int i=0; i < 5; i++) {
                if (i < getState().getPartySize()) {
                    inventoryButtons.get(i).setFont(new Font(12));
                    inventoryButtons.get(i).setDisable(false);
                    inventoryButtons.get(i).setOpacity(1);
                    inventoryButtons.get(i).setText(getState().getAdventurer(i).getName());
                } else {
                    inventoryButtons.get(i).setDisable(true);
                    inventoryButtons.get(i).setOpacity(0.5);
                    inventoryButtons.get(i).setText("");
                }
            }
        }
    }

    /**
     * Sets top buttons to display item rewards.
     */
    @FXML public void setItemRewardButtons() {
        if (rewardItems.size() == 2) {
            // Both reward items exist show item reward 2
            itemReward2.setText(rewardItems.get(1).name());
            itemReward2.setDisable(false);
            itemReward2.setOpacity(1);
        } else {
            itemReward2.setText("");
            itemReward2.setDisable(true);
            itemReward2.setOpacity(0.5);
        }
        if (!rewardItems.isEmpty()) {
            // First reward item exists show item reward 1
            itemReward1.setText(rewardItems.getFirst().name());
            itemReward1.setDisable(false);
            itemReward1.setOpacity(1);
        } else {
            itemReward1.setText("");
            itemReward1.setDisable(true);
            itemReward1.setOpacity(0.5);
        }

    }

    /**
     * Calls updateRewardSelected if previously unselected and deselectReward if previously selected.
     */
    @FXML public void onItemReward1() {
        if (inventoryShowingItems) {
            if (selectedRewardItem != 0) {
                updateRewardSelected(0);
            } else {
                deselectReward();
            }
        } else {
            errorLabel.setText("Select an adventurer");
        }
    }
    @FXML public void onItemReward2() {
        if (inventoryShowingItems) {
            if (selectedRewardItem != 1) {
                updateRewardSelected(1);
            } else {
                deselectReward();
            }
        } else {
            errorLabel.setText("Select an adventurer");
        }
    }

    /**
     * Calls updateInventorySelected if previously unselected and deselectInventoryIndex if previously selected.
     */
    @FXML public void onInventory1() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem != 0) {
                updateInventorySelected(0);
            } else {
                deselectInventoryIndex(0);
            }
        } else {
            usePotion(0);
        }
    }
    @FXML public void onInventory2() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem != 1) {
                updateInventorySelected(1);
            } else {
                deselectInventoryIndex(1);
            }
        } else {
            usePotion(1);
        }
    }
    @FXML public void onInventory3() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem != 2) {
                updateInventorySelected(2);
            } else {
                deselectInventoryIndex(2);
            }
        } else {
            usePotion(2);
        }
    }
    @FXML public void onInventory4() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem != 3) {
                updateInventorySelected(3);
            } else {
                deselectInventoryIndex(3);
            }
        } else {
            usePotion(3);
        }
    }
    @FXML public void onInventory5() {
        if (inventoryShowingItems) {
            if (selectedInventoryItem != 4) {
                updateInventorySelected(4);
            } else {
                deselectInventoryIndex(4);
            }
        } else {
            usePotion(4);
        }
    }

    /**
     * Updates selectedInventroyItem to index, deselecting all other buttons.
     * @param index the index of the selected inventory button
     */
    @FXML public void updateInventorySelected(int index) {
        deselectReward();
        for (int i = 0; i < 5; i++) {
            selectedInventoryItem = index;
            inventoryButtons.get(i).setUnderline(index == i);
        }
    }

    /**
     * Updates selectedRewardItem to index, deselecting all other buttons.
     * @param index the index of the selected reward button
     */
    @FXML public void updateRewardSelected(int index) {
        deselectAll();
        selectedRewardItem = index;
        itemReward1.setUnderline(index == 0);
        itemReward2.setUnderline(index == 1);
    }

    /**
     * deselects inventory button at index.
     * @param index the index of the inventory button
     */
    @FXML public void deselectInventoryIndex(int index) {
        selectedInventoryItem = -1;
        inventoryButtons.get(index).setUnderline(false);
    }

    /**
     * deselects all reward buttons.
     */
    @FXML public void deselectReward() {
        selectedRewardItem = 3;
        itemReward1.setUnderline(false);
        itemReward2.setUnderline(false);
    }

    /**
     * deselects all inventory button.
     */
    @FXML public void deselectAll() {
        for (int i = 0; i < 5; i++) {
            deselectInventoryIndex(i);
        }
    }

    /**
     * resets all informational labels to display the flavour text description.
     */
    @FXML public void resetText() {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setFont(new Font(10));
        infoLabel3.setText(description);
        infoLabel4.setText("");
        infoLabel5.setText("");
        infoLabel6.setText("");
    }

    /**
     * Calls onHover with relevant inventory item if not in equipping mode and calls onHoverAdventurer with relevant
     * item if in equipping mode.
     */
    @FXML public void onInventoryHover1() {
        if (inventoryShowingItems) {
            onHover(getState().getInventoryItem(0));
        } else {
            onHoverAdventurer(getState().getAdventurer(0));
        }
    }
    @FXML public void onInventoryHover2() {
        if (inventoryShowingItems) {
            onHover(getState().getInventoryItem(1));
        } else {
            onHoverAdventurer(getState().getAdventurer(1));
        }
    }
    @FXML public void onInventoryHover3() {
        if (inventoryShowingItems) {
            onHover(getState().getInventoryItem(2));
        } else {
            onHoverAdventurer(getState().getAdventurer(2));
        }
    }
    @FXML public void onInventoryHover4() {
        if (inventoryShowingItems) {
            onHover(getState().getInventoryItem(3));
        } else  {
            onHoverAdventurer(getState().getAdventurer(3));
        }
    }
    @FXML public void onInventoryHover5() {
        if (inventoryShowingItems) {
            onHover(getState().getInventoryItem(4));
        } else {
            onHoverAdventurer(getState().getAdventurer(4));
        }
    }

    /**
     * Call onHover with relevant reward item.
     */
    @FXML public void onRewardHover1() {onHover(rewardItems.getFirst());}
    @FXML public void onRewardHover2() {onHover(rewardItems.get(1));}

    /**
     * Displays information about the supplied item on info labels.
     * @param item the item being displayed
     */
    @FXML public void onHover(Item item) {
        infoLabel1.setText("Max Health: " + item.maxHealth());
        infoLabel2.setText("Damage: " + item.damage());
        infoLabel3.setText("Perception: " + item.perception());
        infoLabel3.setFont(new Font(12));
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
                infoLabel6.setText(getDamageType(item));
        }
    }

    /**
     * Returns a String of the damageType of a weapon for display in gui
     * @param item the Item to be formatted
     * @return A String describing the damageType of the item
     */
    public String getDamageType(Item item) {
        return switch (item.damageType()) {
            case SINGLE -> "Damage Type: Single";
            case SPLASH_3 -> "Damage Type: Minor Splash";
            case SPLASH_5 -> "Damage Type: Splash";
            case SPLASH_ALL -> "Damage Type: Major Splash";
        };
    }
    /**
     * Displays information about the supplied adventurer on info labels.
     * @param adventurer the adventurer being displayed
     */
    @FXML public void onHoverAdventurer(Adventurer adventurer) {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setFont(new Font(12));
        infoLabel3.setText("Current Health: " + adventurer.getCurrentHealth());
        infoLabel4.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel5.setText("Damage:  " + adventurer.getDamage());
        infoLabel6.setText("");
    }

    /**
     * Launches game over screen in a win state if finishing the expedition puts the player at the maximum expedition.
     * Otherwise, launches guild screen.
     */
    @FXML
    public void onEndAdventure() {
        getState().incrementExpeditionNumber();
        if (getState().getExpeditionNumber() == getState().getMaxExpeditions()) {
            getState().startGameOverScreen(true, false);
        } else {
            getState().onAdventureEnd();
        }
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/rewardScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Reward Screen";
    }


}
