package seng201.team0.models;

public class Adventurer extends Creature implements Object {

    private static final int MAXHEALTHRANGE = 10;
    private static final int DAMAGERANGE = 10;
    private static final int PERCEPTIONRANGE = 10;
    private static final int TAUNTRANGE = 10;
    private static final int PAYRANGE = 10;
    private static final int HIRINGCOSTRANGE = 100;
    private Item enchantment;
    private Item armour;
    private Item weapon;
    private final int pay;
    private int hiringCost;
    private String name;


    public Adventurer(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType, int pay) {
        super(maxHealth, damage, perception, taunt, name, imagePath, damageType);
        this.pay = pay;
    }

    //randomizes adventurer stats between 1 and their respected ranges.
    public Adventurer() {
        seng201.team0.models.nameGenerator generator = new nameGenerator();
        int maxHealth = (int)(Math.random()* MAXHEALTHRANGE) + 1;
        int damage = (int)(Math.random()* DAMAGERANGE) + 1;
        int perception = (int)(Math.random()* PERCEPTIONRANGE) + 1;
        int taunt = (int)(Math.random()*TAUNTRANGE) + 1;
        int pay = (int)(Math.random()* PAYRANGE) + 1;
        int hiringCost = (int)(Math.random()* HIRINGCOSTRANGE) + 1;
        String name = generator.generateAdventurerName();
        super(maxHealth, damage, perception, taunt, name, "temp", DamageType.SINGLE);
        this.hiringCost = hiringCost;
        this.pay = pay;
    }

    public void decreaseStats(Item item){
        subtractDamage(item.damage());
        subtractMaxHealth(item.maxHealth());
        subtractPerception(item.perception());
        subtractTaunt(item.taunt());
    }

    public void increaseStats(Item item){
        addDamage(item.damage());
        addMaxHealth(item.maxHealth());
        addPerception(item.perception());
        addTaunt(item.taunt());
        healDamage(item.currentHealth());
    }


    private void isNull(Item item) throws NullPointerException{
        // if item is not null, problem
        if (item != null) {
            throw new NullPointerException("Item is not null");
        }
    }
    private void isNotNull(Item item) throws NullPointerException{
        // if item is null, problem
        if (item == null) {
            throw new NullPointerException("Item is null");
        }
    }
    
    public Item getEnchantment() {
        return enchantment;
    }

    public Item getArmour() {
        return armour;
    }

    public Item getWeapon(){
        
        return weapon;
    }

    public int getPay() {
        return pay;
    }

    public int getHiringCost() { return hiringCost; }

    public void removeEnchantment(){
        isNotNull(enchantment);
        decreaseStats(enchantment);
        enchantment = null;
    }
    
    public void removeArmour(){
        isNotNull(armour);
        decreaseStats(armour);
        armour = null;
    }
    
    public void removeWeapon(){
        isNotNull(weapon);
        decreaseStats(weapon);
        weapon = null;
        setDamageType(DamageType.SINGLE);
    }

    public void setEnchantment(Item enchantment) throws IllegalArgumentException{
        isNotNull(enchantment);
        isNull(this.enchantment);
        if (enchantment.type() != ItemType.ENCHANTMENT){
            throw new IllegalArgumentException("given Item is not an Enchantment");
        }
        this.enchantment = enchantment;
        increaseStats(enchantment);
    }

    public void setArmour(Item armour){
        isNotNull(armour);
        isNull(this.armour);
        if (armour.type() != ItemType.ARMOUR){
            throw new IllegalArgumentException("given Item is not an Armour");
        }
        this.armour = armour;
        increaseStats(armour);
    }

    public void setWeapon(Item weapon){
        isNotNull(weapon);
        isNull(this.weapon);
        if (weapon.type() != ItemType.MELEE && weapon.type() != ItemType.RANGED){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        this.weapon = weapon;
        setDamageType(weapon.damageType());
        increaseStats(weapon);
    }

    public Item swapEnchantment(Item enchantment){
        isNotNull(this.enchantment);
        isNotNull(enchantment);
        if (enchantment.type() != ItemType.ENCHANTMENT){
            throw new IllegalArgumentException("given Item is not an Enchantment");
        }
        decreaseStats(this.enchantment);
        increaseStats(enchantment);
        Item currentItem = this.enchantment;
        this.enchantment = enchantment;
        return currentItem;
    }

    public Item swapWeapon(Item weapon){
        isNotNull(this.weapon);
        isNotNull(weapon);
        if (weapon.type() != ItemType.MELEE && weapon.type() != ItemType.RANGED){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        decreaseStats(this.weapon);
        increaseStats(weapon);

        Item currentItem = this.weapon;
        this.weapon = weapon;

        setDamageType(weapon.damageType());

        return currentItem;
    }

    public Item swapArmour(Item armour){
        isNotNull(this.armour);
        isNotNull(armour);
        if (armour.type() != ItemType.ARMOUR){
            throw new IllegalArgumentException("given Item is not an Armour");
        }
        decreaseStats(this.weapon);
        increaseStats(weapon);
        Item currentItem = this.armour;
        this.armour = armour;
        return currentItem;
    }

    public void usePotion(Item potion){
        isNotNull(potion);
        if (potion.type() != ItemType.POTION){
            throw new IllegalArgumentException("given Item is not a potion");
        }
        increaseStats(potion);
    }
}
