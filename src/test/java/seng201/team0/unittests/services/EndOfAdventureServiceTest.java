package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.DamageType;
import seng201.team0.models.State;
import seng201.team0.models.Storable;
import seng201.team0.services.EndOfAdventureService;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EndOfAdventureServiceTest {
    private EndOfAdventureService endOfAdventureService;
    State state;
    final int maxHealth = 1;
    final int damage = 1;
    final int perception = 9;
    final int taunt = 1;
    final int pay = 1 ;
    final int cost = 1;
    static Random rand;
    final String name = "John";
    final DamageType damageType = DamageType.SINGLE;
    private Storable party = new Storable(5);
    final Adventurer a1 = new Adventurer(maxHealth,damage,perception,taunt,name+"1", damageType,pay,cost);
    final Adventurer a2 = new Adventurer(maxHealth,damage,perception,taunt,name+"2", damageType,pay,cost);
    final Adventurer a3 = new Adventurer(maxHealth,damage,perception,taunt,name+"3", damageType,pay,cost);
    final Adventurer a4 = new Adventurer(maxHealth,damage,perception,taunt,name+"4", damageType,pay,cost);
    final Adventurer a5 = new Adventurer(maxHealth,damage,perception,taunt,name+"5", damageType,pay,cost);
    @BeforeAll
    static void setUpALl(){
        rand = new Random(1);
    }
    @BeforeEach
    void setUpEndOfAdventureServiceTest(){
        party.addObject(a1);
        party.addObject(a2);
        party.addObject(a3);
        party.addObject(a4);
        party.addObject(a5);

    }
    // repeat exact amount to explore every path
    @RepeatedTest(7592)
    void testAllBranches(){
        state = new State(party, rand);
        endOfAdventureService = new EndOfAdventureService(state);
        endOfAdventureService.afterAdventureEvent();
        assertEquals(String.class,endOfAdventureService.getMessage().getClass());
    }

    @Test
    void testConstructor(){
        state = new State(party,new Random(1));
        endOfAdventureService = new EndOfAdventureService(state);
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("John4 has gained 1 perception from their experiences",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("John3 has gained 1 perception from their experiences",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("John1 has gained 1 taunt from their experiences",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("John1 has decided to retire from the guild",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());
        endOfAdventureService.afterAdventureEvent();
    }


    @Test
    void testEmptyParty(){
        party = new Storable(5);
        state = new State(party);
        endOfAdventureService = new EndOfAdventureService(state);
        endOfAdventureService.afterAdventureEvent();
        assertEquals("",endOfAdventureService.getMessage());

    }
}
