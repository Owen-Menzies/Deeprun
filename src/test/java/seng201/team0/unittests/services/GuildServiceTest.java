package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.services.GuildService;

import static org.junit.jupiter.api.Assertions.*;

public class GuildServiceTest {
    private State state;
    private Guild guild;
    private GuildService guildService;

    @BeforeEach
    void setUpTest() {
        state = new State();
        guild = new Guild(state);
        state.setGuild(guild);
        state.addAdventurerToParty(new Adventurer(1,1,1,1,"TESTP0", DamageType.SINGLE,10,1));
        guild.initializeMarket();
        guildService = new GuildService(state, guild);
    }

    public void fillParty(int index) {
        while (state.getPartySize() != 1) {
            state.removeAdventurerFromParty(1);
        }
        for (int i = 1; i < index; i++) {
            state.addAdventurerToParty(new Adventurer(1,1,1,1,"TESTP"+i, DamageType.SINGLE,10,1));
        }
    }

    public void fillReserves(int index) {
        while (guild.getReserveSize() != 0) {
            guild.fireReserveAdventurer(0);
        }
        for (int i = 0; i < index; i++) {
            guild.addToReserves(new Adventurer(1,1,1,1,"TESTR"+i, DamageType.SINGLE,10,1));
        }
    }

    public void fillInventory(int index) {
        while  (state.getInventorySize() != 0) {
            state.getInventory().removeObject(0);
        }
        for (int i = 0; i < index; i++) {
            state.addItemToInventory(state.generateItem());
        }
    }

    public void fillStorage(int index) {
        while (guild.getStorageSize() != 0) {
            guild.getStorageItems().remove(0);
        }
        for (int i = 0; i < index; i++) {
            guild.addItemToStorage(state.generateItem());
        }
    }

    // Tests purchaseInMarket is false when nothing is selected
    @Test
    void purchaseInMarketNothingSelected() {
        state.gainGold(100);
        GuildActionResult result = guildService.purchaseInMarket(-1,-1);
        assertFalse(result.success());
    }

    // Tests that purchaseInMarket if false when an adventurer and an item are selected at once
    @Test
    void purchaseInMarketMultipleSelected() {
        state.gainGold(100);
        GuildActionResult result = guildService.purchaseInMarket(3,3);
        assertFalse(result.success());
    }

    // Tests that adventurer is not purchased when it can not be afforded
    @Test
    void purchaseInMarketNotEnoughGoldAdventurers() {
        GuildActionResult result = guildService.purchaseInMarket(3,-1);
        assertFalse(result.success());
    }

    // Tests that item is not purchased when it can not be afforded
    @Test
    void purchaseInMarketNotEnoughGoldItem() {
        GuildActionResult result = guildService.purchaseInMarket(-1,3);
        assertFalse(result.success());
    }

    // Tests that purchased adventurer goes to party when there is space
    @Test
    void purchaseInMarketEnoughGoldAdventurers() {
        state.gainGold(1000);
        Adventurer selected = guild.getAvailableAdventurer(3);
        GuildActionResult result = guildService.purchaseInMarket(3,-1);
        assertTrue(result.success());
        assertEquals(selected, state.getAdventurer(1));
    }

    // Tests that purchased adventurer goes to reserves when party is full
    @Test
    void purchaseInMarketEnoughGoldAdventurersFullParty() {
        state.gainGold(1000);
        fillParty(5);
        Adventurer selected = guild.getAvailableAdventurer(0);
        GuildActionResult result = guildService.purchaseInMarket(0,-1);
        assertTrue(result.success());
        assertEquals(selected, guild.getReserveAdventurer(0));
    }

    // Tests that purchase of adventurer doesn't go through when both party and reserves are full
    @Test
    void purchaseInMarketEnoughGoldAdventurersFullPartyAndReserve() {
        state.gainGold(1000);
        fillParty(5);
        fillReserves(5);
        GuildActionResult result = guildService.purchaseInMarket(0,-1);
        assertFalse(result.success());
    }

