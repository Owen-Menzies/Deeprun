package seng201.team0.models;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Encounter {

    private Biome biome;
    private int encounterDepth;
    private String imagePath;
    private Choice choice;

    public Encounter(Biome biome, int encounterDepth, String imagePath, Choice choice) {
        this.biome = biome;
        this.encounterDepth = encounterDepth;

        this.choice = choice;
        this.imagePath = imagePath;

    }

    public Biome getBiome() {
        return biome;
    }

    public int getEncounterDepth() {
        return encounterDepth;
    }

    public Choice getChoice() {
        return choice;
    }

    public String getImagePath() {
        return imagePath;
    }
}