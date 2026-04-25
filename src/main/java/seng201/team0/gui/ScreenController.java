package seng201.team0.gui;


import seng201.team0.models.State;

public abstract class ScreenController {

    private final State state;

    protected ScreenController(final State state) {
        this.state = state;
    }

    /**
     * Gets the FXML file that will be loaded for this controller.
     *
     * @return The full path to the FXML file for this controller
     */
    protected abstract String getFxmlFile();

    /**
     * Gets the screen title for this controller.
     *
     * @return The title to be displayed for this screen
     */
    protected abstract String getTitle();

    protected State getState() {
        return state;
    }
}

