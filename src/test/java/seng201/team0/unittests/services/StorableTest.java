package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.DamageType;
import seng201.team0.models.Storable;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StorableTest {
    private Storable party;
    private List<Adventurer> adventurers;
    int maxHealth = 1;
    int damage = 1;
    int perception = 1;
    int taunt = 1;
    int pay = 1 ;
    String name = "John";
    String imagePath = "";
    DamageType damageType = DamageType.SINGLE;


    Adventurer a1 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
    Adventurer a2 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
    Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
    Adventurer a4 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
    Adventurer a5 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);


    @BeforeEach
    public void setupTest() {

        party = new Storable(5);
        adventurers = new ArrayList<>(List.of(a1,a2));

        party.addObject(a1);
        party.addObject(a2);
    }

    @Test
    void testGetParty() {
        assertEquals(adventurers,party.getObjects());
    }
    @Test
    void testGetPartyIndex(){
        assertEquals(adventurers.get(1),party.getObject(1));
    }
    @Test
    void testAddToParty(){
        Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
        adventurers.add(a3);
        party.addObject(a3);
        assertEquals(adventurers,party.getObjects());
    }
    @Test
    void testAddToPartyIndex(){
        Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
        adventurers.set(1,a3);
        party.addObject(a3,1);
        assertEquals(adventurers,party.getObjects());
    }
    @Test
    void testRemoveAdventurer(){
        adventurers.removeLast();
        party.removeObject(1);
        assertEquals(adventurers,party.getObjects());
    }
    @Test
    void testOutOfRange(){
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(2));
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(-1));
        party.addObject(a3);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(3));
        assertEquals(a3,party.getObject(2));
        party.addObject(a4);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(4));
        party.addObject(a5);
        assertEquals(a5,party.getObject(4));
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(5));
        Adventurer a6 = new Adventurer(maxHealth,damage,perception,taunt,name,imagePath,damageType,pay);
        assertThrows(IndexOutOfBoundsException.class, () -> party.addObject(a6));

    }
    @Test
    void testSwapAdventurer(){
        assertEquals(a1,party.swapObject(0,a3));
        assertEquals(a3,party.getObject(0));
    }
    @Test
    void testSize() throws Exception{
        java.lang.reflect.Field field = Storable.class.getDeclaredField("size");
        field.setAccessible(true);
        int size = (int) field.get(party);

        assertEquals(2,size);
        party.addObject(a3);
        int sizeAfter = (int) field.get(party);


        assertEquals(3,sizeAfter);
        party.removeObject(0);
        int size2 = (int) field.get(party);
        assertEquals(2,size2);


    }

}
