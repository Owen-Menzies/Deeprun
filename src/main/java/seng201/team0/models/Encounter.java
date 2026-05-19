package seng201.team0.models;

/**
 *
 *  Creates and encounter for the player to do, holds the Biome, encounter depth, the image path
 *  the starting choice of the encounter (not an actual choice, is automatically run)
 *
 * @param biome biome that the encounter resides in
 * @param encounterDepth depth of the encounter
 * @param imagePath String path
 * @param choice Starting choice (automatically run)
 */
public record Encounter(Biome biome, int encounterDepth, String imagePath, Choice choice) {

}