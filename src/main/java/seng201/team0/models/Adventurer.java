package seng201.team0.models;

import java.util.Random;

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
    private int pay;
    private int cost;
    private String name;
    private int taunt;

    public Adventurer(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType, int pay,int cost) {
        super(maxHealth, damage, perception, name, imagePath, damageType);
        this.pay = pay;
        this.taunt = taunt;
        this.cost = cost;
    }

    //randomizes adventurer stats between 1 and their respected ranges.
    public Adventurer(Random rand) {
        int maxHealth = rand.nextInt(7,MAXHEALTHRANGE) ;
        int damage = rand.nextInt(7,DAMAGERANGE);
        int perception = rand.nextInt(7,PERCEPTIONRANGE);
        int taunt = rand.nextInt(7,TAUNTRANGE);

        int pay = rand.nextInt(7,PAYRANGE) ;
        int cost = rand.nextInt(7,HIRINGCOSTRANGE);
        this.taunt = taunt;
        this.pay = pay;
        this.cost = cost;
        NameGenerator nameGenerator = new NameGenerator(rand);
        super(maxHealth, damage, perception, nameGenerator.generateAdventurerName(),"", DamageType.SINGLE);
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
    public void addTaunt(int taunt) {
        isValid(taunt);
        this.taunt += taunt;
    }

    public void subtractTaunt(int taunt){
        isValid(this.taunt,taunt);
        this.taunt -= taunt;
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

    public void changePay(int change) {
        this.pay = pay + change;
    }

    public int getCost() { return cost; }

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
        if (weapon.type() != ItemType.WEAPON){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        setDamageType(weapon.damageType());
        this.weapon = weapon;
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
        if (weapon.type() != ItemType.WEAPON){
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
        decreaseStats(this.armour);
        increaseStats(armour);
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

    public int getTaunt() {
        return Math.max(taunt, 0);
    }


}