    // Tests that purchased item goes to inventory when there is space
    @Test
    void purchaseInMarketEnoughGoldItem() {
        state.gainGold(1000);
        Item selected = guild.getShopItem(3);
        GuildActionResult result = guildService.purchaseInMarket(-1,3);
        assertTrue(result.success());
        assertEquals(selected, state.getInventoryItem(0));
    }

    // Tests that purchased item goes to storage when inventory is full
    @Test
    void purchaseInMarketEnoughGoldItemStorage() {
        state.gainGold(1000);
        fillInventory(5);
        Item selected = guild.getShopItem(3);
        GuildActionResult result = guildService.purchaseInMarket(-1,3);
        assertTrue(result.success());
        assertEquals(selected, guild.getStorageItem(0));
    }

    // Test that swapAdventurers returns false when no adventurers are selected
    @Test
    void swapAdventurersNoneSelected() {
        GuildActionResult result =  guildService.swapAdventurers(-1,-1);
        assertFalse(result.success());
    }

    // Tests swapping adventurers from party to reserves when party has 2+ adventurers
    @Test
    void swapAdventurersPartyToReservesSuccess() {
        Adventurer adventurer = new Adventurer(1,1,1,1,"TEST1", DamageType.SINGLE,1,1);
        state.addAdventurerToParty(adventurer);
        GuildActionResult result = guildService.swapAdventurers(1,-1);
        assertTrue(result.success());
        assertEquals(adventurer, guild.getReserveAdventurer(0));
    }

    // Tests swapping with only one party member
    @Test
    void swapAdventurersPartyToReservesFailure() {
        GuildActionResult result = guildService.swapAdventurers(0,-1);
        assertFalse(result.success());
    }

    // Tests swapping a reserve adventurer into party
    @Test
    void swapAdventurersReservesToPartySuccess() {
        guild.addToReserves(new Adventurer(1,1,1,1,"TEST1", DamageType.SINGLE,1,1));
        GuildActionResult result = guildService.swapAdventurers(-1,0);
        assertTrue(result.success());
    }

    // Tests swapping a party and reserve adventurer at once.
    @Test
    void swapAdventurersReservesAndParty() {
        fillReserves(1);
        Adventurer party = state.getAdventurer(0);
        Adventurer reserve = guild.getReserveAdventurer(0);
        GuildActionResult result = guildService.swapAdventurers(0,0);
        assertTrue(result.success());
        assertEquals(party, guild.getReserveAdventurer(0));
        assertEquals(reserve, state.getAdventurer(0));
    }

    // Tests that swapping an adventurer from party to reserves is false when reserves is full
    @Test
    void swapAdventurersPartyToFullReserves() {
        fillParty(5);
        fillReserves(5);
        GuildActionResult result = guildService.swapAdventurers(0,-1);
        assertFalse(result.success());
    }

    // Tests that swapping an adventurer from reserves to party is false when party is full
    @Test
    void swapAdventurersReservesToFullParty() {
        fillParty(5);
        fillReserves(1);
        GuildActionResult result = guildService.swapAdventurers(-1,0);
        assertFalse(result.success());
    }

    // Test that swapItems returns false when no Items are selected
    @Test
    void swapItemsNoneSelected() {
        GuildActionResult result =  guildService.swapItems(-1,-1, 1);
        assertFalse(result.success());
    }

    // Tests swapping items from inventory to storage
    @Test
    void swapItemsInventoryToStorageSuccess() {
        fillInventory(5);
        Item item = state.getInventoryItem(0);
        GuildActionResult result = guildService.swapItems(-1,0,1);
        assertTrue(result.success());
        assertEquals(item, guild.getStorageItem(0));
    }


    // Tests swapping a storage item to inventory for first 5 inventory pages
    @Test
    void swapItemStorageToInventorySuccess() {
        for (int i=0; i<5; i++) {
            fillInventory(0);
            fillStorage(25);
            Item item = guild.getStorageItem(5*i);
            GuildActionResult result = guildService.swapItems(0, -1, i+1);
            assertTrue(result.success());
            assertEquals(item, state.getInventoryItem(0));
        }
    }

