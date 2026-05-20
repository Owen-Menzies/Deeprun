package seng201.team0.unittests.services;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MonsterGeneratorTest {
    private List<Creature> monster = new ArrayList<>();


    @BeforeEach
    void SetupTests(){
    }

    @Test
    void testGetMonsterMultiple(){
        monster.add(MonsterGenerator.BANDIT.getMonster());

        assertEquals(MonsterGenerator.BANDIT.getMonster().getName(),monster.getFirst().getName());
        monster.addAll(MonsterGenerator.BANDIT_ARCHER.getMonster(3));
        assertEquals(MonsterGenerator.BANDIT_ARCHER.getMonster().getName(),monster.get(2).getName());

    }
}
