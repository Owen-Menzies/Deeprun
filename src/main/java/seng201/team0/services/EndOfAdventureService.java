package seng201.team0.services;

import seng201.team0.gui.EndOfAdventureScreenController;
import seng201.team0.models.Adventurer;
import seng201.team0.models.State;

/**
 * Holds the logic for EndOfAdventureController, running the stat
 * increases and decreases.
 */
public class EndOfAdventureService {
    State state;
    EndOfAdventureScreenController endOfAdventureScreenController;

    private static final int RETIREMENT_CHANCE = 5;
    private static final int STAT_DECREASE_CHANCE = 15;
    private static final int STAT_INCREASE_CHANCE = 35;

    /**
     * Set up and call the afterAdventureEvent to run events
     * @param state the current state of the game
     * @param endOfAdventureScreenController the display for the user to see the changes
     */
    public EndOfAdventureService(State state, EndOfAdventureScreenController endOfAdventureScreenController) {
        this.state = state;
        this.endOfAdventureScreenController = endOfAdventureScreenController;
        afterAdventureEvent();

    }

    /**
     * Randomizes whether the player receives an after adventure event or either a random adventurer retiring, a
     * random adventurers stat decrease, and a random adventurers stat increasing.
     */

    public void afterAdventureEvent() {

        if (state.getPartySize() == 0){
            return;
        }
        int chance = state.getRand().nextInt(100);
        if (chance < RETIREMENT_CHANCE && state.getPartySize() != 1) {
            GuildService guildService = new GuildService(state, state.getGuild());
            int index = state.getRand().nextInt(state.getPartySize());
            endOfAdventureScreenController.setGeneralLabel(state.getAdventurer(index).getName()+" has decided to retire from the guild");
            guildService.retireAdventurer(index, 6);
        } else if (chance < STAT_DECREASE_CHANCE) {
            int index = state.getRand().nextInt(state.getPartySize());
            decreaseRandomStat(state.getAdventurer(index));
        } else if (chance < STAT_INCREASE_CHANCE) {
            int index = state.getRand().nextInt(state.getPartySize());
            increaseRandomStat(state.getAdventurer(index));
        }
    }

    /**
     * Selects a random stat to decrease from supplied adventurer and displays a relevant message.
     * @param adventurer the adventurer that is having their stats decreased
     */
    public void decreaseRandomStat(Adventurer adventurer) {
        int stat = state.getRand().nextInt(5);
        switch (stat) {
            case 0:
                if (adventurer.getMaxHealth() > 1) {
                    adventurer.subtractMaxHealth(1);
                    endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has lost 1 max health from exhaustion");
                }
                break;
            case 1:
                if (adventurer.getDamage() > 0) {
                    adventurer.subtractDamage(1);
                    endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has lost 1 damage from a minor injury");
                }
                break;
            case 2:
                if (adventurer.getPerception() > 0) {
                    adventurer.subtractPerception(1);
                    endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has lost 1 perception from lack of sleep");
                }
                break;
            case 3:
                adventurer.changePay(1);
                endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has demanded an extra gold pay for future adventures");
                break;
            case 4:
                if (adventurer.getTaunt() > 1) {
                    adventurer.subtractTaunt(1);
                    endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has lost 1 taunt from their exhaustion");
                }
                break;
        }
    }

    /**
     * Selects a random stat to increase from supplied adventurer and displays a relevant message.
     * @param adventurer the adventurer that is having their stats increased
     */
    public void increaseRandomStat(Adventurer adventurer) {
        int stat = state.getRand().nextInt(5);
        switch (stat) {
            case 0:
                adventurer.addMaxHealth(1);
                endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has gained 1 max health from their experiences");
                break;
            case 1:
                adventurer.addDamage(1);
                endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has gained 1 damage from battle");
                break;
            case 2:
                adventurer.addPerception(1);
                endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has gained 1 perception from their experiences");
                break;
            case 3:
                if (adventurer.getPay() > 1) {
                    adventurer.changePay(-1);
                    endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has taken a 1 gold pay cut");
                }
                break;
            case 4:
                adventurer.addTaunt(1);
                endOfAdventureScreenController.setGeneralLabel(adventurer.getName() + " has gained 1 taunt from their experiences");
                break;
        }
    }
}
