package seng201.team0.models;

public record Item(int damage,
                   int health,
                   int perception,
                   int taunt,
                   ItemType type,
                   ItemRarity rarity,
                   String name,
                   int cost,
                   String imagePath
) implements Object {}
