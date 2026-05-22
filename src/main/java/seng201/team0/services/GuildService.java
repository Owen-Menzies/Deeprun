package seng201.team0.services;

import seng201.team0.models.*;


/**
 * A service class for handling all guild management.
 */
public class GuildService {
    private final State state;
    private final Guild guild;


    public GuildService(State state, Guild guild) {
        this.state = state;
        this.guild = guild;
    }

    /**
     * Purchases the selected item or adventurer in the market.
     * @param selectedTopIndex the index of the selected adventurer, -1 if no adventurer is selected
     * @param selectedBottomIndex the index of the selected item, -1 if no item is selected
     * @return a GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult purchaseInMarket(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // Nothing has been selected, return false
            return new GuildActionResult(false, "Select either an item or an adventurer to purchase", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two things have been selected, return false
            return new GuildActionResult(false, "Select only one adventurer or item to purchase", null);
        } else if (selectedTopIndex == -1) {
            // Item has been selected
            if (guild.purchaseItem(guild.getShopItem(selectedBottomIndex))) {
                // Enough money to purchase, return true
                return new GuildActionResult(true, "", null);
            } else {
                // Not enough money to purchase, return false
                return new GuildActionResult(false,"Not enough gold to purchase", null);
            }
        } else {
            // An Adventurer has been selected
            if (guild.purchaseAdventurer(guild.getAvailableAdventurer(selectedTopIndex))) {
                // Enough money and space for Adventurer, return true
                return new GuildActionResult(true, "", null);
            } else if (state.getGold() < guild.getAvailableAdventurer(selectedTopIndex).getCost()) {
                // Not enough money, return false
                return new GuildActionResult(false, "Not enough gold to hire adventurer", null);
            } else {
                // Not enough space, return false
                return new GuildActionResult(false, "No space for adventurer in party or reserves", null);
            }
        }
    }

    /**
     * Swaps two adventurers between reserves and party or one adventurer to the other container.
     * @param selectedTopIndex the index of the selected party adventurer, -1 if no adventurer is selected
     * @param selectedBottomIndex the index of the selected reserve adventurer, -1 if no adventurer is selected
     * @return a GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult swapAdventurers(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Adventurers have been selected, return false
            return new GuildActionResult(false, "Select adventurers to swap", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two Adventurers have been selected, swap them, return true
            Adventurer temp = guild.swapAdventurer(selectedBottomIndex, state.getAdventurer(selectedTopIndex));
            state.getParty().addObject(temp, selectedTopIndex);
            return new GuildActionResult(true, "", null);
        } else if (selectedTopIndex == -1) {
            // A reserve Adventurer has been selected
            if (!state.addAdventurerToParty(guild.getReserveAdventurer(selectedBottomIndex))) {
                // Not enough space in party for Adventurer, return false
                return new GuildActionResult(false, "Party is full", null);
            } else {
                // Successfully swapped Adventurer to party, return true
                guild.fireReserveAdventurer(selectedBottomIndex);
                return new GuildActionResult(true, "", null);
            }
        } else {
            // A party Adventurer has been selected
            if (state.getPartySize() == 1) {
                // Swapping party Adventurer would leave party empty, return false
                return new GuildActionResult(false, "Party must have at least one adventurer", null);
            } else if (!guild.addToReserves(state.getAdventurer(selectedTopIndex))) {
                // Not enough space in reserves for Adventurer, return false
                return new GuildActionResult(false, "Reserves is full", null);
            } else {
                // Successfully swapped Adventurer to reserves, return true
                state.removeAdventurerFromParty(selectedTopIndex);
                return new GuildActionResult(true, "", null);
            }
        }
    }

    /**
     * Swaps two items between storage and inventory or one item to the other container.
     * @param selectedTopIndex the index of the selected storage item, -1 if no adventurer is selected
     * @param selectedBottomIndex the index of the selected inventory item, -1 if no adventurer is selected
     * @param storagePage the page of storage that the gui is displaying
     * @return a GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult swapItems(int selectedTopIndex,  int selectedBottomIndex, int storagePage) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Items have been selected, return false
            return new GuildActionResult(false, "Select items to swap", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // An inventory and storage Item has been selected, swap them and return true
            Item temp = guild.swapItem(selectedTopIndex+((storagePage-1)*5), state.getInventoryItem(selectedBottomIndex));
            state.getInventory().addObject(temp, selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else if (selectedTopIndex == -1) {
            // An inventory Item has been selected, swap it to storage and return true
            guild.addItemToStorage(state.getInventoryItem(selectedBottomIndex));
            state.getInventory().removeObject(selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else {
            // A storage Item has been selected
            if (state.addItemToInventory(guild.getStorageItem(selectedTopIndex+((storagePage-1)*5)))) {
                // Successfully swapped Item to inventory, return true
                guild.getStorageItems().remove(selectedTopIndex+((storagePage-1)*5));
                return new GuildActionResult(true, "", null);
            } else {
                // Inventory is full, return false
                return new GuildActionResult(false, "Inventory is full", null);
            }
        }
    }

    /**
     * Deletes adventurer from reserves or party and sends their items back to storage.
     * @param selectedTopIndex the index of the selected storage item, -1 if no adventurer is selected
     * @param selectedBottomIndex the index of the selected inventory item, -1 if no adventurer is selected
     * @return a GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult retireAdventurer(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Adventurers have been selected, return false
            return new GuildActionResult(false, "Select an adventurer to retire", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two Adventurers have been selected, return false
            return new GuildActionResult(false, "Select only one adventurer to retire", null);
        } else if (selectedTopIndex == -1) {
            // A reserve Adventurer has been selected, remove it, return true
            retrieveItems(guild.getReserveAdventurer(selectedBottomIndex));
            guild.fireReserveAdventurer(selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else {
            // A party adventurer has been selected
            Adventurer removed = state.getAdventurer(selectedTopIndex);
            if (state.removeAdventurerFromParty(selectedTopIndex)) {
                // Successfully removed party adventurer, return true
                retrieveItems(removed);
                return new GuildActionResult(true, "", null);
            } else {
                // Removing Adventurer would leave party empty, return false
                return new GuildActionResult(false, "Party must have at least one adventurer", null);
            }
        }
    }

    /**
     * Removes items of an adventurer and returns them to storage.
     * @param adventurer the adventurer that is having their items removed
     */
    public void retrieveItems(Adventurer adventurer) {
        if (adventurer.getWeapon() != null) {
            if (!state.addItemToInventory(adventurer.getWeapon())) {
                guild.getStorageItems().add(adventurer.getWeapon());
            }
        }
        if (adventurer.getArmour() != null) {
            if (!state.addItemToInventory(adventurer.getArmour())) {
                guild.getStorageItems().add(adventurer.getArmour());
            }
        }
        if (adventurer.getEnchantment() != null) {
            if (!state.addItemToInventory(adventurer.getEnchantment())) {
                guild.getStorageItems().add(adventurer.getEnchantment());
            }
        }
    }

