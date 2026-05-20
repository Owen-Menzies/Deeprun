package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;

import static org.junit.jupiter.api.Assertions.*;

public class AdventureTest {
    private Adventurer adventurer;

    @BeforeEach
    public void setUp() {
        adventurer = new Adventurer(10,10,10,10,"Test Adventurer","", DamageType.SINGLE,10,10);
    }


    // Tests increaseStats()
    @Test
    public void TestIncreaseStats() {
        Item weapon = new Item(5, 5, 0, 5, 5, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        int currentDamage = adventurer.getDamage();
        int currentMaxHealth = adventurer.getMaxHealth();
        int currentPerception = adventurer.getPerception();
        int currentTaunt = adventurer.getTaunt();
        adventurer.setWeapon(weapon);
        assertEquals(currentDamage+weapon.damage(), adventurer.getDamage());
        assertEquals(currentMaxHealth+weapon.maxHealth(), adventurer.getMaxHealth());
        assertEquals(currentPerception+weapon.perception(), adventurer.getPerception());
        assertEquals(currentTaunt+weapon.taunt(), adventurer.getTaunt());
    }

    // Tests decreaseStats()
    @Test
    public void TestDecreaseStats() {
        Item weapon = new Item(5, 5, 0, 5, 5, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        int currentDamage = adventurer.getDamage();
        int currentMaxHealth = adventurer.getMaxHealth();
        int currentPerception = adventurer.getPerception();
        int currentTaunt = adventurer.getTaunt();
        adventurer.removeWeapon();
        assertEquals(currentDamage-weapon.damage(), adventurer.getDamage());
        assertEquals(currentMaxHealth-weapon.maxHealth(), adventurer.getMaxHealth());
        assertEquals(currentPerception-weapon.perception(), adventurer.getPerception());
        assertEquals(currentTaunt-weapon.taunt(), adventurer.getTaunt());
    }

    // Tests removeEnchantment()
    @Test
    public void testRemoveEnchantement() {
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword");
        adventurer.setEnchantment(enchantment);
        adventurer.removeEnchantment();
        assertEquals(null, adventurer.getEnchantment());
    }

    // Tests removeArmour()
    @Test
    public void testRemoveArmour() {
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword");
        adventurer.setArmour(armour);
        adventurer.removeArmour();
        assertEquals(null, adventurer.getArmour());
    }

    // Tests addTaunt()
    @Test
    public void testAddTaunt() {
        int currentTaunt = adventurer.getTaunt();
        adventurer.addTaunt(5);
        assertEquals(currentTaunt+5, adventurer.getTaunt());
    }

    // Tests subtractTaunt()
    @Test
    public void testSubtractTaunt() {
        int currentTaunt = adventurer.getTaunt();
        adventurer.subtractTaunt(5);
        assertEquals(currentTaunt-5, adventurer.getTaunt());
    }

    // Tests isNull in adventurer by equipping a null weapon to adventurer
    @Test
    public void isNullNotNull() {
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        Item weapon1 = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        assertThrows(NullPointerException.class, () -> adventurer.setWeapon(weapon1));
    }

    // Tests isNotNull by calling removeWeapon when weapon is null
    @Test
    public void isNotNullNull() {
        assertThrows(NullPointerException.class, () -> adventurer.removeWeapon());
    }

    // Tests changePay
    @Test
    public void testChangePay() {
        int currentPay = adventurer.getPay();
        adventurer.changePay(5);
        assertEquals(currentPay+5, adventurer.getPay());
    }

    // Tests setEnchantment throws when it is not an enchantment
    @Test
    public void testSetEnchantmentThrowsException() {
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        assertThrows(IllegalArgumentException.class, () -> adventurer.setEnchantment(weapon));
    }

    // Tests setArmour throws when it is not armour
    @Test
    public void testSetArmourThrowsException() {
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        assertThrows(IllegalArgumentException.class, () -> adventurer.setArmour(weapon));
    }

    // Tests setWeapon throws when it is not a weapon
    @Test
    public void testSetWeaponThrowsException() {
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword");
        assertThrows(IllegalArgumentException.class, () -> adventurer.setWeapon(enchantment));
    }

    // Tests swapEnchantment throws when item is not an enchantment
    @Test
    public void testSwapEnchantmentThrowsException() {
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword");
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setEnchantment(enchantment);
        assertThrows(IllegalArgumentException.class, () -> adventurer.swapEnchantment(weapon));
    }

    // Tests swapEnchantment()
    @Test
    public void testSwapEnchantmentSuccess() {
        Item enchantment1 = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword1");
        Item enchantment2 = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword");
        adventurer.setEnchantment(enchantment1);
        Item returned = adventurer.swapEnchantment(enchantment2);
        assertEquals(enchantment1, returned);
        assertEquals(enchantment2, adventurer.getEnchantment());
    }

    // Tests swapWeapon throws when item is not a weapon
    @Test
    public void testSwapWeaponThrowsException() {
        Item enchantment = new Item(5, 0, 0, 0, 0, 10, ItemType.ENCHANTMENT, null, ItemRarity.COMMON, "Test Sword");
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon);
        assertThrows(IllegalArgumentException.class, () -> adventurer.swapWeapon(enchantment));
    }

    // Tests swapWeapon()
    @Test
    public void testSwapWeaponSuccess() {
        Item weapon1 = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword1");
        Item weapon2 = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setWeapon(weapon1);
        Item returned = adventurer.swapWeapon(weapon2);
        assertEquals(weapon1, returned);
        assertEquals(weapon2, adventurer.getWeapon());
    }

    // Tests swapArmour throws when item is not armour
    @Test
    public void testSwapArmourThrowsException() {
        Item armour = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword");
        Item weapon = new Item(5, 0, 0, 0, 0, 10, ItemType.WEAPON, DamageType.SINGLE, ItemRarity.COMMON, "Test Sword");
        adventurer.setArmour(armour);
        assertThrows(IllegalArgumentException.class, () -> adventurer.swapArmour(weapon));
    }

    // Tests swapWeapon()
    @Test
    public void testSwapArmourSuccess() {
        Item armour1 = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword1");
        Item armour2 = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword");
        adventurer.setArmour(armour1);
        Item returned = adventurer.swapArmour(armour2);
        assertEquals(armour1, returned);
        assertEquals(armour2, adventurer.getArmour());
    }

    // Test usePotion() throws when item is not a potion
    @Test
    public void testUsePotionThrows() {
        Item armour1 = new Item(5, 0, 0, 0, 0, 10, ItemType.ARMOUR, null, ItemRarity.COMMON, "Test Sword1");
        assertThrows(IllegalArgumentException.class, () -> adventurer.usePotion(armour1));
    }

    // Test usePotion()
    @Test
    public void testUsePotionSuccess() {
        adventurer.takeDamage(1);
        int currentMaxHealth = adventurer.getMaxHealth();
        int currentDamage = adventurer.getDamage();
        int currentCurrentHealth = adventurer.getCurrentHealth();
        Item damagePotion = new Item(1,0,0,0,0,0,ItemType.POTION,null,ItemRarity.COMMON,"Test Sword");
        Item maxHealthPotion = new Item(0,1,0,0,0,0,ItemType.POTION,null,ItemRarity.COMMON,"Test Sword");
        Item healingPotion = new Item(0,0,1,0,0,0,ItemType.POTION,null,ItemRarity.COMMON,"Test Sword");
        adventurer.usePotion(damagePotion);
        assertEquals(currentDamage+1, adventurer.getDamage());
        adventurer.usePotion(maxHealthPotion);
        assertEquals(currentMaxHealth+1, adventurer.getMaxHealth());
        adventurer.usePotion(healingPotion);
        assertEquals(currentCurrentHealth+1, adventurer.getCurrentHealth());
    }
}
