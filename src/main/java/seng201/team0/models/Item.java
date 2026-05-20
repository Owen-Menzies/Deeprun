package seng201.team0.models;

/**
 * A record storing the buffs an item gives an adventurer.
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
