package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Item;
import seng201.team0.models.State;
import seng201.team0.services.GuildService;

import java.util.ArrayList;

public class EndOfAdventureScreenController extends ScreenController {

    @FXML Label infoLabel1;
    @FXML Label infoLabel2;
    @FXML Label infoLabel3;
    @FXML Label infoLabel4;
    @FXML Label infoLabel5;
    @FXML Label infoLabel6;
    @FXML Label scoreLabel;
    @FXML Label goldLabel;
    @FXML Label adventureLabel;
    @FXML Button partyButton1;
    @FXML Button partyButton2;
    @FXML Button partyButton3;
    @FXML Button partyButton4;
    @FXML Button partyButton5;
    @FXML Button inventoryButton1;
    @FXML Button inventoryButton2;
    @FXML Button inventoryButton3;
    @FXML Button inventoryButton4;
    @FXML Button inventoryButton5;
    private final int RETIREMENTCHANCE = 5;
    private final int STATDECREASECHANCE = 15;
    private final int STATINCREASECHANCE = 35;
    private ArrayList<Button> partyButtons = new ArrayList<>();
    private ArrayList<Button> inventoryButtons = new ArrayList<>();


    protected EndOfAdventureScreenController(State state) {
        super(state);
    }

    @FXML
    public void initialize() {
        adventureLabel.setText("End of adventure "+ getState().getExpeditionNumber() + "/" + getState().getMaxExpeditions());
        goldLabel.setText("Gold: " + getState().getGold());
        int points = getState().getAdventureService().getEncounterService().getPoints();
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
        afterAdventureEvent();
        setButtons();
    }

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

    public void afterAdventureEvent() {
        int chance = getState().getRand().nextInt(100);
        if (chance < RETIREMENTCHANCE && getState().getPartySize() != 1) {
            GuildService guildService = new GuildService(getState(), getState().getGuild());
            int index = getState().getRand().nextInt(getState().getPartySize());
            infoLabel3.setText(getState().getAdventurer(index).getName()+" has decided to retire from the guild");
            guildService.retireAdventurer(index, 6);
        } else if (chance < STATDECREASECHANCE) {
            int index = getState().getRand().nextInt(getState().getPartySize());
            decreaseRandomStat(getState().getAdventurer(index));
        } else if (chance < STATINCREASECHANCE) {
            int index = getState().getRand().nextInt(getState().getPartySize());
            increaseRandomStat(getState().getAdventurer(index));
        }
    }

    public void decreaseRandomStat(Adventurer adventurer) {
        int stat = getState().getRand().nextInt(5);
        switch (stat) {
            case 0:
                if (adventurer.getMaxHealth() > 1) {
                    adventurer.subtractMaxHealth(1);
                    infoLabel3.setText(adventurer.getName() + " has lost 1 max health from exhaustion");
                }
                break;
            case 1:
                if (adventurer.getDamage() > 0) {
                    adventurer.subtractDamage(1);
                    infoLabel3.setText(adventurer.getName() + " has lost 1 damage from a minor injury");
                }
                break;
            case 2:
                if (adventurer.getPerception() > 0) {
                    adventurer.subtractPerception(1);
                    infoLabel3.setText(adventurer.getName() + " has lost 1 perception from lack of sleep");
                }
                break;
            case 3:
                adventurer.changePay(1);
                infoLabel3.setText(adventurer.getName() + " has demanded an extra gold pay for future adventures");
                break;
            case 4:
                if (adventurer.getTaunt() > 1) {
                    adventurer.subtractTaunt(1);
                    infoLabel3.setText(adventurer.getName() + " has lost 1 taunt from their exhaustion");
                }
                break;
        }
    }

    public void increaseRandomStat(Adventurer adventurer) {
        int stat = getState().getRand().nextInt(5);
        switch (stat) {
            case 0:
                adventurer.addMaxHealth(1);
                infoLabel3.setText(adventurer.getName() + " has gained 1 max health from their experiences");
                break;
            case 1:
                adventurer.addDamage(1);
                infoLabel3.setText(adventurer.getName() + " has gained 1 damage from battle");
                break;
            case 2:
                adventurer.addPerception(1);
                infoLabel3.setText(adventurer.getName() + " has gained 1 perception from their experiences");
                break;
            case 3:
                if (adventurer.getPay() > 1) {
                    adventurer.changePay(-1);
                    infoLabel3.setText(adventurer.getName() + " has taken a 1 gold pay cut");
                }
                break;
            case 4:
                adventurer.addTaunt(1);
                infoLabel3.setText(adventurer.getName() + " has gained 1 taunt from their experiences");
                break;
        }
    }

    @FXML void onHoverInventory1() {onHoverInventory(getState().getInventoryItem(0));}
    @FXML void onHoverInventory2() {onHoverInventory(getState().getInventoryItem(1));}
    @FXML void onHoverInventory3() {onHoverInventory(getState().getInventoryItem(2));}
    @FXML void onHoverInventory4() {onHoverInventory(getState().getInventoryItem(3));}
    @FXML void onHoverInventory5() {onHoverInventory(getState().getInventoryItem(4));}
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
    @FXML void onHoverParty1() {onHoverParty(getState().getAdventurer(0));}
    @FXML void onHoverParty2() {onHoverParty(getState().getAdventurer(1));}
    @FXML void onHoverParty3() {onHoverParty(getState().getAdventurer(2));}
    @FXML void onHoverParty4() {onHoverParty(getState().getAdventurer(3));}
    @FXML void onHoverParty5() {onHoverParty(getState().getAdventurer(4));}

    public void onHoverParty(Adventurer adventurer) {
        infoLabel1.setText("");
        infoLabel5.setText("");
        infoLabel2.setText("Current Health: " + adventurer.getCurrentHealth());
        infoLabel3.setText("Max Health: " + adventurer.getMaxHealth());
        infoLabel4.setText("Damage:  " + adventurer.getDamage());
        infoLabel6.setText("");
    }

    @FXML void resetText() {
        infoLabel1.setText("");
        infoLabel2.setText("");
        infoLabel3.setText("");
        infoLabel4.setText("");
        infoLabel5.setText("");
        infoLabel6.setText("");
    }

    @FXML void onContinue() {
        getState().startGuildScreen();
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/end_of_adventure.fxml";
    }

    @Override
    protected String getTitle() {
        return "End Of Adventure";
    }
}
