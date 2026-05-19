package seng201.team0.models;
import java.util.Map;
import java.util.Random;

/**
 * Randomly chooses the subchoices by the weighting given in the map.
 * For when a choice is picked that has a random outcome,
 * ie sneaking up on goblins might work or the goblins might be alerted.
 */
public class ChoiceRandom extends Choice implements RunnableEvent{
    private final Random rand;
    private final Map<Choice,Integer> subchoices;
    public ChoiceRandom(String title, int depthIncrement, Map<Choice,Integer> subchoices, String description, State state) {
        this.rand = state.getRand();
        this.subchoices = subchoices;
        super(title, depthIncrement, null, description, state);
    }

    /**
     * pick a random choice from the Map subchoices by weight and run the choice
     */
    @Override
    public void runEvent() {
        super.getState().getEncounterService().addAdventureDepth(super.getDepthIncrement());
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
