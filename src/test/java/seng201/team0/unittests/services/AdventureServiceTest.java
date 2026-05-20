package seng201.team0.unittests.services;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.services.AdventureService;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdventureServiceTest {
    private static State state;
    private final Biome biome = Biome.FOREST;
    private AdventureService adventureService;

    @BeforeEach
    void SetupTests(){
        state = new State();
        adventureService = new AdventureService(state,biome);
    }

    @Test
    void TestCreateAllEncounters(){
        adventureService.createAllEncounters();
    }
    @Test

    void TestGenerateNextEncounter(){
        assertEquals("Silk on the Road",adventureService.generateNextEncounter().getTitle());
    }
    @Test
    void TestPoints(){
        adventureService.addPoints(10);
        state.setDifficulty(Difficulty.NORMAL);
        assertEquals(15,adventureService.getPoints());
        state.setDifficulty(Difficulty.HARD);
        assertEquals(20,adventureService.getPoints());
    }
}
