package seng201.team0.models;

public class Adventurer extends Creature implements Object {
    public Adventurer(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType) {
        super(maxHealth, damage, perception, taunt, name, imagePath, damageType);
    }

}
