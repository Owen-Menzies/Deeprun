package seng201.team0.models;

/**
 * Class of Creatures, includes monsters and Adventurers,
 * Creatures can participate in combat.
 */
public class Creature {
    private int maxHealth;
    private int currentHealth;
    private int damage;
    private int perception;

    private String name;
    private DamageType damageType;

    /**
     * A creature, which can either be an Adventurer or a monster.
     * participates in fights and can die.
     * @param maxHealth maximum health the creature can have. Will start fights with this much.
     *                  currentHealth is set to maxHealth when created.
     * @param damage the amount of base damage the creature does.
     * @param perception the base perception of the creature.
     * @param name the name of the creature
     * @param damageType the damage type of the creature, dictates which targets are hit by each attack
     */
    public Creature(int maxHealth, int damage, int perception, String name, DamageType damageType) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.damage = damage;
        this.perception = perception;

        this.name = name;
        this.damageType = damageType;
    }



    public void isValid(int initial, int delta) throws IllegalArgumentException {
        // check if subtracting delta from initial would make initial negative
        if(delta>initial){
            throw new IllegalArgumentException("Value removed would make value negative");
        }
        // check if delta is negative
        isValid(delta);


    }
    // Overloading
    public void isValid(int delta) throws IllegalArgumentException {
        // check if delta is negative
        if(delta < 0){
            throw new IllegalArgumentException("Value added/removed should not be negative");
        }

    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getDamage() {
        return damage;
    }

    public int getPerception() {
        return perception;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) { this.name = name; }


    public DamageType getDamageType() {
        return damageType;
    }



    public void addPerception(int perception) {
        isValid(perception);
        this.perception += perception;
    }

    public void subtractPerception(int perception){
        isValid(this.perception,perception);
        this.perception -= perception;
    }

    public void addDamage(int damage) {
        isValid(damage);
        this.damage += damage;
    }

    public void subtractDamage(int damage){
        isValid(this.damage,damage);
        this.damage -= damage;
    }


    public void addMaxHealth(int maxHealth) {
        isValid(maxHealth);
        this.maxHealth += maxHealth;
    }

    /**
     * Decrease the max health of a creature, and the current health if it would be above the new max health.
     * @param maxHealth amount to increase
     * @throws IllegalArgumentException if it would make the new max health less than or equal to 0
     */
    public void subtractMaxHealth(int maxHealth) throws IllegalArgumentException {
        if (this.maxHealth - maxHealth <= 0) {
            throw new IllegalArgumentException("This delta of maxHealth would make maxHealth = 0 or negative");
        }
        this.maxHealth -= maxHealth;
        if (this.maxHealth < currentHealth) {
            currentHealth = this.maxHealth;
        }
    }

    public void setDamageType(DamageType damageType) {
        this.damageType = damageType;
    }

    /**
     * Damage a creature by an amount, and check if its now dead.
     * @param dealt amount of damage to deal
     * @return true if creature is now dead, else false
     */
    public boolean takeDamage(int dealt){
        if (currentHealth <= dealt){
            currentHealth = 0;
            return true;
        }
        currentHealth -= dealt;
        return false;
    }

    /**
     * Heal the Creature the given damage, up to their max health.
     * @param heal int amount to heal
     */
    public void healDamage(int heal){
        currentHealth += heal;
        if (currentHealth > maxHealth){
            currentHealth = maxHealth;
        }

    }
    public void healToFull() {
        this.currentHealth = this.maxHealth;
    }

    @Override
    public String toString() {
        return "Creature(MaxHealth:"+ maxHealth + " Damage:"+damage+" Perception:"+perception+" Name:"+name;
    }
}
