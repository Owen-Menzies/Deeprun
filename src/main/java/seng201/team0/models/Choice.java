package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Choice {
    private String description;
    private String title;
    // rewards


    private int depthIncrement;
    private List<Choice> subchoices;

    public Choice(String title, int depthIncrement, List<Choice> subchoices, String description) {
        this.title = title;
        this.depthIncrement = depthIncrement;
        this.subchoices = subchoices;
        this.description = description;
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
}
