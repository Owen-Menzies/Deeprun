package seng201.team0.gui;

import seng201.team0.models.State;

public class GuildScreenController extends ScreenController {
    private State state;

    protected GuildScreenController(State state) {
        super(state);
    }

    public State getState() {
        return state;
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
