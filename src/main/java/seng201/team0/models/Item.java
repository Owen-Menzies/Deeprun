package seng201.team0.models;

import java.util.UUID;

/**
 * A record storing the buffs an item gives an adventurer.
 * @param id A unique identifier to prevent to randomly generated items creating errors for being the same
 * @param damage the amount the item increases the adventurers damage by
 * @param maxHealth the amount the item increases the adventurers maxHealth by
 * @param currentHealth the amount the item restores the adventurers currentHealth by
 * @param perception the amount the item increases the adventurers perception by
 * @param taunt the amount the item increases the adventurers taunt by
 * @param cost the amount the item costs to buy in the guild
 * @param type the ItemType of the item
 * @param damageType the DamageType of the item
 * @param rarity the ItemRarity of the item
 * @param name the name of the item
 */
public record Item(UUID id,
                   int damage,
                   int maxHealth,
                   int currentHealth,
                   int perception,
                   int taunt,
                   int cost,
                   ItemType type,
                   DamageType damageType,
                   ItemRarity rarity,
                   String name

) implements Object {
    public Item(int damage,
                int maxHealth,
                int currentHealth,
                int perception,
                int taunt,
                int cost,
                ItemType type,
                DamageType damageType,
                ItemRarity rarity,
                String name)
    {this(UUID.randomUUID(),damage,maxHealth,currentHealth,perception,taunt,cost,
        type,damageType,rarity,name);}
}
