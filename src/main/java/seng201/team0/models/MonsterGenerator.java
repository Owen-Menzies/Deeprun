package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;


public enum MonsterGenerator {
    // ── COMMONS ───────────────────────────────────────────────────────────
    GOBLIN(8, 2, 2, "Goblin", "", DamageType.SINGLE),
    GOBLIN_SHAMAN(6, 2, 3, "Goblin Shaman", "", DamageType.SINGLE),
    GOBLIN_BRUTE(14, 3, 1, "Goblin Brute", "", DamageType.SINGLE),
    SKELETON_ARCHER(10, 2, 5, "Skeleton Archer", "", DamageType.SINGLE),
    SKELETON_WARRIOR(12, 2, 2, "Skeleton Warrior", "", DamageType.SINGLE),
    RAT_SWARM(10, 1, 2, "Rat Swarm", "", DamageType.SPLASH_3),
    CAVE_BAT(5, 1, 6, "Cave Bat", "", DamageType.SINGLE),
    DIRE_WOLF(14, 3, 4, "Dire Wolf", "", DamageType.SINGLE),
    MUD_CRAB(16, 1, 1, "Mud Crab", "", DamageType.SINGLE),
    BANDIT(12, 3, 3, "Bandit", "", DamageType.SINGLE),
    BANDIT_ARCHER(8, 3, 6, "Bandit Archer", "", DamageType.SINGLE),
    SLIME(8, 1, 1, "Slime", "", DamageType.SPLASH_3),
    HARPY(10, 2, 5, "Harpy", "", DamageType.SINGLE),
    ZOMBIE(18, 2, 1, "Zombie", "", DamageType.SINGLE),
    PLAGUE_RAT(6, 1, 4, "Plague Rat", "", DamageType.SPLASH_3),
    SPIDER_SPIDERLING(4, 1, 3, "Spiderling", "", DamageType.SINGLE),
    SPIDER_WEB_SPINNER(7, 1, 4, "Web Spinner", "", DamageType.SINGLE),
    SPIDER_VENOM_SAC(10, 3, 3, "Venom Sac Spider", "", DamageType.SINGLE),
    SPIDER_JUMPER(7, 3, 7, "Jumping Spider", "", DamageType.SINGLE),

    // ── ELITES ────────────────────────────────────────────────────────────
    TROLL_SMASHER(28, 5, 1, "Troll Smasher", "", DamageType.SINGLE),
    OGRE(32, 6, 1, "Ogre", "", DamageType.SINGLE),
    WEREWOLF(28, 6, 4, "Werewolf", "", DamageType.SINGLE),
    DARK_MAGE(18, 7, 5, "Dark Mage", "", DamageType.SPLASH_3),
    GOLEM(36, 4, 1, "Golem", "", DamageType.SINGLE),
    WYVERN(30, 6, 4, "Wyvern", "", DamageType.SINGLE),
    BONE_COLOSSUS(38, 5, 2, "Bone Colossus", "", DamageType.SPLASH_3),
    SPIDER_MATRIARCH(28, 5, 5, "Spider Matriarch", "", DamageType.SPLASH_3),
    SPIDER_BROODMOTHER(20, 4, 3, "Broodmother", "", DamageType.SPLASH_3),

    // ── BOSSES ────────────────────────────────────────────────────────────
    ANCIENT_DRAGON(80, 14, 5, "Ancient Dragon", "", DamageType.SPLASH_5),
    MORDECAI_THE_WICKED(55, 13, 7, "Mordecai the Wicked", "", DamageType.SPLASH_5),
    ARACHNIS_THE_VAST(70, 11, 6, "Arachnis the Vast", "", DamageType.SPLASH_5);

    final int maxHealth;
    final int damage;
    final int perception;
    final String name;
    final String imagePath;
    final DamageType damageType;

    MonsterGenerator(int maxHealth, int damage, int perception, String name, String imagePath, DamageType damageType) {
        this.maxHealth = maxHealth;
        this.damage = damage;
        this.perception = perception;
        this.name = name;
        this.imagePath = imagePath;
        this.damageType = damageType;
    }


    public Creature getMonster() {
            return new Creature(maxHealth,damage,perception,name,imagePath,damageType);
        }
    public List<Creature> getMonster(int quantity) {
        List<Creature> monsters = new ArrayList<>();

        // generate a random
        Creature creature;
        for (int i = 0; i < quantity; i++) {
            creature = new Creature(maxHealth,damage,perception,name,imagePath,damageType);

            monsters.add(creature);



        }
        return monsters;
    }
}

