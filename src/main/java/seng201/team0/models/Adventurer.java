package seng201.team0.models;

public class Adventurer extends Creature implements Object {

    private Item enchantment;
    private Item armour;
    private Item weapon;
    private final int pay;
//    Item nullItem = new Item(0,0,0,0,0,0,0,"Null","")

    public Adventurer(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType, int pay) {
        super(maxHealth, damage, perception, taunt, name, imagePath, damageType);
        this.pay = pay;
    }

    private void isNotNull(Item item) throws NullPointerException{
        // if item is not null, problem
        if (item != null) {
            throw new NullPointerException("Item is not null");
        }
    }
    private void isNull(Item item) throws NullPointerException{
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

    public void removeEnchantment(){
        enchantment = null;
    }
    
    public void removeArmour(){
        armour = null;
    }
    
    public void removeWeapon(){
        weapon = null;
    }

    public void setEnchantment(Item enchantment) throws IllegalArgumentException{
        isNull(enchantment);
        isNotNull(this.enchantment);
        if (enchantment.type() != ItemType.ENCHANTMENT){
            throw new IllegalArgumentException("given Item is not an Enchantment");
        }
        this.enchantment = enchantment;
    }

    public void setArmour(Item armour){
        isNull(armour);
        isNotNull(this.armour);
        if (armour.type() != ItemType.ARMOUR){
            throw new IllegalArgumentException("given Item is not an Armour");
        }
        this.armour = armour;
    }

    public void setWeapon(Item weapon){
        isNull(weapon);
        isNotNull(this.weapon);
        if (weapon.type() != ItemType.MELEE && weapon.type() != ItemType.RANGED){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        this.weapon = weapon;
    }

    public Item swapEnchantment(Item enchantment){
        isNull(this.enchantment);
        isNull(enchantment);
        if (enchantment.type() != ItemType.ENCHANTMENT){
            throw new IllegalArgumentException("given Item is not an Enchantment");
        }
        Item currentItem = this.enchantment;
        this.enchantment = enchantment;
        return currentItem;
    }

    public Item swapWeapon(Item weapon){
        isNull(this.weapon);
        isNull(weapon);
        if (weapon.type() != ItemType.MELEE && weapon.type() != ItemType.RANGED){
            throw new IllegalArgumentException("given Item is not a Weapon");
        }
        Item currentItem = this.weapon;
        this.weapon = weapon;
        return currentItem;
    }

    public Item swapArmour(Item armour){
        isNull(this.armour);
        isNull(armour);
        if (armour.type() != ItemType.ARMOUR){
            throw new IllegalArgumentException("given Item is not an Armour");
        }
        Item currentItem = this.armour;
        this.armour = armour;
        return currentItem;
    }



}
