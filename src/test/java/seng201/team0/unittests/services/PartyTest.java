package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Party;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PartyTest {
    private Party party;
    private List<Adventurer> adventurers;

    Adventurer a1 = new Adventurer();
    Adventurer a2 = new Adventurer();
    Adventurer a3 = new Adventurer();
    Adventurer a4 = new Adventurer();
    Adventurer a5 = new Adventurer();

    @BeforeEach
    public void setupTest() {

        party = new Party();
        adventurers = new ArrayList<>(List.of(a1,a2));

        party.addAdventurerToParty(a1);
        party.addAdventurerToParty(a2);
    }

    @Test
    void testGetParty() {
        assertEquals(adventurers,party.getParty());
    }
    @Test
    void testGetPartyIndex(){
        assertEquals(adventurers.get(1),party.getParty(1));
    }
    @Test
    void testAddToParty(){
        Adventurer a3 = new Adventurer();
        adventurers.add(a3);
        party.addAdventurerToParty(a3);
        assertEquals(adventurers,party.getParty());
    }
    @Test
    void testAddToPartyIndex(){
        Adventurer a3 = new Adventurer();
        adventurers.set(1,a3);
        party.addAdventurerToParty(a3,1);
        assertEquals(adventurers,party.getParty());
    }
    @Test
    void testRemoveAdventurer(){
        adventurers.removeLast();
        party.removeAdventurer(1);
        assertEquals(adventurers,party.getParty());
    }
    @Test
    void testOutOfRange(){
        assertThrows(IndexOutOfBoundsException.class, () -> party.getParty(2));
        assertThrows(IndexOutOfBoundsException.class, () -> party.getParty(-1));
        party.addAdventurerToParty(a3);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getParty(3));
        assertEquals(a3,party.getParty(2));
        party.addAdventurerToParty(a4);
        assertThrows(IndexOutOfBoundsException.class, () -> party.getParty(4));
        party.addAdventurerToParty(a5);
        assertEquals(a5,party.getParty(4));
        assertThrows(IndexOutOfBoundsException.class, () -> party.getParty(5));
        Adventurer a6 = new Adventurer();
        assertThrows(IndexOutOfBoundsException.class, () -> party.addAdventurerToParty(a6));

    }
    @Test
    void testSwapAdventurer(){
        assertEquals(a1,party.swapAdventurer(0,a3));
        assertEquals(a3,party.getParty(0));
    }

}
