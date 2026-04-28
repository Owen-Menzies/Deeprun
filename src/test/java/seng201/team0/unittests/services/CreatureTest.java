package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Creature;
import seng201.team0.models.DamageType;
import seng201.team0.models.Storable;

import static org.junit.jupiter.api.Assertions.*;

public class CreatureTest {
    private int maxHealth = 10;
    private int damage = 5;
    private int perception = 2;
    private int taunt = 2;
    private String name = "Test";
    private String imagePath = "Test";
    private DamageType damageType = DamageType.SINGLE;
    private Creature creature;

    @BeforeEach
    public void setUpTest(){
        creature = new Creature(maxHealth,damage,perception,taunt,name,imagePath,damageType);

    }

    @Test
    public void testDamageCreature(){
        boolean isDead;
        assertEquals(10, creature.getCurrentHealth());
        isDead = creature.takeDamage(5);
        assertFalse(isDead);
        assertEquals(5,creature.getCurrentHealth());
        creature.healDamage(2);
        assertEquals(7,creature.getCurrentHealth());
        isDead = creature.takeDamage(10);
        assertTrue(isDead);
    }
    @Test
    public void testHealDamage(){
        creature.takeDamage(5);
        assertEquals(5, creature.getCurrentHealth());
        creature.healDamage(3);
        assertEquals(8,creature.getCurrentHealth());
        creature.healDamage(5);
        assertEquals(10, creature.getCurrentHealth());

    }
    @Test public void testSubtractMaxHealth(){
        assertEquals(10, creature.getCurrentHealth());
        creature.subtractMaxHealth(5);
        assertEquals(5,creature.getMaxHealth());
        assertEquals(5, creature.getCurrentHealth());
        creature.addMaxHealth(2);
        assertEquals(5,creature.getCurrentHealth());
        creature.healDamage(3);
        assertEquals(7,creature.getCurrentHealth());

    }
    @Test
    public void testIsValid(){
        assertThrows(IllegalArgumentException.class,() -> creature.subtractPerception(3));
        assertDoesNotThrow(() -> creature.subtractPerception(2));
        assertEquals(0,creature.getPerception());

        assertThrows(IllegalArgumentException.class,() -> creature.subtractPerception(-1));
        assertThrows(IllegalArgumentException.class,() -> creature.addPerception(-1));

    }
    @Test public void testMaxHealthThrows(){
        // check if max health throws an illegal argument exception
        assertThrows(IllegalArgumentException.class, () -> creature.subtractMaxHealth(10));
        assertDoesNotThrow(() -> creature.subtractMaxHealth(9));
        assertEquals(1, creature.getMaxHealth());
        creature.addMaxHealth(9);
        creature.healDamage(9);
    }

}
