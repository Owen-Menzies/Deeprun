package seng201.team0.services;

import seng201.team0.models.*;

public class GuildService {
    private State state;
    private Guild guild;


    public GuildService(State state, Guild guild) {
        this.state = state;
        this.guild = guild;
    }

    // Purchases the selected item or adventurer in market, adding it to their respective containers and spends the gold
    public GuildActionResult purchaseInMarket(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select either an item or an adventurer to purchase", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            return new GuildActionResult(false, "Select only one adventurer or item to purchase", null);
        } else if (selectedTopIndex == 6) {
            if (guild.purchaseItem(guild.getShopItem(selectedBottomIndex))) {
                return new GuildActionResult(true, "", null);
            } else {
                return new GuildActionResult(false,"Not enough gold to purchase", null);
            }
        } else {
            if (guild.purchaseAdventurer(guild.getAvailableAdventurer(selectedTopIndex))) {
                return new GuildActionResult(true, "", null);
            } else if (state.getGold() < guild.getAvailableAdventurer(selectedTopIndex).getCost()) {
                return new GuildActionResult(false, "Not enough gold to hire adventurer", null);
            } else {
                return new GuildActionResult(false, "No space for adventurer in party or reserves", null);
            }
        }
    }

    // Swaps two adventurers between reserves and party or one adventurer to the other container.
    public GuildActionResult swapAdventurers(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select adventurers to swap", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            Adventurer temp = guild.swapAdventurer(selectedBottomIndex, state.getAdventurer(selectedTopIndex));
            state.getParty().addObject(temp, selectedTopIndex);
            return new GuildActionResult(true, "", null);
        } else if (selectedTopIndex == 6) {
            if (!state.addAdventurerToParty(guild.getReserveAdventurer(selectedBottomIndex))) {
                return new GuildActionResult(false, "Party is full", null);
            } else {
                guild.fireReserveAdventurer(selectedBottomIndex);
                return new GuildActionResult(true, "", null);
            }
        } else {
            if (state.getPartySize() == 1) {
                return new GuildActionResult(false, "Party must have at least one adventurer", null);
            } else if (!guild.addToReserves(state.getAdventurer(selectedTopIndex))) {
                return new GuildActionResult(false, "Reserves is full", null);
            } else {
                state.removeAdventurerFromParty(selectedTopIndex);
                return new GuildActionResult(true, "", null);
            }
        }
    }

    // Swaps two items between storage and inventory or one item to the other container
    public GuildActionResult swapItems(int selectedTopIndex,  int selectedBottomIndex, int inventoryPage) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select items to swap", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            Item temp = guild.swapItem(selectedTopIndex+((inventoryPage-1)*5), state.getInventoryItem(selectedBottomIndex));
            state.getInventory().addObject(temp, selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else if (selectedTopIndex == 6) {
            guild.addItemToStorage(state.getInventoryItem(selectedBottomIndex));
            state.getInventory().removeObject(selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else {
            if (state.addItemToInventory(guild.getStorageItem(selectedTopIndex+((inventoryPage-1)*5)))) {
                guild.getStorageItems().remove(selectedTopIndex+((inventoryPage-1)*5));
                return new GuildActionResult(true, "", null);
            } else {
                return new GuildActionResult(false, "Inventory is full", null);
            }
        }
    }

    // Deletes adventurer from reserves or party, send their items back to storage
    public GuildActionResult retireAdventurer(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select an adventurer to retire", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            return new GuildActionResult(false, "Select only one adventurer to retire", null);
        } else if (selectedTopIndex == 6) {
            retrieveItems(guild.getReserveAdventurer(selectedBottomIndex));
            guild.fireReserveAdventurer(selectedBottomIndex);
            return new GuildActionResult(true, "", null);
        } else {
            Adventurer removed = state.getAdventurer(selectedTopIndex);
            if (state.removeAdventurerFromParty(selectedTopIndex)) {
                retrieveItems(removed);
                return new GuildActionResult(true, "", null);
            } else {
                return new GuildActionResult(false, "Party must have at least one adventurer", null);
            }
        }
    }

    // Removes items of an adventurer and returns them to storage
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

    // Selects item, making sure it is valid, to be equipped later in equip to adventurer.
    public GuildActionResult equipItem(int selectedTopIndex, int selectedBottomIndex, int inventoryPage) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select an item to equip", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            return new GuildActionResult(false, "Select only one item to equip", null);
        } else {
            Item item;
            if (selectedTopIndex == 6) {
                item = state.getInventoryItem(selectedBottomIndex);
            } else {
                item = guild.getStorageItem(selectedTopIndex+((inventoryPage-1)*5));
            }
            if (item.name().equals("Potion of Healing")) {
                return new GuildActionResult(false, "Healing potions can only be used on adventures", null);
            }
            if (selectedTopIndex == 6) {
                state.getInventory().removeObject(selectedBottomIndex);
            } else {
                guild.getStorageItems().remove(item);
            }
            return new GuildActionResult(true, "", item);
        }
    }

    // Equips equippingItem to adventurer. If adventurer had an item in equippingItems slot it is returned to storage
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

    // unequips all items from adventurer and returns them to storage
    public GuildActionResult unequipAdventurer(int selectedTopIndex, int selectedBottomIndex) {
        if (selectedTopIndex == 6 && selectedBottomIndex == 6) {
            return new GuildActionResult(false, "Select an adventurer to unequip items from", null);
        } else if (selectedTopIndex != 6 && selectedBottomIndex != 6) {
            return new GuildActionResult(false, "Select only one adventurer to unequip items from", null);
        } else {
            Adventurer adventurer;
            if (selectedTopIndex == 6) {
                adventurer = guild.getReserveAdventurer(selectedBottomIndex);
            } else {
                adventurer = state.getAdventurer(selectedTopIndex);
            }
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

    // checks if the guild has enough gold to pay the adventurers for the expedition
    public GuildActionResult canPayAdventurers() {
        int adventurerPay = 0;
        int i=0;
        while (i<state.getPartySize()) {
            adventurerPay = adventurerPay + state.getAdventurer(i).getPay();
            i = i + 1;
        }
        if (state.spendGold(adventurerPay)) {
            return new GuildActionResult(true, "", null);
        } else {
            return isPaySoftlocked();
        }
    }

    // Checks if the player has enough gold to afford an expedition with any of their adventures, triggers a game loss
    // if not
    public GuildActionResult isPaySoftlocked() {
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
        if (lowestPay > state.getGold()) {
            return new GuildActionResult(false, null, null);
        } else {
            return new GuildActionResult(false, "You cannot afford to pay your party adventurers", null);
        }
    }

    // returns a string describing the item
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
