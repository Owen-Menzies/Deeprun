package seng201.team0.models;

import java.util.List;

/**
 * A Choice that can be made by the player in an encounter.
 * This choice displays text and subchoices for the user to pick from.
 */
public class Choice  {
    private final String description;
    private final String title;
    private final State state;


    private final int depthIncrement;
    private final List<Choice> subchoices;

    /**
     * Base class for other Choice types, and the implementation of text choices that just
     * displays text and several options to the player.
     * @param title of the encounter
     * @param depthIncrement increase the adventure depth by this
     * @param subchoices possible choices that can be made from this choice to form a decision tree
     * @param description description of the choice
     * @param state state manager
     */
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

    /**
     * Changes the game state by increasing the depth of the adventure for choosing this choice
     * starts the UI to display the text of this choice and possible subchoices.
     *
     */

    public void runEvent() {
        state.getAdventureService().addAdventureDepth(depthIncrement);
        state.startTextEncounter(this);
    }
}
