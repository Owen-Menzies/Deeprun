package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;


public enum MonsterGenerator {
    GOBLIN(10, 2, 2, 2, "Goblin", "", DamageType.SINGLE),
    GOBLIN_SHAMAN(8, 4, 3, 1, "Goblin Shaman", "", DamageType.SINGLE),
    GOBLIN_BRUTE(20, 5, 1, 5, "Goblin Brute", "", DamageType.SINGLE),
    SKELETON_ARCHER(12, 3, 5, 1, "Skeleton Archer", "", DamageType.SINGLE),
    TROLL_SMASHER(40, 8, 1, 4, "Troll Smasher", "", DamageType.SINGLE),
    RAT_SWARM(15, 2, 2, 1, "Rat Swarm", "", DamageType.SPLASH_3);

    final int maxHealth;
    final int damage;
    final int perception;
    final int taunt;
    final String name;
    final String imagePath;
    final DamageType damageType;

    MonsterGenerator(int maxHealth, int damage, int perception, int taunt, String name, String imagePath, DamageType damageType) {
        this.maxHealth = maxHealth;
        this.damage = damage;
        this.perception = perception;
        this.taunt = taunt;
        this.name = name;
        this.imagePath = imagePath;
        this.damageType = damageType;
    }


    public Creature getMonster() {
            return new Creature(maxHealth,damage,perception,taunt,name,imagePath,damageType);
        }
    public List<Creature> getMonster(int quantity) {
        List<Creature> monsters = new ArrayList<>();
        Creature creature = new Creature(maxHealth,damage,perception,taunt,name,imagePath,damageType);
        for (int i = 0; i < quantity; i++) {
            monsters.add(creature);


        }
        return monsters;
    }
}

