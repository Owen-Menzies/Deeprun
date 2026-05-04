package seng201.team0.models;

import java.util.Optional;
import java.util.Random;

public class Creature {
    private int maxHealth;
    private int currentHealth;
    private int damage;
    private int perception;
    private int taunt;
    private final String name;
    private final String imagePath;
    private DamageType damageType;


    private static final int MAXHEALTHRANGE = 11;
    private static final int DAMAGERANGE = 11;
    private static final int PERCEPTIONRANGE = 11;
    private static final int TAUNTRANGE = 11;


    public Creature(int seed) {
        Random rand = new Random(seed);

        this.maxHealth = rand.nextInt(1,MAXHEALTHRANGE) ;
        this.damage = rand.nextInt(1,DAMAGERANGE);
        this.perception = rand.nextInt(1,PERCEPTIONRANGE);
        this.taunt = rand.nextInt(1,TAUNTRANGE);
        name = "Random Monster";
        imagePath = "";
        damageType = DamageType.SINGLE;
    }

    public Creature(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.damage = damage;
        this.perception = perception;
        this.taunt = taunt;
        this.name = name;
        this.imagePath = imagePath;
        this.damageType = damageType;
    }



    private void isValid(int initial,int delta) throws IllegalArgumentException {
        // check if subtracting delta from initial would make initial negative
        if(delta>initial){
            throw new IllegalArgumentException("Value removed would make value negative");
        }
        // check if delta is negative
        isValid(delta);


    }
    // Overloading
    private void isValid(int delta) throws IllegalArgumentException {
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

    public int getTaunt() {
        return taunt;
    }

    public String getName() {
        return name;
    }

    public String getImagePath() {
        return imagePath;
    }

    public DamageType getDamageType() {
        return damageType;
    }

    public void setPerception(int perception) {
        this.perception = perception;
    }

    public void addTaunt(int taunt) {
        isValid(taunt);
        this.taunt += taunt;
    }

    public void subtractTaunt(int taunt){
        isValid(this.taunt,taunt);
        this.taunt -= taunt;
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

    public void subtractMaxHealth(int maxHealth) throws IllegalArgumentException{
        isValid(this.maxHealth,maxHealth);
        if (this.maxHealth == maxHealth){
            throw new IllegalArgumentException("This delta of maxHealth would make maxHealth = 0");
        }
        this.maxHealth -= maxHealth;
        if (this.maxHealth < currentHealth){
            currentHealth = maxHealth;
        }
    }

    public void setDamageType(DamageType damageType) {
        this.damageType = damageType;
    }

    public boolean takeDamage(int dealt){
        if (currentHealth <= dealt){
            currentHealth = 0;
            return true;
        }
        currentHealth -= dealt;
        return false;
    }

    public void healDamage(int heal){
        currentHealth += heal;
        if (currentHealth > maxHealth){
            currentHealth = maxHealth;
        }

    }

    @Override
    public String toString() {
        return "Creature(MaxHealth:"+ maxHealth + " Damage:"+damage+" Perception:"+perception+" Taunt:"+taunt;
    }
}
