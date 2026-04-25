package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.models.State;

/**
 * Class that starts the JavaFX application thread.
 * @author seng201 teaching team
 */
public class FXAppEntry extends Application {

    
    @Override
    public void start(Stage primaryStage) {
        new State(new ScreenNavigator(primaryStage));
    }
}