    // Tests swapping an inventory and storage item at once for first 5 inventory pages
    @Test
    void swapItemInventoryAndStorage() {
        fillInventory(5);
        fillStorage(25);
        for (int i=0; i<5; i++) {
            Item inventory = state.getInventoryItem(0);
            Item storage = guild.getStorageItem(5*i);
            GuildActionResult result = guildService.swapItems(0, 0, i+1);
            assertTrue(result.success());
            assertEquals(inventory, guild.getStorageItem(5*i));
            assertEquals(storage, state.getInventoryItem(0));
        }
    }

    // Tests that swapping an item from storage to inventory is false when inventory is full
    @Test
    void swapItemsStorageToFullInventory() {
        fillInventory(5);
        fillStorage(1);
        GuildActionResult result = guildService.swapItems(0,-1, 1);
        assertFalse(result.success());
    }

    // Tests that retireAdventurer returns false when no adventurer is selected
    @Test
    void retireAdventurerNoneSelected() {
        fillParty(5);
        fillReserves(5);
        GuildActionResult result = guildService.retireAdventurer(-1,-1);
        assertFalse(result.success());
    }

    // Tests that retireAdventurer returns false when multiple adventurers are selected
    @Test
    void retireAdventurerMultipleSelected() {
        fillParty(5);
        fillReserves(5);
        GuildActionResult result = guildService.retireAdventurer(0,0);
        assertFalse(result.success());
    }

    // Tests whether a reserve adventurer is successfully deleted and their items are returned to inventory
    @Test
    void retireAdventurerReserve() {
        Adventurer adventurer = new Adventurer(1,1,1,1,"TEST1", DamageType.SINGLE,1,1);
        ItemGenerator generator = new ItemGenerator(state.getRand());
        Item weapon = generator.generateWeaponItem();
        adventurer.setWeapon(weapon);
        guild.addToReserves(adventurer);
        GuildActionResult result = guildService.retireAdventurer(-1,0);
        assertTrue(guild.getReserveSize() == 0);
        assertTrue(result.success() && state.getInventoryItem(0) == weapon);
    }

    // Tests whether a party adventurer is successfully deleted and their items are returned to inventory
    @Test
    void retireAdventurerParty() {
        fillParty(2);
        Adventurer adventurer = state.getAdventurer(0);
        ItemGenerator generator = new ItemGenerator(state.getRand());
        Item weapon = generator.generateWeaponItem();
        adventurer.setWeapon(weapon);
        GuildActionResult result = guildService.retireAdventurer(0,-1);
        assertTrue(state.getPartySize() == 1);
        assertTrue(result.success() && state.getInventoryItem(0) == weapon);
    }

    // Tests that you cannot retire your last party member
    @Test
    void retireAdventurerFailure() {
        GuildActionResult result = guildService.retireAdventurer(0,-1);
        assertFalse(result.success());
    }

