package seng201.team0.models;

import java.util.List;
import java.util.Random;

/**
 * A class for generating random Item objects.
 */
public class ItemGenerator {
    private static final int MAXHEALTHRANGE = 10;
    private static final int DAMAGERANGE = 10;
    private static final int PERCEPTIONRANGE = 10;
    private static final int TAUNTRANGE = 10;
    private static final int COSTRANGE = 150;
    private static final int COMMONCHANCE = 50;
    private static final int UNCOMMONCHANCE = 70;
    private static final int RARECHANCE = 95;
    private static final int LEGENDARYCHANCE = 100;
    private static final int HEALINGPOTION = 5;
    private static final int MAXHEALTHPOTION = 2;
    private static final int DAMAGEPOTION = 1;
    private static final int SPLASH3THRESHOLD = 75;
    private static final int SPLASH5THRESHOLD = 85;
    private static final int SPLASHALLTHRESHOLD = 95;
    private final Random rand;
    private final List<String> itemSuffixes = List.of(
            "Accuracy","Ash","Balance","Blades","Blood","Bones","Cinders","Clarity","Dawn","Decay",
            "Destiny","Dreams","Dusk","Echoes","Embers","Faith","Fangs","Fire","Flames","Focus",
            "Fortitude","Fortune","Frost","Fury","Giants","Glory","Gold","Grace","Harmony","Honor",
            "Hope","Ice","Justice","Kings","Knowledge","Light","Luck","Might","Mist","Moons",
            "Night","Oaths","Power","Queens","Rain","Resolve","Roots","Secrets","Shadows","Silence",
            "Silver","Souls","Speed","Spirits","Stars","Steel","Stone","Storms","Strength","Thunder",
            "Thorns","Truth","Valor","Venom","Victory","Visions","Warding","Wind","Wisdom","Wolves",
            "Wrath","Ambition","Angels","Beasts","Binding","Briars","Chaos","Courage","Crystal","Darkness",
            "Death","Defiance","Despair","Discipline","Dragons","Dread","Dust","Emptiness","Envy","Fate",
            "Fear","Fields","Force","Ghosts","Glass","Gloom","Guardians","Haste","Hatred","Heavens",
            "Heroes","Hollows","Hunters","Illusions","Iron","Ivory","Judgment","Leaves","Legends","Life",
            "Lightning","Loss","Loyalty","Marble","Memory","Mercy","Mirrors","Mourning","Nature","Obsidian",
            "Pain","Patience","Pearls","Phantoms","Pride","Rage","Ravens","Remnants","Sapphire","Scars",
            "Serpents","Sorrow","Sparks","Tempests","Tides","Torment","Vengeance","Vines","Void","War",
            "Watchers","Whispers","Wilds","Winter","the Ancients","the Bear","the Deep","the Eagle",
            "the Fallen","the Fox","the Guardian","the Hunt","the Keeper","the Lake","the Lion",
            "the Mountain","the North","the River","the Serpent","the Stag","the Vale","the Wanderer",
            "the Wolf","the Phoenix","the Storm","the Moon","the Sun","the East","the West",
            "the South","the Forgotten","the Damned","the Blind","the Wise","the First","the Last"
    );
    final List<String> weapons = List.of(
            "Sword", "Axe", "Dagger", "Spear", "Mace",
            "Bow", "Crossbow", "Halberd", "Warhammer", "Flail"
    );
    final List<String> armour = List.of(
            "Helmet", "Shield", "Chestplate", "Gauntlets", "Greaves",
            "Boots", "Cloak", "Mail", "Plate", "Bracers"
    );

    /**
     * Instantiates ItemGenerator.
     * @param rand the seeded Random used in the game
     */
    public ItemGenerator(Random rand) {
        this.rand = rand;
    }

    /**
     * Generates an Item of a random type.
     * @return an Item of a random type
     */
    public Item generateItem() {
        int num = rand.nextInt(4);
        return switch (num) {
            case 0 -> generateArmourItem();
            case 1 -> generatePotionItem();
            case 2 -> generateWeaponItem();
            case 3 -> generateEnchantmentItem();
            default ->
                // never possible to run but here for java
                    generatePotionItem();
        };
    }

