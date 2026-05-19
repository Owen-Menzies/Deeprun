package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.DamageType;
import seng201.team0.models.State;
import seng201.team0.models.Storable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Counter implementation
 * @author seng201 teaching team
 */
class StateTest {
    private State stateTest;
    private Storable party;
    private List<Adventurer> adventurers;
    int maxHealth = 5;
    int damage = 1;
    int perception = 1;
    int taunt = 1;
    int pay = 1 ;
    int cost = 1;
    String name = "John";
    String imagePath = "";
    DamageType damageType = DamageType.SINGLE;


    Adventurer a1 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay,cost);
    Adventurer a2 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay,cost);
    Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay,cost);
    Adventurer a4 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay,cost);
    Adventurer a5 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay,cost);
    Adventurer a6 = new Adventurer(maxHealth,damage,perception,taunt,"Steve",imagePath,damageType,pay,cost);

    /**
     * Setup before each test, we create two objects, one an actual
     * instance of our CounterService class, and another a mocked version
     * that has overridden methods.
     */
    @BeforeEach
    public void setupTest() {
        // Use CounterService directly
        party = new Storable(5);
        party.addObject(a1);
        party.addObject(a2);
        party.addObject(a3);
        party.addObject(a4);
        party.addObject(a5);
        stateTest = new State(party);
    }

    /**
     * Test incrementing the counter by one, normal JUnit test
     */
    @Test
    void testCheckDeaths() {
        a1.takeDamage(100);
        stateTest.checkDeaths();
        assertThrows(IndexOutOfBoundsException.class, () ->stateTest.getParty().getObject(4));

    }

    @Test
    void testHealEntirePartyFull() {
        a1.takeDamage(4);
        a2.takeDamage(3);
        a3.takeDamage(2);
        a4.takeDamage(1);
        stateTest.healEntirePartyFull();
        assertEquals(5,a1.getCurrentHealth());
        assertEquals(5,a2.getCurrentHealth());
        assertEquals(5,a3.getCurrentHealth());
        assertEquals(5,a4.getCurrentHealth());
        assertEquals(5,a5.getCurrentHealth());

    }
    @Test
    void testSwapAdventurers() {

        stateTest.swapAdventurers(3,a6);
        assertEquals(a6, (Adventurer) stateTest.getAdventurer(3));
        stateTest.removeAdventurerFromParty(3);
        stateTest.removeAdventurerFromParty(3);
        assertFalse(stateTest.swapAdventurers(4, a6));
    }
    @Test
    void testSpendGold(){
        stateTest.setGold(1000);
        assertEquals(1000,stateTest.getGold());
        assertFalse(stateTest.spendGold(100000));
        stateTest.spendGold(100);
        assertEquals(900,stateTest.getGold());
    }

}