    // Tests that weapon is returned to inventory on retrieveItems
    @Test
    void retrieveItemsWeaponToInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, state.getInventoryItem(0));
    }

    // Tests that weapon is returned to storage on retrieveItems with a full inventory
    @Test
    void retrieveItemsWeaponToStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, guild.getStorageItem(0));
    }

    // Tests that armour is returned to inventory on retrieveItems
    @Test
    void retrieveItemsArmourToInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setArmour(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, state.getInventoryItem(0));
    }

    // Tests that armour is returned to storage on retrieveItems with a full inventory
    @Test
    void retrieveItemsArmourToStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setArmour(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, guild.getStorageItem(0));
    }

    // Tests that enchantment is returned to inventory on retrieveItems
    @Test
    void retrieveItemsEnchantmentToInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setEnchantment(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, state.getInventoryItem(0));
    }

    // Tests that enchantment is returned to storage on retrieveItems with a full inventory
    @Test
    void retrieveItemsEnchantmentToStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setEnchantment(weapon);
        guildService.retrieveItems(adventurer);
        assertEquals(weapon, guild.getStorageItem(0));
    }

    // Tests that equipItem returns false when nothing is selected
    @Test
    void equipItemNoneSelected() {
        GuildActionResult result = guildService.equipItem(-1, -1, 1);
        assertFalse(result.success());
    }

    // Tests that equipItem returns false when both a storage and an inventory item are selected
    @Test
    void equipItemMultipleSelected() {
        GuildActionResult result = guildService.equipItem(0, 0, 1);
        assertFalse(result.success());
    }

    // Tests that a healing potion in inventory cannot be equipped
    @Test
    void equipItemHealingPotionFromInventory() {
        Item potion = new Item(0,0,3,0,0,10,ItemType.POTION,null,ItemRarity.COMMON, "Potion of Healing");
        state.addItemToInventory(potion);
        GuildActionResult result = guildService.equipItem(-1,0,1);
        assertFalse(result.success());
    }

    // Tests that a healing potion in storage cannot be equipped
    @Test
    void equipItemHealingPotionFromStorage() {
        Item potion = new Item(0,0,3,0,0,10,ItemType.POTION,null,ItemRarity.COMMON, "Potion of Healing");
        guild.addItemToStorage(potion);
        GuildActionResult result = guildService.equipItem(0,-1,1);
        assertFalse(result.success());
    }

    // Tests that a valid item from inventory is returned and removed from inventory
    @Test
    void equipItemFromInventorySuccess() {
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        state.addItemToInventory(weapon);
        GuildActionResult result = guildService.equipItem(-1,0,1);
        assertTrue(result.success());
        assertEquals(weapon, result.item());
        assertEquals(0,state.getInventorySize());
    }

    // Tests that a valid item from storage is returned and removed from inventory for first 5 inventory pages
    @Test
    void equipItemFromStorageSuccess() {
        for (int i=0; i<5; i++) {
            fillStorage(5*i);
            fillInventory(0);
            Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
            guild.addItemToStorage(weapon);
            GuildActionResult result = guildService.equipItem(0, -1, i+1);
            assertTrue(result.success());
            assertEquals(weapon, result.item());
            assertEquals(5*i, guild.getStorageSize());
        }
    }

    // Tests that a weapon is equipped to an adventurer with no weapon
    @Test
    void equipToAdventurerWeaponEmpty() {
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        guildService.equipToAdventurer(adventurer, weapon);
        assertEquals(weapon, adventurer.getWeapon());
    }

    // Tests that a weapon is swapped and old weapon is returned to inventory when inventory not full
    @Test
    void equipToAdventurerWeaponSwapInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item oldWeapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword 1");
        adventurer.setWeapon(oldWeapon);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        guildService.equipToAdventurer(adventurer, weapon);
        assertEquals(weapon, adventurer.getWeapon());
        assertEquals(oldWeapon, state.getInventoryItem(0));
    }

    // Tests that a weapon is swapped and old weapon is returned to storage when inventory not full
    @Test
    void equipToAdventurerWeaponSwapStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item oldWeapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword 1");
        adventurer.setWeapon(oldWeapon);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        guildService.equipToAdventurer(adventurer, weapon);
        assertEquals(weapon, adventurer.getWeapon());
        assertEquals(oldWeapon, guild.getStorageItem(0));
    }

    // Tests that armour is equipped to an adventurer with no armour
    @Test
    void equipToAdventurerArmourEmpty() {
        Adventurer adventurer = state.getAdventurer(0);
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate");
        guildService.equipToAdventurer(adventurer, armour);
        assertEquals(armour, adventurer.getArmour());
    }

    // Tests that armour is swapped and old armour is returned to inventory when inventory not full
    @Test
    void equipToAdventurerArmourSwapInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item oldArmour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate 1");
        adventurer.setArmour(oldArmour);
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate");
        guildService.equipToAdventurer(adventurer, armour);
        assertEquals(armour, adventurer.getArmour());
        assertEquals(oldArmour, state.getInventoryItem(0));
    }

    // Tests that armour is swapped and old armour is returned to storage when inventory is full
    @Test
    void equipToAdventurerArmourSwapStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item oldArmour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate 1");
        adventurer.setArmour(oldArmour);
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate");
        guildService.equipToAdventurer(adventurer, armour);
        assertEquals(armour, adventurer.getArmour());
        assertEquals(oldArmour, guild.getStorageItem(0));
    }

    // Tests that enchantment is equipped to an adventurer with no enchantment
    @Test
    void equipToAdventurerEnchantmentEmpty() {
        Adventurer adventurer = state.getAdventurer(0);
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment");
        guildService.equipToAdventurer(adventurer, enchantment);
        assertEquals(enchantment, adventurer.getEnchantment());
    }

    // Tests that enchantment is swapped and old enchantment is returned to inventory when inventory not full
    @Test
    void equipToAdventurerEnchantmentSwapInventory() {
        Adventurer adventurer = state.getAdventurer(0);
        Item oldEnchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment 1");
        adventurer.setEnchantment(oldEnchantment);
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment");
        guildService.equipToAdventurer(adventurer, enchantment);
        assertEquals(enchantment, adventurer.getEnchantment());
        assertEquals(oldEnchantment, state.getInventoryItem(0));
    }

    // Tests that enchantment is swapped and old enchantment is returned to storage when inventory is full
    @Test
    void equipToAdventurerEnchantmentSwapStorage() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item oldEnchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment 1");
        adventurer.setEnchantment(oldEnchantment);
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment");
        guildService.equipToAdventurer(adventurer, enchantment);
        assertEquals(enchantment, adventurer.getEnchantment());
        assertEquals(oldEnchantment, guild.getStorageItem(0));
    }

    // Tests that Max Health potions change the adventurers stats
    @Test
    void equipToAdventurerMaxHealthPotion() {
        Adventurer adventurer = state.getAdventurer(0);
        int healthBefore = adventurer.getMaxHealth();
        Item potion = new Item(0,1,0,0,0,10,ItemType.POTION,null,ItemRarity.COMMON,"Test Potion");
        guildService.equipToAdventurer(adventurer, potion);
        assertEquals(healthBefore+1, adventurer.getMaxHealth());
    }

    // Tests that Damage potions change the adventurers stats
    @Test
    void equipToAdventurerDamagePotion() {
        Adventurer adventurer = state.getAdventurer(0);
        int damageBefore = adventurer.getDamage();
        Item potion = new Item(1,0,0,0,0,10,ItemType.POTION,null,ItemRarity.COMMON,"Test Potion");
        guildService.equipToAdventurer(adventurer, potion);
        assertEquals(damageBefore+1, adventurer.getDamage());
    }

    // Tests that unequipAdventurer returns false if no adventurer is selected
    @Test
    void unequipAdventurerNoneSelected() {
        GuildActionResult result = guildService.unequipAdventurer(-1,-1);
        assertFalse(result.success());
    }

    // Tests that unequipAdventurer returns false if two adventurers are selected
    @Test
    void unequipAdventurerMultipleSelected() {
        GuildActionResult result = guildService.unequipAdventurer(0,0);
        assertFalse(result.success());
    }

    // Tests that all items are remove from a party adventurer and returned to inventory
    @Test
    void unequipAdventurerPartyAllItems() {
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate");
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment");
        adventurer.setWeapon(weapon);
        adventurer.setArmour(armour);
        adventurer.setEnchantment(enchantment);
        GuildActionResult result = guildService.unequipAdventurer(0,-1);
        assertTrue(result.success());
        assertNull(adventurer.getWeapon());
        assertNull(adventurer.getArmour());
        assertNull(adventurer.getEnchantment());
        assertEquals(3, state.getInventorySize());
    }

    // Tests that all items are remove from a reserve adventurer and returned to inventory
    @Test
    void unequipAdventurerReservesAllItems() {
        fillReserves(1);
        Adventurer adventurer = guild.getReserveAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Plate");
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Enchantment");
        adventurer.setWeapon(weapon);
        adventurer.setArmour(armour);
        adventurer.setEnchantment(enchantment);
        GuildActionResult result = guildService.unequipAdventurer(-1,0);
        assertTrue(result.success());
        assertNull(adventurer.getWeapon());
        assertNull(adventurer.getArmour());
        assertNull(adventurer.getEnchantment());
        assertEquals(3, state.getInventorySize());
    }

    // Tests that items are returned to storage if inventory is full
    @Test
    void unequipAdventurerInventoryFull() {
        fillInventory(5);
        Adventurer adventurer = state.getAdventurer(0);
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        GuildActionResult result = guildService.unequipAdventurer(0,-1);
        assertTrue(result.success());
        assertNull(adventurer.getWeapon());
        assertEquals(weapon, guild.getStorageItem(0));
    }

    // Tests that unequipping an adventurer with no item still returns true
    @Test
    void unequipAdventurerItemless() {
        GuildActionResult result = guildService.unequipAdventurer(0,-1);
        assertTrue(result.success());
        assertEquals(0, state.getInventorySize());
    }

    // Tests that sellItem returns false if no adventurer is selected
    @Test
    void sellItemNoneSelected() {
        GuildActionResult result = guildService.sellItem(-1,-1,1);
        assertFalse(result.success());
    }

    // Tests that sellItem returns false if two adventurers are selected
    @Test
    void sellItemMultipleSelected() {
        GuildActionResult result = guildService.sellItem(0,0,1);
        assertFalse(result.success());
    }

    // Tests selling item from storage for first 5 inventory pages
    @Test
    void sellItemStorage() {
        for (int i=0; i<5; i++) {
            state.setGold(0);
            fillStorage(5 * (i+1));
            GuildActionResult result = guildService.sellItem(0, -1, i + 1);
            assertTrue(result.success());
            assertEquals(5 * (i+1) - 1, guild.getStorageSize());
            assertEquals(5, state.getGold());
        }
    }

    // Tests selling item from inventory
    @Test
    void sellItemInventory() {
        fillInventory(1);
        GuildActionResult result = guildService.sellItem(-1,0,1);
        assertTrue(result.success());
        assertEquals(0, state.getInventorySize());
        assertEquals(5, state.getGold());
    }

    // Tests that canPayAdventurers returns true when they can pay their adventurers
    @Test
    void canPayAdventurersSuccess() {
        state.gainGold(100);
        GuildActionResult result = guildService.canPayAdventurers();
        assertTrue(result.success());
    }

    // Tests that canPayAdventurers returns false when they cannot afford the current party but can if they move their
    // adventurers around
    @Test
    void canPayAdventurersFailure() {
        fillParty(1);
        guild.addToReserves(new Adventurer(1,1,1,1,"TEST1", DamageType.SINGLE,1,1));
        state.setGold(state.getAdventurer(0).getPay() - 1);
        GuildActionResult result = guildService.canPayAdventurers();
        assertFalse(result.success());
        assertNotNull(result.errorMessage());
    }

    // Tests that canPayAdventurers returns false and null for errorMessage when there is no possible combination of
    // adventurers that they can afford to take on an adventure
    @Test
    void canPayAdventurersSoftlock() {
        GuildActionResult result = guildService.canPayAdventurers();
        assertFalse(result.success());
        assertNull(result.errorMessage());
    }

    // Tests ItemToString for stat values
    @Test
    void itemToStringStats() {
        Item item = new Item(1, 1, 0, 1, 1, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword");
        String intendedResult = "Test Sword\nDamage: +1 Max Health: +1 Perception: +1 Taunt: +1";
        assertEquals(intendedResult, guildService.itemToString(item));
    }

    // Tests ItemToString for null item
    @Test
    void itemToStringNull() {
        assertEquals("None", guildService.itemToString(null));
    }

    // Tests ItemToString for DamageTypes
    @Test
    void itemToStringDamageTypes() {
        Item item = new Item(0, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        assertEquals("Test Sword\n\nDamage Type: Single", guildService.itemToString(item));
        item = new Item(0, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SPLASH_3, ItemRarity.COMMON, "Test Sword");
        assertEquals("Test Sword\n\nDamage Type: Minor Splash", guildService.itemToString(item));
        item = new Item(0, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SPLASH_5, ItemRarity.COMMON, "Test Sword");
        assertEquals("Test Sword\n\nDamage Type: Splash", guildService.itemToString(item));
        item = new Item(0, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SPLASH_ALL, ItemRarity.COMMON, "Test Sword");
        assertEquals("Test Sword\n\nDamage Type: Major Splash", guildService.itemToString(item));
    }
}
