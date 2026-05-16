package seng201.team0.models;

public record Item(int damage,
                   int maxHealth,
                   int currentHealth,
                   int perception,
                   int taunt,
                   int cost,
                   ItemType type,
                   DamageType damageType,
                   ItemRarity rarity,
                   String name

) implements Object {}
