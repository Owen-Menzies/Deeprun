package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.State;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test Counter implementation
 * @author seng201 teaching team
 */
class StateTest {
    private State stateTest;

    /**
     * Setup before each test, we create two objects, one an actual
     * instance of our CounterService class, and another a mocked version
     * that has overridden methods.
     */
    @BeforeEach
    public void setupTest() {
        // Use CounterService directly
        stateTest = new State();
    }

    /**
     * Test incrementing the counter by one, normal JUnit test
     */
    @Test
    void testAddGold() {
        assertEquals(0,stateTest.getGold());


    }

}
