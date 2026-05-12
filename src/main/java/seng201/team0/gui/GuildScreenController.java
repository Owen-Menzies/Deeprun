package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import seng201.team0.models.*;

import java.util.ArrayList;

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
            guildPage = "Market";
            topButtonsLabel.setText("Adventurers for hire:");
            bottomButtonsLabel.setText("Items for sale:");
            actionButton1.setText("Purchase");
            actionButton2.setText("");
            actionButton2.setDisable(true);
            actionButton2.setOpacity(0.5);
            for (int i=0; i < 5; i++) {
                topButtons.get(i).setFont(new Font(12));
                topButtons.get(i).setDisable(false);
                topButtons.get(i).setOpacity(1);
                topButtons.get(i).setText(guild.getAvailableAdventurer(i).getName());
                // Need to implement bottom buttons for available items
            }
            for (int i=0; i < 5; i++) {
                bottomButtons.get(i).setFont(new Font(10));
                bottomButtons.get(i).setDisable(false);
                bottomButtons.get(i).setOpacity(1);
                bottomButtons.get(i).setText(guild.getShopItem(i).name());
            }
        }
    }

    @FXML void swapToAdventurers() {
        if (allowedToChange()) {
            guildPage = "Adventurers";
            topButtonsLabel.setText("Party:");
            bottomButtonsLabel.setText("Reserve Adventurers:");
            actionButton1.setText("Swap");
            actionButton2.setText("Retire");
            actionButton2.setDisable(false);
            actionButton2.setOpacity(1);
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
    }

    @FXML void swapToItems() {

    }

    @FXML void onAction1() {

    }

    @FXML void onAction2() {

    }

    @FXML void onTopButton1() {
        if (guildPage.equals("Adventurers")) {

        }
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
        } if (guildPage.equals("Market")) {
            if (top) {
                onHoverMarketAdventurers(guild.getAvailableAdventurer(i));
            } else {
                onHoverMarketItems(guild.getShopItem(i));
            }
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
