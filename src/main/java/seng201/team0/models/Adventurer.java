package seng201.team0.models;

import java.util.Random;
/**
 * Represents an adventurer controllable by the player.
* Adventurers can equip items, use potions and deal and receive damage and die.
*/
public class Adventurer extends Creature implements Object {



    private static final int MAXHEALTHRANGE =8;
    private static final int DAMAGERANGE = 8;
    private static final int PERCEPTIONRANGE = 8;
    private static final int TAUNTRANGE = 8;
    private static final int PAYRANGE = 8;
    private static final int HIRINGCOSTRANGE = 50;

    private Item enchantment;
    private Item armour;
    private Item weapon;
    private int pay;
    private final int cost;
    private int taunt;

    /**
     * Creates the Adventurer
     * @param maxHealth int
     * @param damage int
     * @param perception int
     * @param taunt int
     * @param name String
     * @param damageType DamageType enum
     * @param pay int
     * @param cost int
     */
    public Adventurer(int maxHealth, int damage, int perception, int taunt, String name, DamageType damageType, int pay, int cost) {
        super(maxHealth, damage, perception, name, damageType);
        this.pay = pay;
        this.taunt = taunt;
        this.cost = cost;
    }

    /**
     * randomizes adventurer stats between 1 and their respected ranges.
     *
     * @param rand random number generator
     */
    public Adventurer(Random rand) {
        int damage = (int) Math.abs(rand.nextGaussian()*DAMAGERANGE/4+DAMAGERANGE)+1;
        int perception = (int) Math.abs(rand.nextGaussian()*PERCEPTIONRANGE/4+PERCEPTIONRANGE)+1;
        int taunt = (int) Math.abs(rand.nextGaussian()*TAUNTRANGE/4+TAUNTRANGE)+1;
        int maxHealth = (int) Math.abs(rand.nextGaussian()*MAXHEALTHRANGE/4+MAXHEALTHRANGE)+1;
        int pay = (int) Math.abs(rand.nextGaussian()*PAYRANGE/4+PAYRANGE)+1;
        int cost = (int) (Math.pow(4 * damage + 2 * perception +  2 * taunt + 4 * maxHealth - pay,2))/133;
        this.taunt = taunt;
        this.pay = pay;
        this.cost = cost;
        NameGenerator nameGenerator = new NameGenerator(rand);
        super(maxHealth, damage, perception, nameGenerator.generateAdventurerName(), DamageType.SINGLE);
    }

    /**
     * removes the stats of the item from the adventurer.
     * @param item item to remove stats of
     */
    public void decreaseStats(Item item){
        subtractDamage(item.damage());
        subtractMaxHealth(item.maxHealth());
        subtractPerception(item.perception());
        subtractTaunt(item.taunt());
    }

    /**
     * Adds the stats of the item to the adventurer.
     * @param item item to add stats of
     */
    public void increaseStats(Item item){
        addDamage(item.damage());
        addMaxHealth(item.maxHealth());
        addPerception(item.perception());
        addTaunt(item.taunt());
        healDamage(item.currentHealth());
    }

    /**
     * adds taunt to the adventurer.
     * @param taunt integer to be added to adventurer taunt value
     */
    public void addTaunt(int taunt) {
        isValid(taunt);
        this.taunt += taunt;
    }

    /**
     * removes taunt from the adventurer.
     * @param taunt integer to be removed to adventurer taunt value
     */
    public void subtractTaunt(int taunt){
        isValid(this.taunt,taunt);
        this.taunt -= taunt;
    }

    /**
     * check that the item is not null.
     * @param item Item to be checked if null
     * @throws NullPointerException if item is not null
     */
    private void isNull(Item item) throws NullPointerException{
        // if item is not null, problem
        if (item != null) {
            throw new NullPointerException("Item is not null");
        }
    }

    /**
     * Checks that the item is null, if it is throw NullPointerException.
     * @param item Item to be checked if not null
     * @throws NullPointerException if item is null
     */
    private void isNotNull(Item item) throws NullPointerException{
        // if item is null, problem
        if (item == null) {
            throw new NullPointerException("Item is null");
        }
    }