    /**
     * Generates a random ItemRarity.
     * @return a random ItemRarity
     */
    public ItemRarity getRarity() {
        int num =  rand.nextInt(1, 100);
        if (num < COMMONCHANCE) {
            return ItemRarity.COMMON;
        } else if (num < UNCOMMONCHANCE) {
            return ItemRarity.UNCOMMON;
        } else if (num < RARECHANCE) {
            return ItemRarity.RARE;
        } else {
            return ItemRarity.LEGENDARY;
        }
    }

    /**
     * Generates a random purchase cost based on rarity/
     * @param rarity the Item's rarity
     * @return an int for the Item's cost
     */
    public int generateCost(ItemRarity rarity) {
        return switch (rarity) {
            case COMMON ->  (int) Math.abs(rand.nextGaussian()*COSTRANGE/5+ (double) COSTRANGE /3)+1;
            case UNCOMMON -> (int) Math.abs(rand.nextGaussian()*COSTRANGE/5+ (double) COSTRANGE /2)+1;
            case RARE -> (int) Math.abs(rand.nextGaussian()*COSTRANGE/5+ (double) (COSTRANGE * 2) /3)+1;
            case LEGENDARY -> (int) Math.abs(rand.nextGaussian()*COSTRANGE/5+COSTRANGE)+1;
        };
    }


    /**
     * Generates a random maxHealth stat based on rarity.
     * @param rarity the Item's rarity
     * @return an int for the Item's maxHealth stat
     */
    public int generateMaxHealth(ItemRarity rarity) {
        int maxHealth = rand.nextInt(MAXHEALTHRANGE);
        switch (rarity) {
            case COMMON: break;
            case UNCOMMON: maxHealth = rand.nextInt(MAXHEALTHRANGE/4, (int) (MAXHEALTHRANGE*1.25)); break;
            case RARE: maxHealth = rand.nextInt(MAXHEALTHRANGE/3, (int) (MAXHEALTHRANGE*1.40)); break;
            case LEGENDARY: maxHealth = rand.nextInt(MAXHEALTHRANGE, (int) (MAXHEALTHRANGE*1.55)); break;
        }
        return maxHealth;
    }

    /**
     * Generates a random damage stat based on rarity.
     * @param rarity the Item's rarity
     * @return an int for the Item's damage stat
     */
    public int generateDamage(ItemRarity rarity) {
        int damage = rand.nextInt(DAMAGERANGE);
        switch (rarity) {
            case COMMON: break;
            case UNCOMMON: damage = rand.nextInt(DAMAGERANGE/4, (int) (DAMAGERANGE*1.25)); break;
            case RARE: damage = rand.nextInt(DAMAGERANGE/3, (int) (DAMAGERANGE*1.40)); break;
            case LEGENDARY: damage = rand.nextInt(DAMAGERANGE, (int) (DAMAGERANGE*1.55)); break;
        }
        return damage;
    }

    /**
     * Generates a random DamageType based on rarity. Common weapons can only be single target
     * @param rarity the Item's rarity
     * @return a random DamageType for the Item
     */
    public DamageType generateDamageType(ItemRarity rarity) {
        if (rarity == ItemRarity.COMMON) {
            return DamageType.SINGLE;
        }
        int num = rand.nextInt(100);
        switch (rarity) {
            case COMMON: break;
            case UNCOMMON: num = num + 10; break;
            case RARE: num = num + 20; break;
            case LEGENDARY: num = num + 40; break;
        }
        if (num >= SPLASHALLTHRESHOLD) {
            return DamageType.SPLASH_ALL;
        } else if (num >= SPLASH5THRESHOLD) {
            return DamageType.SPLASH_5;
        } else if (num >= SPLASH3THRESHOLD) {
            return DamageType.SPLASH_3;
        } else {
            return DamageType.SINGLE;
        }
    }

    //

