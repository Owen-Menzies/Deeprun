package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ChoiceFight extends Choice{

    private final int perceptionMonsterBonus;
    private final List<Creature> monsters;

    private final int rewardGold;
    private final int rewardGoldRandom;
    private final List<Item> rewardItems;
    private final Map<Item, Integer> rewardRandomItems;
    private Random rand;

    public ChoiceFight(String title, int depthIncrement, List<Choice> subchoices, String description,
                       int perceptionMonsterBonus, List<Creature> monsters,
                       int rewardGold, int rewardGoldRandom,
                       List<Item> rewardItems, Map<Item, Integer> rewardRandomItems, Random rand) {

        super(title, depthIncrement, subchoices, description);
        this.perceptionMonsterBonus = perceptionMonsterBonus;
        this.monsters = monsters;
        this.rewardGold = rewardGold;
        this.rewardGoldRandom = rewardGoldRandom;
        this.rewardItems = rewardItems;
        this.rewardRandomItems = rewardRandomItems;
    }

    public int getPerceptionMonsterBonus() {
        return perceptionMonsterBonus;
    }

    public List<Creature> getMonsters() {
        return monsters;
    }

    public int getRewardGold() {

        return (int) Math.abs(rand.nextGaussian()*rewardGoldRandom) + rewardGold;
    }



    public List<Item> getRewardItems() {

        if (rewardRandomItems.isEmpty()){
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
                tempList.add(item);
                return tempList;
            }
        }
        throw new RuntimeException("Could not generate rewardRandomItems");
//        return rewardItems;
    }


}
