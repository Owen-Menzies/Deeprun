package seng201.team0.models;

import java.util.Random;

/**
 * A utility class used to generate names for Adventurers.
 */
public class NameGenerator {
    private static final String[] ADVENTURER_NAMES = {
            "Aelar", "Tharion", "Lyraen", "Kaelith", "Draeven",
            "Sylvara", "Morgran", "Elyndor", "Vaelis", "Zorath",
            "Nymeris", "Galdrin", "Faelwen", "Torvek", "Aeris",
            "Maldrak", "Selion", "Virelia", "Dravenor", "Calith",
            "Orin", "Velmira", "Thorne", "Isolde", "Kaelen",
            "Myrren", "Zareth", "Althir", "Bryndor", "Elira",
            "Varos", "Nyxen", "Talandra", "Rurik", "Vaelith",
            "Seren", "Korvak", "Liora", "Dain", "Zephros",
            "Ardyn", "Velora", "Thalric", "Ysera", "Fenric",
            "Aelric", "Morwen", "Kaida", "Lorcan", "Sylas",
            "Drystan", "Eira", "Vorin", "Maelis", "Torin",
            "Zyra", "Caldor", "Elowen", "Brakka", "Naelis",
            "Varyn", "Sable", "Theron", "Ilvara", "Korin",
            "Lyric", "Astraea", "Malrik", "Faelar", "Nyra",
            "Orik", "Velkan", "Syris", "Torran", "Eldra",
            "Kaevin", "Mireth", "Zorin", "Alira", "Drogath",
            "Selvara", "Vaelin", "Thessia", "Riven", "Aelora",
            "Brin", "Zalara", "Kethril", "Morlen", "Eryndor",
            "Luthien", "Varik", "Nyelle", "Damaris", "Toriel",
            "Zevara", "Calen", "Isryn", "Valkor", "Elric"
    };
    private final Random rand;
    private final int adventurerNameSize;

    /**
     * Instantiates NameGenerator.
     * @param rand the Random object of the game
     */
    public NameGenerator(Random rand) {
        this.rand = rand;
        adventurerNameSize = ADVENTURER_NAMES.length;
    }

    /**
     * Generates a name from ADVENTURER_NAMES.
     * @return a String of a name for an Adventurer
     */
    public String generateAdventurerName(){
        int index = rand.nextInt(adventurerNameSize);
        return ADVENTURER_NAMES[index];
    }
}