    /**
     * Generates a random name based on rarity and item type.
     * @param rarity the ItemRarity of the item
     * @param type the ItemType of the item
     * @return a name describing the item
     */
    public String generateName(ItemRarity rarity, ItemType type) {
        StringBuilder sb = new StringBuilder();
        switch (rarity) {
            case COMMON: sb.append("Common "); break;
            case UNCOMMON: sb.append("Uncommon "); break;
            case RARE: sb.append("Rare "); break;
            case LEGENDARY: sb.append("Legendary "); break;
        }
        switch (type) {
            case ARMOUR: sb.append(armour.get(rand.nextInt(armour.size()))); break;
            case WEAPON: sb.append(weapons.get(rand.nextInt(weapons.size()))); break;
            case ENCHANTMENT: sb.append("Enchantment"); break;
        }
        sb.append(" of ");
        String suffix = itemSuffixes.get(rand.nextInt(itemSuffixes.size()));
        return sb.append(suffix).toString();
    }

    /**
     * Generates a random item of armour type.
     * @return an Item of ItemType ARMOUR
     */
    public Item generateArmourItem() {
        ItemRarity rarity = getRarity();
        int maxHealth = generateMaxHealth(rarity);
        int damage = rand.nextInt(1,DAMAGERANGE/2);
        int perception = rand.nextInt(1,PERCEPTIONRANGE);
        int taunt = rand.nextInt(1,TAUNTRANGE);
        int cost =  generateCost(rarity);
        String name = generateName(rarity, ItemType.ARMOUR);
        return new Item(damage, maxHealth, 0, perception, taunt, cost, ItemType.ARMOUR, null, rarity, name);
    }

    /**
     * Generates a random item of enchantment type.
     * @return an Item of ItemType ENCHANTMENT
     */
    public Item generateEnchantmentItem() {
        ItemRarity rarity = getRarity();
        int maxHealth = generateMaxHealth(rarity);
        int damage = generateDamage(rarity);
        int perception = rand.nextInt(1,PERCEPTIONRANGE);
        int taunt = rand.nextInt(1,TAUNTRANGE);
        int cost =  (int) (generateCost(rarity) * 1.5);
        String name = generateName(rarity, ItemType.ENCHANTMENT);
        return new Item(damage, maxHealth, 0, perception, taunt, cost, ItemType.ENCHANTMENT, null, rarity, name);
    }

    /**
     * Generates a random item of weapon type.
     * @return an Item of ItemType WEAPON
     */
    public Item generateWeaponItem() {
        ItemRarity rarity = getRarity();
        int maxHealth = 0;
        int damage = generateDamage(rarity);
        int perception = rand.nextInt(1,PERCEPTIONRANGE);
        int taunt = rand.nextInt(1,TAUNTRANGE);
        int cost =  generateCost(rarity);
        DamageType damageType = generateDamageType(rarity);
        String name = generateName(rarity, ItemType.WEAPON);
        return new Item(damage, maxHealth, 0, perception, taunt, cost, ItemType.WEAPON, damageType, rarity, name);
    }

    /**
     * Generates a random item of potion type.
     * @return an Item of ItemType POTION
     */
    public Item generatePotionItem() {
        int potionType = rand.nextInt(3);
        int maxHealth = 0;
        int damage = 0;
        int currentHealth = 0;
        int cost = generateCost(ItemRarity.LEGENDARY)/2;
        String name = switch (potionType) {
            case 0 -> {
                currentHealth = HEALINGPOTION;
                yield "Potion of Healing";
            }
            case 1 -> {
                maxHealth = MAXHEALTHPOTION;
                currentHealth = MAXHEALTHPOTION;
                yield "Potion of Max Health";
            }
            case 2 -> {
                damage = DAMAGEPOTION;
                yield "Potion of Damage";
            }
            default -> "";
        };
        return new Item(damage,maxHealth,currentHealth,0,0,cost,ItemType.POTION,null, ItemRarity.COMMON,name);
    }

    /**
     * Generates a null item.
     * @return an Item with -1 for all stats and null for all descriptors
     */
    public Item generateNullItem(){
        return new Item(-1,-1,-1,-1,-1,-1,null,null,null,null);

    }
}