    /**
     * Get the enchantment.
     * @return Adventurers enchantment
     */
    public Item getEnchantment() {
        return enchantment;
    }

    /**
     * Get the armour.
     * @return Adventurers armour
     */
    public Item getArmour() {
        return armour;
    }

    /**
     * Get the weapon.
     * @return Adventurers weapon
     */
    public Item getWeapon(){
        
        return weapon;
    }

    /**
     * Get the pay.
     * @return int of adventurers pay
     */
    public int getPay() {
        return pay;
    }

    /**
     * Increase the pay.
     * @param change int of amount to change Adventurers pay by
     */
    public void changePay(int change) {
        this.pay = pay + change;
    }

    /**
     * Get the cost.
     * @return int of Adventurers hiring cost
     */
    public int getCost() { return cost; }

    /**
     * Remove the enchantment Item.
     */
    public void removeEnchantment(){
        isNotNull(enchantment);
        decreaseStats(enchantment);
        enchantment = null;
    }

    /**
     * Remove the Armour Item.
     */
    public void removeArmour(){
        isNotNull(armour);
        decreaseStats(armour);
        armour = null;
    }

    /**
     * Remove the weapon Item.
     */
    public void removeWeapon(){
        isNotNull(weapon);
        decreaseStats(weapon);
        weapon = null;
        setDamageType(DamageType.SINGLE);
    }

    /**
     * Set the enchantment Item.
     * @param enchantment sets the enchantment item to this
     * @throws IllegalArgumentException if the item is not an enchantment
     */
    public void setEnchantment(Item enchantment) throws IllegalArgumentException{
        isNotNull(enchantment);
        isNull(this.enchantment);
        if (enchantment.type() != ItemType.ENCHANTMENT){
            throw new IllegalArgumentException("given Item is not an Enchantment");
        }
        this.enchantment = enchantment;
        increaseStats(enchantment);
    }

    /**
     * Set the Armour Item.
     * @param armour sets the Armour item to this
     * @throws IllegalArgumentException if the item is not an Armour
     */
    public void setArmour(Item armour) throws IllegalArgumentException{
        isNotNull(armour);
        isNull(this.armour);
        if (armour.type() != ItemType.ARMOUR){
            throw new IllegalArgumentException("given Item is not an Armour");
        }
        this.armour = armour;
        increaseStats(armour);
    }

    /**
     * Set the weapon Item.
     * @param weapon sets the weapon to this
     * @throws IllegalArgumentException if the item is not a weapon
     */
    public void setWeapon(Item weapon) throws IllegalArgumentException{
        isNotNull(weapon);
        isNull(this.weapon);
        if (weapon.type() != ItemType.WEAPON){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        setDamageType(weapon.damageType());
        this.weapon = weapon;
        increaseStats(weapon);
    }

    /**
     * Swaps the enchantment Item.
     * @param enchantment sets the enchantment to this
     * @return currentItem that the adventurer has
     * @throws IllegalArgumentException if either current enchantment or future enchantment is null
     */

    public Item swapEnchantment(Item enchantment) throws IllegalArgumentException{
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

    /**
     * Swaps the weapon Item.
     * @param weapon weapon to equip
     * @return Adventurers original equipped weapon
     * @throws IllegalArgumentException if either current weapon or future weapon is null
     */
    public Item swapWeapon(Item weapon) throws IllegalArgumentException{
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
    /**
     * Swaps the armour Item.
     * @param armour armour to equip
     * @return Adventurers original equipped armour
     * @throws IllegalArgumentException if either current armour or future armour is null
     */
    public Item swapArmour(Item armour) throws IllegalArgumentException{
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

    /**
     * Use a potion on the adventurer.
     * @param potion Item to use on the adventurer
     * @throws IllegalArgumentException if the potion passed in is not of ItemType.POTION
     */
    public void usePotion(Item potion) throws IllegalArgumentException{
        isNotNull(potion);
        if (potion.type() != ItemType.POTION){
            throw new IllegalArgumentException("given Item is not a potion");
        }
        increaseStats(potion);
    }

    /**
     * get the taunt of an adventurer.
     * @return adventurers taunt
     */
    public int getTaunt() {
        return Math.max(taunt, 0);
    }


}
