package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * For rewarding the player when they do something worth rewards.
 * i.e. winning a fight or selecting certain options in an encounter.
 * Non-deterministic.
 */
public class ChoiceReward extends Choice {
    private final int rewardGold;
    private final int rewardGoldRandom;
    private final List<Item> rewardItems;
    private final Map<Item, Integer> rewardRandomItems;
    private final Random rand;
    private final int points;

    /**
     * Creates a ChoiceReward object that, when executed through runEvent, starts the RewardScreen to reward the player.
     * @param title title displayed
     * @param depthIncrement Change the game state by increasing the depth of the encounterService
     * @param subchoices A List of subchoices for potential future subsequent choices
     * @param description A description of why the player got the reward, can be empty
     * @param rewardGold A guaranteed amount of gold to be added to the players total
     * @param rewardGoldRandom A random amount of gold to be added to the players total
     *                        by a non-negative standard Gaussian distribution, scaled by rewardGoldRandom
     * @param rewardItems Guaranteed items for the player to be given
     * @param rewardRandomItems Random items for the player to be given. One will be selected
     *                          from the Map rewardRandomItems, no item will be given if the Item is the null Item
     * @param state the current state of the game
     * @param points An amount of points to be added to the total of the adventure, in the encounterService
     */
    public ChoiceReward(String title, int depthIncrement, List<Choice> subchoices, String description,
                        int rewardGold, int rewardGoldRandom, List<Item> rewardItems, Map<Item, Integer> rewardRandomItems,
                        State state, int points) {
        super(title, depthIncrement, subchoices, description,state);
        this.rewardGold = rewardGold;
        this.rewardGoldRandom = rewardGoldRandom;
        this.points = points;
        // ensure that reward items is set else set it to an empty list
        if (rewardItems == null){
            rewardItems = new ArrayList<>();
        }
        this.rewardItems = rewardItems;
        this.rewardRandomItems = rewardRandomItems;
        this.rand = state.getRand();
    }

    /**
     * Generate a random amount of gold, from a non-negative Gaussian distribution.
     * @return amount of gold generated
     */
    public int getRewardGold() {
        // return the total amount of gold with a Gaussian distribution
        return (int) Math.abs(rand.nextGaussian()*rewardGoldRandom) + rewardGold;
    }


    /**
     * return a List of Items to be used as a reward. Items in rewardItems are guaranteed,
     * 1 item from rewardRandomItems will be picked, and if it is the null item, it will not be
     * added to the list.
     * @return List of Items to be added to the player's inventory
     */
    public List<Item> getRewardItems() {
        // if there are no random rewards, return the static rewards
        if (rewardRandomItems == null || rewardRandomItems.isEmpty()){
            return rewardItems;
        }
        // find the total weight
        int totalWeight = 0;
        for(Integer i:rewardRandomItems.values()){
            totalWeight += i;
        }
        // roll a random item
        int itemIndex = rand.nextInt(totalWeight+1);
        for(Item item : rewardRandomItems.keySet()){
            itemIndex -= rewardRandomItems.get(item);
            if (itemIndex <= 0){
                List<Item> tempList = new ArrayList<>(rewardItems);
                // check if the item is not the null item and if it is not then add it
                if (item.name() != null){
                    tempList.add(item);

                }
                return tempList;
            }

        }
        // should never get here
        throw new RuntimeException("Could not generate rewardRandomItems");
    }

    // add the score and start the reward screen

    /**
     * Change the game state by incrementing depth and adding the individual encounters points score
     * and open the reward screen with the rewards.
     */
    @Override
    public void runEvent() {
        super.getState().getAdventureService().addAdventureDepth(super.getDepthIncrement());
        super.getState().getAdventureService().addPoints(points);
        super.getState().startRewardScreen(getRewardGold(), getRewardItems(), getDescription());

    }

}
