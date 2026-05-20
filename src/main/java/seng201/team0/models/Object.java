package seng201.team0.models;
// looks weird but allows Storable to store both adventurers and items, even though they will never be stored together.
// Just a label as item and adventurer have zero similar fields

/**
 * An object that can be stored with Storable.
 */
public interface Object {}
