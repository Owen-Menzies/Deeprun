package seng201.team0.models;

public record Item(int damage,
                   int maxHealth,
                   int currentHealth,
                   int perception,
                   int taunt,
                   int cost,
                   ItemType type,
                   ItemRarity rarity,
                   DamageType damageType,
                   String name,
                   String imagePath

) implements Object {}