    /**
     * Selects item, making sure it is valid, to be equipped later in equip to adventurer.
     * @param selectedTopIndex the index of the selected storage item, -1 if none is selected
     * @param selectedBottomIndex the index of the selected inventory item, -1 if none is selected
     * @param storagePage the page of storage that the gui is displaying
     * @return a GuildActionResult indicating success with the item to be equipped or failure with an error message
     */
    public GuildActionResult equipItem(int selectedTopIndex, int selectedBottomIndex, int storagePage) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Item has been selected, return false
            return new GuildActionResult(false, "Select an item to equip", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two Items have been selected, return false
            return new GuildActionResult(false, "Select only one item to equip", null);
        } else {
            Item item;
            if (selectedTopIndex == -1) {
                // Inventory Item has been selected
                item = state.getInventoryItem(selectedBottomIndex);
            } else {
                // Storage Item has been selected
                item = guild.getStorageItem(selectedTopIndex+((storagePage-1)*5));
            }
            if (item.name().equals("Potion of Healing")) {
                // Item is a potion of healing, cannot be equipped in guild, return false
                return new GuildActionResult(false, "Healing potions can only be used on adventures", null);
            }
            // Remove and return item and return true
            if (selectedTopIndex == -1) {
                state.getInventory().removeObject(selectedBottomIndex);
            } else {
                guild.getStorageItems().remove(item);
            }
            return new GuildActionResult(true, "", item);
        }
    }

    /**
     * Equips equippingItem to adventurer. If adventurer had an item in equippingItems slot it is returned to storage.
     * @param adventurer the adventurer that is being equipped to
     * @param equippingItem the item to be equipped to the adventurer
     */
    public void equipToAdventurer(Adventurer adventurer, Item equippingItem) {
        switch (equippingItem.type()){
            case WEAPON:
                if (adventurer.getWeapon() == null) {
                    adventurer.setWeapon(equippingItem);
                } else {
                    Item temp = adventurer.swapWeapon(equippingItem);
                    if (!state.addItemToInventory(temp)) {
                        guild.getStorageItems().add(temp);
                    }
                }
                break;
            case ARMOUR:
                if (adventurer.getArmour() == null) {
                    adventurer.setArmour(equippingItem);
                } else {
                    Item temp = adventurer.swapArmour(equippingItem);
                    if (!state.addItemToInventory(temp)) {
                        guild.getStorageItems().add(temp);
                    }
                }
                break;
            case ENCHANTMENT:
                if (adventurer.getEnchantment() == null) {
                    adventurer.setEnchantment(equippingItem);
                } else {
                    Item temp = adventurer.swapEnchantment(equippingItem);
                    if (!state.addItemToInventory(temp)) {
                        guild.getStorageItems().add(temp);
                    }
                }
                break;
            case POTION:
                adventurer.usePotion(equippingItem);
                break;
        }
    }

    /**
     * unequips all items from adventurer and returns them to storage.
     * @param selectedTopIndex the index of the selected party adventurer, -1 if none selected
     * @param selectedBottomIndex the index of the selected reserve adventurer, -1 if none selected
     * @return a GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult unequipAdventurer(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Adventurer has been selected, return false
            return new GuildActionResult(false, "Select an adventurer to unequip items from", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two Adventurers have been selected, return false
            return new GuildActionResult(false, "Select only one adventurer to unequip items from", null);
        } else {
            Adventurer adventurer;
            if (selectedTopIndex == -1) {
                // Reserve Adventurer has been selected
                adventurer = guild.getReserveAdventurer(selectedBottomIndex);
            } else {
                // Party Adventurer has been selected
                adventurer = state.getAdventurer(selectedTopIndex);
            }
            // Remove Items from Adventurer and return them to storage, return true
            retrieveItems(adventurer);
            if (adventurer.getWeapon() != null) {
                adventurer.removeWeapon();
            }
            if (adventurer.getArmour() != null) {
                adventurer.removeArmour();
            }
            if (adventurer.getEnchantment() != null) {
                adventurer.removeEnchantment();
            }
            return new GuildActionResult(true, "", null);
        }
    }

    /**
     * Sell selected item for 5 gold
     * @param selectedTopIndex the index of the selected storage item, -1 if none
     * @param selectedBottomIndex the index of the selected inventory item, -1 if none
     * @param storagePage the page of storage that the gui is displaying
     * @return A GuildActionResult indicating success or failure with an error message
     */
    public GuildActionResult sellItem(int selectedTopIndex, int selectedBottomIndex, int storagePage) {
        if (selectedTopIndex == -1 && selectedBottomIndex == -1) {
            // No Item has been selected, return false
            return new GuildActionResult(false, "Select an item to sell", null);
        } else if (selectedTopIndex != -1 && selectedBottomIndex != -1) {
            // Two Items have been selected, return false
            return new GuildActionResult(false, "Select only one item to sell", null);
        } else {
            if (selectedTopIndex == -1) {
                // Remove inventory Item, add 5 gold, return true
                state.getInventory().removeObject(selectedBottomIndex);
            } else {
                // Remove storage Item, add 5 gold, return true
                guild.getStorageItems().remove(selectedTopIndex+((storagePage-1)*5));
            }
            state.gainGold(5);
            return new GuildActionResult(true, "", null);
        }
    }

    /**
     * Checks if the guild has enough gold to pay the adventurers for the expedition.
     * @return a GuildActionResult indicating if the guild can afford to pay the adventurers, cannot afford the current party
     * or cannot afford any combination of adventurers, which triggers a game over
     */
    public GuildActionResult canPayAdventurers() {
        int adventurerPay = 0;
        int i=0;
        while (i<state.getPartySize()) {
            // Get cumulative pay of adventurers
            adventurerPay = adventurerPay + state.getAdventurer(i).getPay();
            i = i + 1;
        }
        if (state.getPartySize() != 0) {
            if (state.spendGold(adventurerPay)) {
                // Can afford, return true
                return new GuildActionResult(true, "", null);
            } else {
                // Check if Player has enough money for any of their adventurers
                return isPaySoftlocked();
            }
        }
        return isPaySoftlocked();
    }

    /**
     * Checks if the player has enough gold to afford an expedition with any of their adventures, triggers a game loss
     * if not.
     * @return a GuildActionResult indicating success or failure triggering a game over
     */
    public GuildActionResult isPaySoftlocked() {
        // Find the lowest pay of all adventurers
        int lowestPay = -1;
        for (Adventurer adventurer : guild.getReserveAdventurers()) {
            if (lowestPay == -1 || lowestPay > adventurer.getPay()) {
                lowestPay = adventurer.getPay();
            }
        }
        for (int i = 0; i<state.getPartySize(); i++) {
            if (lowestPay == -1 || lowestPay > state.getAdventurer(i).getPay()) {
                lowestPay = state.getAdventurer(i).getPay();
            }
        }
        // Account for gold if player sold their Items
        int itemValues = (state.getInventorySize()*5) + (guild.getStorageSize()*5);
        // Check if player can afford the lowest pay
        if (lowestPay > (state.getGold()+itemValues)) {
            // Player cannot afford, return false, trigger game over
            return new GuildActionResult(false, null, null);
        } else {
            // Players party is empty after squad wipe
            if (state.getPartySize() >= 0) {
                return new GuildActionResult(false, "Your party is empty", null);
            }
            // Player can afford, return false
            return new GuildActionResult(false, "You cannot afford to pay your party adventurers", null);
        }
    }

    /**
     * Formats the item into a presentable String.
     * @param item the item to be formatted into a String
     * @return a format String representation of the item
     */
    public String itemToString(Item item) {
        if (item == null) {
            return "None";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(item.name());
            sb.append("\n");
            if (item.damage() > 0) {
                sb.append("Damage: +");
                sb.append(item.damage());
                sb.append(" ");
            }
            if (item.maxHealth() > 0) {
                sb.append("Max Health: +");
                sb.append(item.maxHealth());
                sb.append(" ");
            }
            if (item.perception() > 0) {
                sb.append("Perception: +");
                sb.append(item.perception());
                sb.append(" ");
            }
            if (item.taunt() > 0) {
                sb.append("Taunt: +");
                sb.append(item.taunt());
            }
            if (item.damageType() != null) {
                switch (item.damageType()) {
                    case SINGLE:
                        sb.append("\nDamage Type: Single");
                        break;
                    case SPLASH_3:
                        sb.append("\nDamage Type: Minor Splash");
                        break;
                    case SPLASH_5:
                        sb.append("\nDamage Type: Splash");
                        break;
                    case SPLASH_ALL:
                        sb.append("\nDamage Type: Major Splash");
                        break;
                }
            }
            return sb.toString();
        }
    }
}
