package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import seng201.team0.models.*;
import seng201.team0.services.GuildService;

import java.util.ArrayList;
import java.util.Objects;

/**
 * A class for controlling the gui of the guild screen.
 */
public class GuildScreenController extends ScreenController {
    @FXML private Label guildNameLabel;
    @FXML private Label goldLabel;
    @FXML private Label expeditionLabel;
    @FXML private Label topButtonsLabel;
    @FXML private Button topButton1;
    @FXML private Button topButton2;
    @FXML private Button topButton3;
    @FXML private Button topButton4;
    @FXML private Button topButton5;
    @FXML private Label bottomButtonsLabel;
    @FXML private Button bottomButton1;
    @FXML private Button bottomButton2;
    @FXML private Button bottomButton3;
    @FXML private Button bottomButton4;
    @FXML private Button bottomButton5;
    @FXML private Button actionButton1;
    @FXML private Button actionButton2;
    @FXML private Button actionButton3;
    @FXML private Button storageScrollLeft;
    @FXML private Button storageScrollRight;
    @FXML private Label errorLabel;
    @FXML private Label infoLabel1;
    @FXML private Label infoLabel2;
    @FXML private Label infoLabel3;
    @FXML private Label infoLabel4;
    @FXML private Label infoLabel5;
    @FXML private Label infoLabel6;
    @FXML private Label infoLabel7;
    @FXML private Label infoLabel8;
    private final ArrayList<Button> topButtons = new ArrayList<>();
    private final ArrayList<Button> bottomButtons = new ArrayList<>();

    private final GuildService guildService;
    private String guildPage = "";
    private final Guild guild;
    private int storagePage = 1;
    private int selectedTopIndex=-1;
    private int selectedBottomIndex=-1;
    private boolean notEquipping = true;
    private Item equippingItem;


    protected GuildScreenController(State state) {
        super(state);
        this.guild = state.getGuild();
        guildService = new GuildService(state, guild);
    }

    /**
     * Sets the starting state of the guild screen, which is to display guild name, gold, expedition number, max
     * expeditions and adds topButtons and bottomButtons to their respective lists.
     */
    @FXML
    public void initialize() {
        guildNameLabel.setText(getState().getGuildName());
        goldLabel.setText("Gold: " + getState().getGold());
        expeditionLabel.setText(getState().getExpeditionNumber()+"/"+getState().getMaxExpeditions());
        topButtons.add(topButton1);
        topButtons.add(topButton2);
        topButtons.add(topButton3);
        topButtons.add(topButton4);
        topButtons.add(topButton5);
        bottomButtons.add(bottomButton1);
        bottomButtons.add(bottomButton2);
        bottomButtons.add(bottomButton3);
        bottomButtons.add(bottomButton4);
        bottomButtons.add(bottomButton5);
        swapToAdventurers();
    }

