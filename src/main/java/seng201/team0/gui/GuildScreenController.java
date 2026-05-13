package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.Random;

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
    @FXML private Button inventoryScrollLeft;
    @FXML private Button inventoryScrollRight;
    @FXML private Label errorLabel;
    @FXML private Label infoLabel1;
    @FXML private Label infoLabel2;
    @FXML private Label infoLabel3;
    @FXML private Label infoLabel4;
    @FXML private Label infoLabel5;
    @FXML private Label infoLabel6;
    @FXML private Label infoLabel7;
    @FXML private Label infoLabel8;
    private ArrayList<Button> topButtons = new ArrayList<>();
    private ArrayList<Button> bottomButtons = new ArrayList<>();

    private String guildPage = "";
    private Guild guild;
    private int inventoryPage = 1;
    private int selectedTopIndex=6;
    private int selectedBottomIndex=6;


    protected GuildScreenController(State state) {
        super(state);
        this.guild = state.getGuild();
        guild.initializeMarket();
    }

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

    @FXML void swapToMarket() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Market";
            topButtonsLabel.setText("Adventurers for hire:");
            bottomButtonsLabel.setText("Items for sale:");
            actionButton1.setText("Purchase");
            actionButton2.setText("");
            actionButton2.setDisable(true);
            actionButton2.setOpacity(0.5);
            inventoryScrollLeft.setVisible(false);
            inventoryScrollRight.setVisible(false);
            setButtonsMarket();
        }
    }

    @FXML void swapToAdventurers() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Adventurers";
            topButtonsLabel.setText("Party:");
            bottomButtonsLabel.setText("Reserve Adventurers:");
            actionButton1.setText("Swap");
            actionButton2.setText("Retire");
            actionButton2.setDisable(false);
            actionButton2.setOpacity(1);
            inventoryScrollLeft.setVisible(false);
            inventoryScrollRight.setVisible(false);
            setButtonsAdventurers();
        }
    }

    @FXML void swapToItems() {
        if (allowedToChange()) {
            deselectAll();
            errorLabel.setText("");
            resetText();
            guildPage = "Items";
            topButtonsLabel.setText("Storage:");
            bottomButtonsLabel.setText("Inventory:");
            actionButton1.setText("Swap");
            actionButton2.setText("Use/Equip");
            actionButton2.setDisable(false);
            actionButton2.setOpacity(1);
            inventoryPage = 1;
            inventoryScrollLeft.setVisible(true);
            inventoryScrollRight.setVisible(true);
            setInventoryScroll();
            setButtonsItems();
        }
    }

    @FXML void setInventoryScroll() {
        if (inventoryPage == 1) {
            inventoryScrollLeft.setDisable(true);
            inventoryScrollLeft.setOpacity(0.5);
        } else {
            inventoryScrollLeft.setDisable(false);
            inventoryScrollLeft.setOpacity(1);
        }
        if (guild.getStorageSize() - (5*inventoryPage) <= 0) {
            inventoryScrollRight.setDisable(true);
            inventoryScrollRight.setOpacity(0.5);
        } else {
            inventoryScrollRight.setDisable(false);
            inventoryScrollRight.setOpacity(1);
        }
    }

    @FXML void setButtonsItems() {
        for (int i = 0; i < 5; i++) {
            if (i < (guild.getStorageSize()-((inventoryPage-1)*5))) {
                topButtons.get(i).setFont(new Font(10));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(guild.getStorageItem(i+(inventoryPage-1)*5).name());
            } else {
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
        }
        for (int i=0; i < 5; i++) {
            if (i < getState().getInventorySize()) {
                bottomButtons.get(i).setFont(new Font(10));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(getState().getInventoryItem(i).name());
            } else {
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    @FXML void setButtonsMarket() {
        for (int i=0; i < 5; i++) {
            if (guild.getAvailableAdventurersSize() > i) {
                topButtons.get(i).setFont(new Font(12));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(guild.getAvailableAdventurer(i).getName());
            } else {
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
        }
        for (int i=0; i < 5; i++) {
            if (guild.getShopItemsSize() > i) {
                bottomButtons.get(i).setFont(new Font(10));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(guild.getShopItem(i).name());
            } else {
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    @FXML void setButtonsAdventurers() {
        for (int i=0; i < 5; i++) {
            if (i < getState().getPartySize()) {
                topButtons.get(i).setFont(new Font(12));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(getState().getAdventurer(i).getName());
            } else {
                topButtons.get(i).setDisable(true);
                topButtons.get(i).setOpacity(0.5);
                topButtons.get(i).setText("");
            }
            if (i < guild.getReserveSize()) {
                bottomButtons.get(i).setFont(new Font(12));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(guild.getReserveAdventurer(i).getName());
            } else {
                bottomButtons.get(i).setDisable(true);
                bottomButtons.get(i).setOpacity(0.5);
                bottomButtons.get(i).setText("");
            }
        }
    }

    @FXML void resetText() {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setText("");
        infoLabel4.setText("");
        infoLabel5.setText("");
        infoLabel6.setText("");
        infoLabel7.setText("");
        infoLabel8.setText("");
    }

    @FXML void onAction1() {
        if (guildPage == "Market") {
            purchaseInMarket();
        } else if (guildPage == "Adventurers") {
            swapAdventurers();
        } else if (guildPage == "Items") {
            swapItems();
        }
    }

    @FXML void purchaseInMarket() {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            errorLabel.setText("Select either an item or an adventurer to purchase");
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            errorLabel.setText("Select only one adventurer or item to purchase");
        } else if (selectedTopIndex == 6) {
            if (guild.purchaseItem(guild.getShopItem(selectedBottomIndex))) {
                deselectAll();
                setButtonsMarket();
                goldLabel.setText("" + getState().getGold());
                errorLabel.setText("");
            } else {
                errorLabel.setText("Not enough gold to purchase");
            }
        } else {
            if (guild.purchaseAdventurer(guild.getAvailableAdventurer(selectedTopIndex))) {
                deselectAll();
                setButtonsMarket();
                goldLabel.setText("" + getState().getGold());
                errorLabel.setText("");
            } else if (getState().getGold() < guild.getAvailableAdventurer(selectedTopIndex).getHiringCost()) {
                errorLabel.setText("Not enough gold to hire adventurer");
            } else {
                errorLabel.setText("No space for adventurer in party or reserves");
            }
        }
    }

    @FXML void swapAdventurers() {
        if (selectedTopIndex == 6 || selectedBottomIndex == 6) {
            errorLabel.setText("Select two adventurers to swap");
        } else {
            Adventurer temp = guild.swapAdventurer(selectedBottomIndex, getState().getAdventurer(selectedTopIndex));
            getState().getParty().addObject(temp, selectedTopIndex);
            deselectAll();
            setButtonsAdventurers();
            errorLabel.setText("");
        }
    }

    @FXML void swapItems() {
        if (selectedTopIndex == 6 || selectedBottomIndex == 6) {
            errorLabel.setText("Select two items to swap");
        } else {
            Item temp = guild.swapItem(selectedTopIndex+((inventoryPage-1)*5), getState().getInventoryItem(selectedBottomIndex));
            getState().getInventory().addObject(temp, selectedBottomIndex);
            deselectAll();
            setButtonsItems();
            errorLabel.setText("");
        }
    }

    @FXML void onAction2() {
        if (guildPage == "Adventurers") {
            retireAdventurer();
        }
    }

    @FXML void retireAdventurer() {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            errorLabel.setText("Select an adventurer to retire");
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            errorLabel.setText("Select only one adventurer to retire");
        } else if (selectedTopIndex == 6) {
            guild.fireReserveAdventurer(selectedBottomIndex);
            deselectAll();
            setButtonsAdventurers();
            errorLabel.setText("");
        } else {
            if (getState().removeAdventurerFromParty(selectedTopIndex)) {
                deselectAll();
                if (guild.getReserveSize() != 0) {
                    getState().addAdventurerToParty(guild.getReserveAdventurer(0));
                    guild.fireReserveAdventurer(0);
                }
                setButtonsAdventurers();
                errorLabel.setText("");
            } else {
                errorLabel.setText("You cannot retire your last adventurer");
            }
        }
    }

    @FXML void onTopButton1() {
        if (selectedTopIndex != 0) {
            updateSelected(true, 0);
        } else {
            deselectIndex(true, 0);
        }
    }

    @FXML void onTopButton2() {
        if (selectedTopIndex != 1) {
            updateSelected(true, 1);
        } else {
            deselectIndex(true, 1);
        }
    }

    @FXML void onTopButton3() {
        if (selectedTopIndex != 2) {
            updateSelected(true, 2);
        } else {
            deselectIndex(true, 2);
        }
    }

    @FXML void onTopButton4() {
        if (selectedTopIndex != 3) {
            updateSelected(true, 3);
        } else {
            deselectIndex(true, 3);
        }
    }

    @FXML void onTopButton5() {
        if (selectedTopIndex != 4) {
            updateSelected(true, 4);
        } else {
            deselectIndex(true, 4);
        }
    }

    @FXML void onBottomButton1() {
        if (selectedBottomIndex != 0) {
            updateSelected(false, 0);
        } else {
            deselectIndex(false, 0);
        }
    }

    @FXML void onBottomButton2() {
        if (selectedBottomIndex != 1) {
            updateSelected(false, 1);
        } else {
            deselectIndex(false, 1);
        }
    }

    @FXML void onBottomButton3() {
        if (selectedBottomIndex != 2) {
            updateSelected(false, 2);
        } else {
            deselectIndex(false, 2);
        }
    }

    @FXML void onBottomButton4() {
        if (selectedBottomIndex != 3) {
            updateSelected(false, 3);
        } else {
            deselectIndex(false, 3);
        }
    }

    @FXML void onBottomButton5() {
        if (selectedBottomIndex != 4) {
            updateSelected(false, 4);
        } else {
            deselectIndex(false, 4);
        }
    }

    @FXML void updateSelected(boolean top, int index) {
        for (int i = 0; i < 5; i++) {
            if (top) {
                selectedTopIndex = index;
                if (index == i) {
                    topButtons.get(i).setUnderline(true);
                } else {
                    topButtons.get(i).setUnderline(false);
                }
            }
            if (!top) {
                selectedBottomIndex = index;
                if (index == i) {
                    bottomButtons.get(i).setUnderline(true);
                } else {
                    bottomButtons.get(i).setUnderline(false);
                }
            }
        }
    }

    @FXML void deselectIndex(boolean top, int index) {
        if (top) {
            selectedTopIndex = 6;
            topButtons.get(index).setUnderline(false);
        } else {
            selectedBottomIndex = 6;
            bottomButtons.get(index).setUnderline(false);
        }
    }

    @FXML void deselectAll() {
        for (int i = 0; i < 5; i++) {
            deselectIndex(true, i);
            deselectIndex(false, i);
        }
    }

    @FXML void onInventoryLeft() {
        inventoryPage = inventoryPage - 1;
        setInventoryScroll();
        setButtonsItems();
    }

    @FXML void onInventoryRight() {
        inventoryPage = inventoryPage + 1;
        setInventoryScroll();
        setButtonsItems();
    }

    @FXML void onTopHover1() { onHover(true, 0); }
    @FXML void onTopHover2() { onHover(true, 1); }
    @FXML void onTopHover3() { onHover(true, 2); }
    @FXML void onTopHover4() { onHover(true, 3); }
    @FXML void onTopHover5() { onHover(true, 4); }
    @FXML void onBottomHover1() { onHover(false, 0); }
    @FXML void onBottomHover2() { onHover(false, 1); }
    @FXML void onBottomHover3() { onHover(false, 2); }
    @FXML void onBottomHover4() { onHover(false, 3); }
    @FXML void onBottomHover5() { onHover(false, 4); }


    public void onHover(boolean top, int i) {
        if (guildPage.equals("Adventurers")) {
            if (top) {
                onHoverAdventurers(getState().getAdventurer(i));
            } else {
                onHoverAdventurers(guild.getReserveAdventurer(i));
            }
        } else if (guildPage.equals("Market")) {
            if (top) {
                onHoverMarketAdventurers(guild.getAvailableAdventurer(i));
            } else {
                onHoverMarketItems(guild.getShopItem(i));
            }
        } else if (guildPage.equals("Items")) {
            if (top) {
                onHoverItems(guild.getStorageItem(((1-inventoryPage)*5)+i));
            } else {
                onHoverItems(getState().getInventoryItem(i));
            }
        }
    }

    @FXML void onHoverItems(Item item) {
        onHoverMarketItems(item);
        switch (item.type()) {
            case WEAPON, ARMOUR, ENCHANTMENT:
                infoLabel7.setText("");
                break;
            case POTION:
                infoLabel6.setText("Type: Potion");
                break;
        }

    }

    @FXML void onHoverAdventurers(Adventurer adventurer) {
        infoLabel1.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel2.setText("Damage: " + adventurer.getDamage());
        infoLabel3.setText("Perception: " + adventurer.getPerception());
        infoLabel4.setText("Taunt: " + adventurer.getTaunt());
        infoLabel5.setText("Pay: " + adventurer.getPay());
        infoLabel6.setText("Enchantment: " + adventurer.getEnchantment());
        infoLabel7.setText("Armour: " + adventurer.getArmour());
        infoLabel8.setText("Weapon: " + adventurer.getWeapon());
    }

    @FXML void onHoverMarketAdventurers(Adventurer adventurer) {
        infoLabel1.setText("");
        infoLabel2.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel3.setText("Damage: " + adventurer.getDamage());
        infoLabel4.setText("Perception: " + adventurer.getPerception());
        infoLabel5.setText("Taunt: " + adventurer.getTaunt());
        infoLabel6.setText("Pay: " + adventurer.getPay());
        infoLabel7.setText("Hiring cost: " + adventurer.getHiringCost());
        infoLabel8.setText("");
    }

    @FXML void onHoverMarketItems(Item item) {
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
    //To be implemented
    public boolean allowedToChange() {return true;}

    @FXML void onBeginExpedition() {
        if (allowedToChange()) {
            getState().incrementExpeditionNumber();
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
