package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Guild;
import seng201.team0.models.State;
import seng201.team0.models.Storable;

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
    private ArrayList<Button> topButtons = new ArrayList<>();
    private ArrayList<Button> bottomButtons = new ArrayList<>();

    private String guildPage = "";
    private Guild guild;


    protected GuildScreenController(State state) {
        super(state);
        this.guild = state.getGuild();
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

    }

    @FXML void swapToAdventurers() {
        if (!guildPage.equals("Adventurers") && allowedToChange()) {
            guildPage = "Adventurers";
            topButtonsLabel.setText("Party:");
            bottomButtonsLabel.setText("Reserve Adventurers:");
            for (int i=0; i < 5; i++) {
                if (i < getState().getPartySize()) {
                    topButtons.get(i).setDisable(false);
                    topButtons.get(i).setOpacity(1);
                    topButtons.get(i).setText(getState().getAdventurer(i).getName());
                } else {
                    topButtons.get(i).setDisable(true);
                    topButtons.get(i).setOpacity(0.5);
                    topButtons.get(i).setText("");
                }
                if (i < guild.getReserveSize()) {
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

    //To be implemented
    public boolean allowedToChange() {return true;}

    @Override
    protected String getFxmlFile() {
        return "/fxml/guild.fxml";
    }

    @Override
    protected String getTitle() {
        return "Guild Screen";
    }
}