    /**
     * Changes the gui to reflect the market page of guild.
     */
    @FXML public void swapToMarket() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Market";
            topButtonsLabel.setText("Adventurers for hire:");
            bottomButtonsLabel.setText("Items for sale:");
            actionButton1.setText("Purchase");
            actionButton2.setText("");
            actionButton3.setText("");
            actionButton2.setDisable(true);
            actionButton2.setOpacity(0.5);
            actionButton3.setDisable(true);
            actionButton3.setOpacity(0.5);
            storageScrollLeft.setVisible(false);
            storageScrollRight.setVisible(false);
            setButtonsMarket();
        }
    }

    /**
     * Changes the gui to reflect the adventurer page of the guild
     */
    @FXML public void swapToAdventurers() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Adventurers";
            topButtonsLabel.setText("Party:");
            bottomButtonsLabel.setText("Reserve Adventurers:");
            actionButton1.setText("Swap");
            actionButton2.setText("Retire");
            actionButton3.setText("Unequip");
            actionButton2.setDisable(false);
            actionButton2.setOpacity(1);
            actionButton3.setDisable(false);
            actionButton3.setOpacity(1);
            storageScrollLeft.setVisible(false);
            storageScrollRight.setVisible(false);
            setButtonsAdventurers();
        }
    }

    /**
     * Changes the gui to reflect the items page of the guild
     */
    @FXML public void swapToItems() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Items";
            topButtonsLabel.setText("Storage:");
            bottomButtonsLabel.setText("Inventory:");
            actionButton1.setText("Swap");
            actionButton2.setText("Use/Equip");
            actionButton3.setText("Sell (5 Coins)");
            actionButton2.setDisable(false);
            actionButton2.setOpacity(1);
            actionButton3.setDisable(false);
            actionButton3.setOpacity(1);
            storagePage = 1;
            storageScrollLeft.setVisible(true);
            storageScrollRight.setVisible(true);
            setStorageScroll();
            setButtonsItems();
        }
    }

    /**
     * Hides the storageScrollLeft button if the player is on the first page of storage, shows otherwise. Hides the
     * storageScrollRight button if the player is on the last page of the storage, shows otherwise.
     */
    @FXML public void setStorageScroll() {
        if (storagePage == 1) {
            storageScrollLeft.setDisable(true);
            storageScrollLeft.setOpacity(0.5);
        } else {
            storageScrollLeft.setDisable(false);
            storageScrollLeft.setOpacity(1);
        }
        if (guild.getStorageSize() - (5*storagePage) <= 0) {
            storageScrollRight.setDisable(true);
            storageScrollRight.setOpacity(0.5);
        } else {
            storageScrollRight.setDisable(false);
            storageScrollRight.setOpacity(1);
        }
    }

    /**
     * Sets the topButtons to display storage items and the bottomButtons to display inventoryItems
     */
    @FXML public void setButtonsItems() {
        // Set top buttons to storage items
        for (int i = 0; i < 5; i++) {
            if (i < (guild.getStorageSize()-((storagePage-1)*5))) {
                // Storage item exists
                topButtons.get(i).setFont(new Font(10));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(guild.getStorageItem(i+(storagePage-1)*5).name());
            } else {
                // Storage item does not exist
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
        }
        // Set bottom buttons to inventory items
        for (int i=0; i < 5; i++) {
            if (i < getState().getInventorySize()) {
                // Inventory item exists
                bottomButtons.get(i).setFont(new Font(10));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(getState().getInventoryItem(i).name());
            } else {
                // Inventory item does not exist
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    /**
     * Sets the topButtons to display adventurers for hire and sets the bottomButtons to display the shop items
     */
    @FXML public void setButtonsMarket() {
        // Set top buttons to display available adventurers
        for (int i=0; i < 5; i++) {
            if (guild.getAvailableAdventurersSize() > i) {
                // Available adventurer exists
                topButtons.get(i).setFont(new Font(12));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(guild.getAvailableAdventurer(i).getName());
            } else {
                // Available adventurer does not exist
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
        }
        // Set bottom buttons for available shop items
        for (int i=0; i < 5; i++) {
            if (guild.getShopItemsSize() > i) {
                // Shop items exist
                bottomButtons.get(i).setFont(new Font(10));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(guild.getShopItem(i).name());
            } else {
                // Shop items does not exist
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    /**
     * Sets the topButtons to display party adventurers and sets bottomButtons to display reserve adventurers
     */
    @FXML public void setButtonsAdventurers() {
        for (int i=0; i < 5; i++) {
            // Set top buttons to display party adventurers
            if (i < getState().getPartySize()) {
                // Party adventurer exists
                topButtons.get(i).setFont(new Font(12));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(getState().getAdventurer(i).getName());
            } else {
                // Party adventurer does not exist
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
            // Set bottom buttons to display reserve adventurers
            if (i < guild.getReserveSize()) {
                // Reserve adventurer exists
                bottomButtons.get(i).setFont(new Font(12));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(guild.getReserveAdventurer(i).getName());
            } else {
                // Reserve adventurer does not exist
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    /**
     * Resets all info labels to be blank
     */
    @FXML public void resetText() {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setText("");
        infoLabel4.setText("");
        infoLabel5.setText("");
        infoLabel6.setText("");
        infoLabel7.setText("");
        infoLabel8.setText("");
    }

    /**
     * Triggers purchaseInMarket method if the user is on the market page. Triggers swapAdventurers method if the user
     * is on the adventurers page. Triggers swapItems method if the user is on the items page.
     */
    @FXML public void onAction1() {
        if (allowedToChange()) {
            if (Objects.equals(guildPage, "Market")) {
                purchaseInMarket();
            } else if (Objects.equals(guildPage, "Adventurers")) {
                swapAdventurers();
            } else if (Objects.equals(guildPage, "Items")) {
                swapItems();
            }
        }
    }

    /**
     * Triggers purchaseInMarket method in GuildService, displays the error message if the method was unsuccessful
     */
    @FXML public void purchaseInMarket() {
        GuildActionResult result = guildService.purchaseInMarket(selectedTopIndex, selectedBottomIndex);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            deselectAll();
            setButtonsMarket();
            goldLabel.setText("Gold: " + getState().getGold());
        }
    }

    /**
     * Triggers swapAdventurers method in GuildService, displays the error message if the method was unsuccessful
     */
    @FXML public void swapAdventurers() {
        GuildActionResult result = guildService.swapAdventurers(selectedTopIndex, selectedBottomIndex);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            deselectAll();
            setButtonsAdventurers();
        }
    }

    /**
     * Triggers swapItems method in GuildService, displays the error message if the method was unsuccessful
     */
    @FXML public void swapItems() {
        GuildActionResult result = guildService.swapItems(selectedTopIndex, selectedBottomIndex, storagePage);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            setStorageScroll();
            deselectAll();
            setButtonsItems();
        }
    }

    /**
     * Triggers retireAdventurer method if the user is on the adventurers page. Triggers equipItem method if the user is on
     * the items page.
     */
    @FXML public void onAction2() {
        if (allowedToChange()) {
            if (Objects.equals(guildPage, "Adventurers")) {
                retireAdventurer();
            } else if (Objects.equals(guildPage, "Items")) {
                equipItem();
            }
        }
    }

    /**
     * Triggers retireAdventurer method in GuildService, displays the error message if the method was unsuccessful
     */
    @FXML public void retireAdventurer() {
        GuildActionResult result = guildService.retireAdventurer(selectedTopIndex, selectedBottomIndex);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            deselectAll();
            setButtonsAdventurers();
        }
    }

    /**
     * Triggers purchaseInMarket method in GuildService, displays the error message if the method was unsuccessful and
     * triggers equip mode if it was successful
     */
    @FXML public void equipItem() {
        GuildActionResult result = guildService.equipItem(selectedTopIndex, selectedBottomIndex, storagePage);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            equippingItem = result.item();
            swapToAdventurers();
            notEquipping = false;
            deselectAll();
        }
    }

    /**
     * Triggers unequipAdventurer method if the user is on the adventurers page.
     */
    @FXML public void onAction3() {
        if (allowedToChange() && Objects.equals(guildPage, "Adventurers")) {
            unequipAdventurer();
        } else if (allowedToChange() && Objects.equals(guildPage, "Items")) {
            sellItem();
        }
    }

    /**
     * Triggers unequipAdventurer method in GuildService, displays the error message if the method was unsuccessful
     */
    @FXML public void unequipAdventurer() {
        GuildActionResult result = guildService.unequipAdventurer(selectedTopIndex, selectedBottomIndex);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            deselectAll();
            resetText();
            setButtonsAdventurers();
        }
    }

    /**
     * Calls sellItem method in GuildService, displaying the error message if the method was unsuccessful
     */
    @FXML public void sellItem() {
        GuildActionResult result = guildService.sellItem(selectedTopIndex, selectedBottomIndex, storagePage);
        errorLabel.setText(result.errorMessage());
        if (result.success()) {
            deselectAll();
            resetText();
            setButtonsItems();
            goldLabel.setText("Gold: " + getState().getGold());
        }
    }

    /**
     * Calls updateSelected with relevant information if button was previous unselected and calls deselectIndex with
     * relevant information otherwise.
     */
    @FXML public void onTopButton1() {
        if (selectedTopIndex != 0) {
            updateSelected(true, 0);
        } else {
            deselectIndex(true, 0);
        }
    }

    @FXML public void onTopButton2() {
        if (selectedTopIndex != 1) {
            updateSelected(true, 1);
        } else {
            deselectIndex(true, 1);
        }
    }

    @FXML public void onTopButton3() {
        if (selectedTopIndex != 2) {
            updateSelected(true, 2);
        } else {
            deselectIndex(true, 2);
        }
    }

    @FXML public void onTopButton4() {
        if (selectedTopIndex != 3) {
            updateSelected(true, 3);
        } else {
            deselectIndex(true, 3);
        }
    }

    @FXML public void onTopButton5() {
        if (selectedTopIndex != 4) {
            updateSelected(true, 4);
        } else {
            deselectIndex(true, 4);
        }
    }

    @FXML public void onBottomButton1() {
        if (selectedBottomIndex != 0) {
            updateSelected(false, 0);
        } else {
            deselectIndex(false, 0);
        }
    }

    @FXML public void onBottomButton2() {
        if (selectedBottomIndex != 1) {
            updateSelected(false, 1);
        } else {
            deselectIndex(false, 1);
        }
    }

    @FXML public void onBottomButton3() {
        if (selectedBottomIndex != 2) {
            updateSelected(false, 2);
        } else {
            deselectIndex(false, 2);
        }
    }

    @FXML public void onBottomButton4() {
        if (selectedBottomIndex != 3) {
            updateSelected(false, 3);
        } else {
            deselectIndex(false, 3);
        }
    }

    @FXML public void onBottomButton5() {
        if (selectedBottomIndex != 4) {
            updateSelected(false, 4);
        } else {
            deselectIndex(false, 4);
        }
    }

    /**
     * Updates which button is selected, deselecting others on the same section. calls equipToAdventurer if in
     * equipping mode
     * @param top A boolean that is true if the button is it the top section and false if the button is in the bottom
     *            section
     * @param index the index of the button in either topButtons or bottomButtons
     */
    @FXML public void updateSelected(boolean top, int index) {
        if (notEquipping) {
            for (int i = 0; i < 5; i++) {
                if (top) {
                    selectedTopIndex = index;
                    topButtons.get(i).setUnderline(index == i);
                }
                if (!top) {
                    selectedBottomIndex = index;
                    bottomButtons.get(i).setUnderline(index == i);
                }
            }
        } else {
            notEquipping = true;
            selectedTopIndex = -1;
            selectedBottomIndex = -1;
            equipToAdventurer(top, index);
        }
    }

    /**
     * equips equippingItem to selected adventurer
     * @param top a boolean whether the selected adventurer is in the topButtons
     * @param index the index of the selected adventurer in either topButtons or bottomButtons
     */
    @FXML public void equipToAdventurer(boolean top, int index) {
        Adventurer adventurer;
        if (top) {
            adventurer = getState().getAdventurer(index);
        } else {
            adventurer = guild.getReserveAdventurer(index);
        }
        guildService.equipToAdventurer(adventurer, equippingItem);
        equippingItem = null;
        swapToAdventurers();
        onHoverAdventurers(adventurer);
        deselectAll();
    }

    /**
     * deselects a certain button
     * @param top true if the button is in topButtons, false if the button is in bottomButtons
     * @param index the index of the button in topButtons or bottomButtons
     */
    @FXML public void deselectIndex(boolean top, int index) {
        if (top) {
            selectedTopIndex = -1;
            topButtons.get(index).setUnderline(false);
        } else {
            selectedBottomIndex = -1;
            bottomButtons.get(index).setUnderline(false);
        }
    }

    /**
     * Deselects every button
     */
    @FXML public void deselectAll() {
        selectedTopIndex = -1;
        selectedBottomIndex = -1;
        for (Button button : topButtons) {
            button.setUnderline(false);
        }
        for (Button button : bottomButtons) {
            button.setUnderline(false);
        }
    }

    /**
     * Scrolls through storage on items page to the left.
     */
    @FXML public void onStorageLeft() {
        storagePage = storagePage - 1;
        setStorageScroll();
        setButtonsItems();
        deselectAll();
    }

    /**
     * Scrolls through storage on items page to the right.
     */
    @FXML public void onStorageRight() {
        storagePage = storagePage + 1;
        setStorageScroll();
        setButtonsItems();
        deselectAll();
    }

    /**
     * Calls onHover with relevant information about the button being hovered on.
     */
    @FXML public void onTopHover1() { onHover(true, 0); }
    @FXML public void onTopHover2() { onHover(true, 1); }
    @FXML public void onTopHover3() { onHover(true, 2); }
    @FXML public void onTopHover4() { onHover(true, 3); }
    @FXML public void onTopHover5() { onHover(true, 4); }
    @FXML public void onBottomHover1() { onHover(false, 0); }
    @FXML public void onBottomHover2() { onHover(false, 1); }
    @FXML public void onBottomHover3() { onHover(false, 2); }
    @FXML public void onBottomHover4() { onHover(false, 3); }
    @FXML public void onBottomHover5() { onHover(false, 4); }

    /**
     * Calls one of the other onHover functions depending on what guildPage is and what button is being hovered.
     * @param top a boolean that is true if the button is in topButtons and false if the button is in bottomButtons
     * @param i the index of the button in topButtons or bottomButtons
     */
    public void onHover(boolean top, int i) {
        resetText();
        switch (guildPage) {
            case "Adventurers" -> {
                if (top && i < getState().getPartySize()) {
                    onHoverAdventurers(getState().getAdventurer(i));
                } else if (!top && i < guild.getReserveSize()) {
                    onHoverAdventurers(guild.getReserveAdventurer(i));
                }
            }
            case "Market" -> {
                if (top && i < guild.getAvailableAdventurersSize()) {
                    onHoverMarketAdventurers(guild.getAvailableAdventurer(i));
                } else if (!top && i < guild.getShopItemsSize()) {
                    onHoverMarketItems(guild.getShopItem(i));
                }
            }
            case "Items" -> {
                int storageIndex = ((storagePage - 1) * 5) + i;
                if (top && storageIndex < guild.getStorageSize()) {
                    onHoverItems(guild.getStorageItem(storageIndex));
                } else if (!top && i < getState().getInventorySize()) {
                    onHoverItems(getState().getInventoryItem(i));
                }
            }
        }
    }

    /**
     * Formats information labels for displaying information about items in storage and inventory.
     * @param item the item at the button that is being hovered
     */
    @FXML public void onHoverItems(Item item) {
        onHoverMarketItems(item);
        infoLabel8.setText("");
        switch (item.type()) {
            case ARMOUR, ENCHANTMENT:
                infoLabel7.setText("");
                break;
            case WEAPON:
                switch (item.damageType()) {
                    case SINGLE: infoLabel7.setText("Damage Type: Single"); break;
                    case SPLASH_3: infoLabel7.setText("Damage Type: Minor Splash"); break;
                    case SPLASH_5: infoLabel7.setText("Damage Type: Splash"); break;
                    case SPLASH_ALL: infoLabel7.setText("Damage Type: Major Splash"); break;
                }
                break;
            case POTION:
                infoLabel6.setText("Type: Potion");
                break;
        }

    }

    /**
     * Formats information labels for displaying information about adventurers in party and reserves
     * @param adventurer the adventurer at the button that is being hovered
     */
    @FXML public void onHoverAdventurers(Adventurer adventurer) {
        infoLabel1.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel2.setText("Damage: " + adventurer.getDamage());
        infoLabel3.setText("Perception: " + adventurer.getPerception());
        infoLabel4.setText("Taunt: " + adventurer.getTaunt());
        infoLabel5.setText("Pay: " + adventurer.getPay());
        infoLabel6.setText("Enchantment: " + guildService.itemToString(adventurer.getEnchantment()));
        infoLabel7.setText("Armour: " + guildService.itemToString(adventurer.getArmour()));
        infoLabel8.setText("Weapon: " + guildService.itemToString(adventurer.getWeapon()));
    }

    /**
     * Formats information labels for displaying information about adventurers in the market
     * @param adventurer the adventurer at the button that is being hovered
     */
    @FXML public void onHoverMarketAdventurers(Adventurer adventurer) {
        infoLabel1.setText("");
        infoLabel2.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel3.setText("Damage: " + adventurer.getDamage());
        infoLabel4.setText("Perception: " + adventurer.getPerception());
        infoLabel5.setText("Taunt: " + adventurer.getTaunt());
        infoLabel6.setText("Pay: " + adventurer.getPay());
        infoLabel7.setText("Hiring cost: " + adventurer.getCost());
        infoLabel8.setText("");
    }

    /**
     * Formats information labels for displaying information about items in the market
     * @param item the item at the button that is being hovered
     */
    @FXML public void onHoverMarketItems(Item item) {
        infoLabel1.setText("");
        infoLabel2.setText("Max Health: " + item.maxHealth());
        infoLabel3.setText("Damage: " + item.damage());
        infoLabel4.setText("Perception: " + item.perception());
        infoLabel5.setText("Taunt: " + item.taunt());
        infoLabel6.setText("Type: " + item.type());
        infoLabel7.setText("Price: " + item.cost());
        infoLabel8.setText("");
        switch (item.type()) {
            case WEAPON:
                infoLabel6.setText("Type: Weapon");
                switch (item.damageType()) {
                    case SINGLE: infoLabel7.setText("Damage Type: Single"); infoLabel8.setText("Price: " + item.cost()); break;
                    case SPLASH_3: infoLabel7.setText("Damage Type: Minor Splash"); infoLabel8.setText("Price: " + item.cost()); break;
                    case SPLASH_5: infoLabel7.setText("Damage Type: Splash"); infoLabel8.setText("Price: " + item.cost()); break;
                    case SPLASH_ALL: infoLabel7.setText("Damage Type: Major Splash"); infoLabel8.setText("Price: " + item.cost()); break;
                }
                break;
            case ARMOUR:
                infoLabel6.setText("Type: Armor");
                break;
            case ENCHANTMENT:
                infoLabel6.setText("Type: Enchantment");
                break;
            case POTION:
                infoLabel1.setText("");
                infoLabel2.setText("");
                infoLabel3.setText("Damage Increase: " + item.damage());
                infoLabel4.setText("Max Health Increase: " + item.maxHealth());
                infoLabel5.setText("Healing: " + item.currentHealth());
                infoLabel6.setText("Price: " + item.cost());
                infoLabel7.setText("");
                infoLabel8.setText("");
                break;
        }

    }

    /**
     * Checks if the user is currently in the process of equipping an item to an adventurer and returns an error message
     * if they are
     * @return true if the user is in equipping mode, false otherwise
     */
    public boolean allowedToChange() {
        if (!notEquipping) {
            errorLabel.setText("Select an adventurer to equip the item to");
        }
        return notEquipping;
    }

    /**
     * Triggers game over if there is no way to afford a new expedition
     * @return returns true if the player has enough gold to afford an expedition with the current party, and false if
     * they cannot
     */
    public boolean canPayAdventurers() {
        GuildActionResult result = guildService.canPayAdventurers();
        if (result.errorMessage() != null) {
            errorLabel.setText(result.errorMessage());
            return result.success();
        } else {
            getState().startGameOverScreen(false, true);
            return false;
        }
    }

    /**
     * Begins expedition if user is not currently equipping an item and can afford to pay their adventurers
     */
    @FXML public void onBeginExpedition() {
        if (allowedToChange() && canPayAdventurers()) {
            getState().onAdventureBegin();
        }
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/guild.fxml";
    }

    @Override
    protected String getTitle() {
        return "Guild Screen";
    }
}
