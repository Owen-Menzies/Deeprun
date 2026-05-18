package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;


public enum MonsterGenerator {
    // ── COMMONS ───────────────────────────────────────────────────────────
    GOBLIN(15, 2, 8, "Goblin", "", DamageType.SINGLE),
    GOBLIN_SHAMAN(11, 2, 12, "Goblin Shaman", "", DamageType.SINGLE),
    GOBLIN_BRUTE(28, 5, 4, "Goblin Brute", "", DamageType.SINGLE),
    SKELETON_ARCHER(20, 2, 20, "Skeleton Archer", "", DamageType.SINGLE),
    SKELETON_WARRIOR(24, 2, 8, "Skeleton Warrior", "", DamageType.SINGLE),
    RAT_SWARM(20, 1, 8, "Rat Swarm", "", DamageType.SPLASH_3),
    CAVE_BAT(10, 1, 24, "Cave Bat", "", DamageType.SINGLE),
    DIRE_WOLF(28, 5, 16, "Dire Wolf", "", DamageType.SINGLE),
    MUD_CRAB(31, 1, 4, "Mud Crab", "", DamageType.SINGLE),
    BANDIT(24, 5, 12, "Bandit", "", DamageType.SINGLE),
    BANDIT_ARCHER(15, 5, 24, "Bandit Archer", "", DamageType.SINGLE),
    SLIME(15, 1, 4, "Slime", "", DamageType.SPLASH_3),
    HARPY(20, 2, 20, "Harpy", "", DamageType.SINGLE),
    ZOMBIE(35, 2, 4, "Zombie", "", DamageType.SINGLE),
    PLAGUE_RAT(11, 1, 16, "Plague Rat", "", DamageType.SPLASH_3),
    SPIDER_SPIDERLING(8, 1, 12, "Spiderling", "", DamageType.SINGLE),
    SPIDER_WEB_SPINNER(14, 1, 16, "Web Spinner", "", DamageType.SINGLE),
    SPIDER_VENOM_SAC(20, 5, 12, "Venom Sac Spider", "", DamageType.SINGLE),
    SPIDER_JUMPER(14, 5, 28, "Jumping Spider", "", DamageType.SINGLE),

    // ── ELITES ────────────────────────────────────────────────────────────
    TROLL_SMASHER(55, 7, 4, "Troll Smasher", "", DamageType.SINGLE),
    OGRE(63, 8, 4, "Ogre", "", DamageType.SINGLE),
    WEREWOLF(55, 8, 16, "Werewolf", "", DamageType.SINGLE),
    DARK_MAGE(35, 10, 20, "Dark Mage", "", DamageType.SPLASH_3),
    GOLEM(70, 6, 4, "Golem", "", DamageType.SINGLE),
    WYVERN(59, 8, 16, "Wyvern", "", DamageType.SINGLE),
    BONE_COLOSSUS(74, 7, 8, "Bone Colossus", "", DamageType.SPLASH_3),
    SPIDER_MATRIARCH(55, 7, 20, "Spider Matriarch", "", DamageType.SPLASH_3),
    SPIDER_BROODMOTHER(39, 6, 12, "Broodmother", "", DamageType.SPLASH_3),

    // ── BOSSES ────────────────────────────────────────────────────────────
    ANCIENT_DRAGON(157, 20, 20, "Ancient Dragon", "", DamageType.SPLASH_5),
    MORDECAI_THE_WICKED(108, 19, 28, "Mordecai the Wicked", "", DamageType.SPLASH_5),
    ARACHNIS_THE_VAST(137, 16, 24, "Arachnis the Vast", "", DamageType.SPLASH_5);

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

