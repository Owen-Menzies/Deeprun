package seng201.team0.models;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Encounter {

    private Biome biome;
    private int encounterDepth;
    private String description;
    private final List<Choice> choices;
    private String imagePath;

    public Encounter(Biome biome, int encounterDepth, String description, String imagePath,List<Choice> choices) {
        this.biome = biome;
        this.encounterDepth = encounterDepth;
        this.description = description;
        this.choices = choices;
        this.imagePath = imagePath;

    }

    public Biome getBiome() {
        return biome;
    }

    public int getEncounterDepth() {
        return encounterDepth;
    }

    public String getDescription() {
        return description;
    }

    public List<Choice> getChoices() {
        return choices;
    }

    public String getImagePath() {
        return imagePath;
    }
}