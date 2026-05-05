package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.models.Adventurer;
import seng201.team0.models.State;
import seng201.team0.models.Storable;

public class GuildScreenController extends ScreenController {
    @FXML private Label guildNameLabel;
    @FXML private Label goldLabel;
    @FXML private Label expeditionLabel;
    @FXML private MenuButton inventoryMenu;
    @FXML private MenuButton reservesMenu;
    @FXML private MenuButton partyMenu;
    @FXML private MenuItem partyMenuButton1;
    @FXML private MenuItem partyMenuButton2;
    @FXML private MenuItem partyMenuButton3;
    @FXML private MenuItem partyMenuButton4;
    @FXML private MenuItem partyMenuButton5;


    protected GuildScreenController(State state) {
        super(state);
    }

    @FXML
    public void initialize() {
        updatePartyMenu();
    }

    @FXML
    public void updatePartyMenu() {
        int partySize = getState().getPartySize();
        for (int i=0 ; i < 5 ; i ++) {
            if (i < partySize) {
                partyMenu.getItems().get(i).setText(getState().getAdventurer(i).getName());
                partyMenu.getItems().get(i).setDisable(false);
                partyMenu.getItems().get(i).setVisible(true);
            } else {
                partyMenu.getItems().get(i).setDisable(true);
                partyMenu.getItems().get(i).setVisible(false);
            }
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
