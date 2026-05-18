package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ChoiceReward extends Choice implements RunnableEvent{
    private final int rewardGold;
    private final int rewardGoldRandom;
    private final List<Item> rewardItems;
    private final Map<Item, Integer> rewardRandomItems;
    private final Random rand;
    private final int score;

    public ChoiceReward(String title, int depthIncrement, List<Choice> subchoices, String description,
                        int rewardGold, int rewardGoldRandom, List<Item> rewardItems, Map<Item, Integer> rewardRandomItems,
                        State state, int score) {
        super(title, depthIncrement, subchoices, description,state);
        this.rewardGold = rewardGold;
        this.rewardGoldRandom = rewardGoldRandom;
        this.score = score;
        if (rewardItems == null){
            rewardItems = new ArrayList<>();
        }
        this.rewardItems = rewardItems;
        this.rewardRandomItems = rewardRandomItems;
        this.rand = state.getRand();
    }

    public int getRewardGold() {

        return (int) Math.abs(rand.nextGaussian()*rewardGoldRandom) + rewardGold;
    }



    public List<Item> getRewardItems() {

        if (rewardRandomItems == null || rewardRandomItems.isEmpty()){
            return rewardItems;
        }
        int totalWeight = 0;
        for(Integer i:rewardRandomItems.values()){
            totalWeight += i;
        }

        int itemIndex = rand.nextInt(totalWeight+1);
        for(Item item : rewardRandomItems.keySet()){
            itemIndex -= rewardRandomItems.get(item);
            if (itemIndex <= 0){
                List<Item> tempList = new ArrayList<>(rewardItems);
                if (item.name() != null){
//                    rewardItems.add(item);
                    tempList.add(item);

                }
//                return rewardItems;
                System.out.println("item = " + item);
                System.out.println("tempList = " + tempList);
                return tempList;
            }

        }
        throw new RuntimeException("Could not generate rewardRandomItems");
//        return rewardItems;
    }

    @Override
    public void runEvent() {
        super.getState().getAdventureService().getEncounterService().addScore(score);
        super.getState().startRewardScreen(getRewardGold(), getRewardItems());

    }

}
