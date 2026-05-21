package seng201.team0.models;
import java.util.Map;
import java.util.Random;

/**
 * Randomly chooses the subchoices by the weighting given in the map.
 * For when a choice is picked that has a random outcome,
 * ie sneaking up on goblins might work or the goblins might be alerted.
 */
public class ChoiceRandom extends Choice {
    private final Random rand;
    private final Map<Choice,Integer> subchoices;

    /**
     * Picks a random subchoice from the Map subchoices.
     * @param title the label for the option to be picked.
     * @param depthIncrement how much the choice progresses the game state.
     * @param subchoices the Map of different options that will be randomly chosen from.
     *                   key of Choice, value of Integer, value is the weight of how likely the
     *                   specific option is to be chosen.
     * @param state the game state.
     */
    public ChoiceRandom(String title, int depthIncrement, Map<Choice,Integer> subchoices, State state) {
        this.rand = state.getRand();
        this.subchoices = subchoices;
        super(title, depthIncrement, null, null, state);
    }

    /**
     * pick a random choice from the Map subchoices by weight and run the choice.
     */
    @Override
    public void runEvent() {
        super.getState().getAdventureService().addAdventureDepth(super.getDepthIncrement());
        int totalChance = 0;
        for (Integer i : subchoices.values()){
            totalChance += i;
        }
        int roll = rand.nextInt(totalChance+1);
        Choice selectedChoice = null;
        for (Choice choice : subchoices.keySet()){
            roll -= subchoices.get(choice);
            if (roll <= 0){
                selectedChoice = choice;
                break;
            }
        }

        assert selectedChoice != null;
        selectedChoice.runEvent();


    }
}
