package seng201.team0.unittests.models;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Item;
import seng201.team0.models.ItemGenerator;
import seng201.team0.models.ItemType;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ItemGeneratorTest {
    ItemGenerator itemGenerator = new ItemGenerator(new Random());

    @RepeatedTest(1000)
    void testItemGenerator(){
        assertEquals(ItemType.POTION, itemGenerator.generatePotionItem().type());
        assertEquals(Item.class,itemGenerator.generateItem().getClass());
    }
    @Test
    void testNullItem(){
        assertNull(itemGenerator.generateNullItem().name());

    }
}

