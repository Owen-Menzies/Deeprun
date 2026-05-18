package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import seng201.team0.models.ChoiceReward;
import seng201.team0.models.ItemGenerator;
import seng201.team0.models.State;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;


public class ChoiceRewardTest {
    private final State state = new State(true);
    private final ItemGenerator itemGenerator = new ItemGenerator(state.getRand());
    private ChoiceReward choiceReward;

    @BeforeEach
    void SetupTests(){
        choiceReward = new ChoiceReward(
                "a", 3, null,
                "b",
                40, 40, List.of(itemGenerator.generateItem()), Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14);

    }
    // also tests ItemGenerator
    @RepeatedTest(1000)
    void testGetRewardItems(){
        assertDoesNotThrow(() -> choiceReward.getRewardItems());

    }
}
