package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Storable;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StorableTest {
    private Storable party;
    private List<Adventurer> adventurers;

    Adventurer a1 = new Adventurer();
    Adventurer a2 = new Adventurer();
    Adventurer a3 = new Adventurer();
    Adventurer a4 = new Adventurer();
    Adventurer a5 = new Adventurer();

    @BeforeEach
    public void setupTest() {

        party = new Storable(5);
        adventurers = new ArrayList<>(List.of(a1,a2));

        party.addObjectToStorage(a1);
        party.addObjectToStorage(a2);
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
        Adventurer a3 = new Adventurer();
        adventurers.add(a3);
        party.addObjectToStorage(a3);
        assertEquals(adventurers,party.getObjects());
    }
    @Test
    void testAddToPartyIndex(){
        Adventurer a3 = new Adventurer();
        adventurers.set(1,a3);
        party.addObjectToStorage(a3,1);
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
        party.addObjectToStorage(a3);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(3));
        assertEquals(a3,party.getObject(2));
        party.addObjectToStorage(a4);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(4));
        party.addObjectToStorage(a5);
        assertEquals(a5,party.getObject(4));
        assertThrows(IndexOutOfBoundsException.class, () -> party.getObject(5));
        Adventurer a6 = new Adventurer();
        assertThrows(IndexOutOfBoundsException.class, () -> party.addObjectToStorage(a6));

    }
    @Test
    void testSwapAdventurer(){
        assertEquals(a1,party.swapObject(0,a3));
        assertEquals(a3,party.getObject(0));
    }

}
