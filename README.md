# Authors
Archie Georgeson
Owen Menzies

# Command to run jar from terminal
java -jar age50_ome26_Deeprun.jar

# Command to build the application
First navigate into the terminal into the team-57 directory of the project. Then in the terminal, run the following 
command and wait for it to finish. This may take a while.

./gradlew build

The build will then be in the following location:

team-57/build/libs/seng201_team0-1.0-SNAPSHOT.jar

# Import into IntelliJ
Open Intellij on your device. Select the hamburger menu in the top left, hover over new and select Project from Version Control.
Paste the following link into the URL box:

https://eng-git.canterbury.ac.nz/seng201-2026/team-57.git

then press clone.

# How to play
Once running the jar, enter your name and select how many expeditions you would like to play.
Then select 3 of the 6 adventurers offered to you, they will comprise your starting party. Click continue and you will
be moved into the guild. There are three buttons in the toolbar, use these to navigate between the adventurer, items, and
market pages. In adventurers, you can manage all the adventurers in your party and in your reserve adventurers. In items,
you can manage all the items in your inventory, equip items to adventurers, and sell items. In the market you can purchase
more items and adventurers to increase the strength of your party. When you are ready, click begin adventure. You will
be faced with an event with multiple different choices to pick from. Some of these will reward you with gold and items. 
Others will trigger a fight. When in a fight the highlighted adventurer or monster is currently attacking. When one of your
adventurers is highlighted, select a monster to attack. When all monsters are defeated you progress to the next event, with
an option to end the adventure early. Whether the adventure ends by choice, a full party wipe, or completing a biome, you
will be returned back to the guild to regroup before heading out on another. The game ends when you win by reaching your 
specified number of expeditions, or lose when there is no way for you to afford another adventure. Good luck!

# Use of AI
The project used AI to speed up certain simple, repetitive tasks. 
Claude was used to generate the Encounters in EncounterGenerator, and, in assistance with Qwen AI, 
the monsters in MonsterGenerator. 
ChatGPT was used for the names in the NameGenerator.
ChatGPT was used for the names in the ItemGenerator.
