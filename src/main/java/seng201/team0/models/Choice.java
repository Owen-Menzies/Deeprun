package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Choice implements RunnableEvent {
    private String description;
    private String title;
    private State state;


    private int depthIncrement;
    private List<Choice> subchoices;

    public Choice(String title, int depthIncrement, List<Choice> subchoices, String description,State state) {
        this.title = title;
        this.depthIncrement = depthIncrement;
        this.subchoices = subchoices;
        this.description = description;
        this.state = state;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDepthIncrement() {
        return depthIncrement;
    }

    public List<Choice> getSubchoices() {
        return subchoices;
    }

    public State getState() {
        return state;
    }

    @Override
    public void runEvent() {
        state.getEncounterService().addAdventureDepth(depthIncrement);
        state.startTextEncounter(this);
    }
}
