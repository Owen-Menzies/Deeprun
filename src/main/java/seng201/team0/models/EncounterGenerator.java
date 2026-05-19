package seng201.team0.models;

import seng201.team0.services.AdventureService;

import java.util.*;

/**
 * Creates different encounters.
 * uses Choice,ChoiceFight,ChoiceRandom,ChoiceReward to make lore and fights and rewards respectively
 */
public class EncounterGenerator {
    private List<Encounter> encounters;
    private Random rand;
    private AdventureService adventureService;
    private State state;
    private ItemGenerator itemGenerator;

    /**
     *
     * @param adventureService encounterService for Choice, ChoiceFight, ChoiceRandom and ChoiceReward to use
     * @param state state for Choice, ChoiceFight, ChoiceRandom and ChoiceReward to use
     */
    public EncounterGenerator(AdventureService adventureService, State state) {
        this.adventureService = adventureService;
        this.state = state;
        this.rand = state.getRand();
        this.itemGenerator = new ItemGenerator(rand);

    }

    public Encounter GoblinBridge(){
        // Goblin Toll bridge
        String goblinBridge = "A rickety wooden bridge spans a muddy river gorge. " +
                "Seated across it are five goblins, feet dangling, eating something rottern." +
                " A hand-painted sign reads: TOLL — 5,000,000 GOLD. One goblin waves cheerfully.";
        ChoiceReward rewardFightGoblins = new ChoiceReward(null,0,null,null
                ,10,10,List.of(itemGenerator.generatePotionItem()),null,state,20);

        List<Creature> monsters = new ArrayList<>();
        monsters.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monsters.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());


        Choice fightGoblins = new ChoiceFight("Battle the goblins",5,null,
                null,0,monsters, adventureService,rewardFightGoblins,state);

        Choice payToll = new ChoiceReward("Walk away",2,null,
                "You find a piece of gold in the dirt of the path",1,0,null,null,state,2);

        List<Choice> goblinBridgeSubchoices = new ArrayList<>();
        goblinBridgeSubchoices.add(fightGoblins);
        goblinBridgeSubchoices.add(payToll);
        Choice goblinBridgeChoice = new Choice("Toll bridge",10,goblinBridgeSubchoices,goblinBridge,state);
        return new Encounter(Biome.FOREST,5, "", goblinBridgeChoice);
    }

    public Encounter MerchantUnderAttack() {

        String encounterDescription = "Rounding a narrow market street you find a merchant pinned against his overturned cart, " +
                "three bandits rifling through his goods while a fourth holds a blade to his throat. " +
                "He catches your eye with a desperate look. The bandits haven't noticed you yet.";

        // ── DIRECT INTERVENTION ──────────────────────────────────────────────
        ChoiceReward rewardFight = new ChoiceReward(
                "The merchant's gratitude", 0, null,
                "The bandits scatter or fall. The merchant rights his cart with shaking hands. " +
                        "\"You saved everything I own,\" he breathes, pressing a purse into your hands and rummaging through his wares.",
                50, 30, List.of(itemGenerator.generateItem()), null, state, 15);

        List<Creature> monstersFight = new ArrayList<>();
        monstersFight.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersFight.add(MonsterGenerator.BANDIT_ARCHER.getMonster());

        Choice intervene = new ChoiceFight(
                "Intervene directly", 3, null,
                "You draw your weapons and charge the bandits. The merchant scrambles behind his overturned cart as you engage.",
                2, monstersFight, adventureService, rewardFight, state);

        // ── NEGOTIATE ────────────────────────────────────────────────────────
        ChoiceReward rewardNegotiateSuccess = new ChoiceReward(
                "The bandits accept", 2, null,
                "The bandit leader eyes your party, does the math, and decides a quick payout beats a losing fight. " +
                        "They take the coin and melt into the alleyways. The merchant sags with relief and offers you a finder's fee.",
                35, 15, List.of(itemGenerator.generatePotionItem()), null, state, 8);

        ChoiceReward rewardNegotiateFail = new ChoiceReward(
                "A hard-won rescue", 0, null,
                "The bandits weren't expecting a real fight. You make them regret it. " +
                        "The merchant offers what he can — he's still shaken but grateful.",
                30, 20, List.of(itemGenerator.generatePotionItem()), null, state, 10);

        List<Creature> monstersNegotiate = new ArrayList<>();
        monstersNegotiate.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersNegotiate.add(MonsterGenerator.BANDIT_ARCHER.getMonster());

        Choice negotiateFight = new ChoiceFight(
                "The bandits refuse", 2, null,
                "The leader spits at your offer. \"Pay up or step aside.\" He signals his crew and they turn on you instead.",
                4, monstersNegotiate, adventureService, rewardNegotiateFail, state);

        Map<Choice, Integer> negotiateOutcomes = new LinkedHashMap<>();
        negotiateOutcomes.put(rewardNegotiateSuccess, 2);
        negotiateOutcomes.put(negotiateFight, 1);

        Choice negotiate = new ChoiceRandom(
                "Attempt to negotiate", 1,
                negotiateOutcomes,
                "You step forward with hands raised, offering the bandit leader a small sum to walk away. " +
                        "He pauses, weighing his options.",
                state);

        // ── DISTRACTION ───────────────────────────────────────────────────────
        ChoiceReward rewardDistractionSuccess = new ChoiceReward(
                "The ruse works", 2, null,
                "The bandits spin around searching for the threat and the merchant bolts with his strongbox. " +
                        "By the time they realise the trick, everyone is gone. The merchant finds you a street over, " +
                        "breathless and grinning. He doesn't have much on him but insists you take it.",
                40, 10, null, null, state, 8);

        ChoiceReward rewardDistractionFail = new ChoiceReward(
                "Chaotic victory", 0, null,
                "It was messy, but the bandits are down and the merchant escaped with his goods. " +
                        "He circles back once the coast is clear and leaves a small reward tucked under a crate.",
                25, 20, List.of(itemGenerator.generatePotionItem()), null, state, 8);

        List<Creature> monstersDistraction = new ArrayList<>();
        monstersDistraction.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersDistraction.addAll(MonsterGenerator.BANDIT_ARCHER.getMonster(2));

        Choice distractionFight = new ChoiceFight(
                "The distraction backfires", 2, null,
                "One of the bandits doesn't fall for it and spots your party immediately. " +
                        "The leader rounds on you. \"Clever. Kill them.\"",
                0, monstersDistraction, adventureService, rewardDistractionFail, state);

        Map<Choice, Integer> distractionOutcomes = new LinkedHashMap<>();
        distractionOutcomes.put(rewardDistractionSuccess, 2);
        distractionOutcomes.put(distractionFight, 1);

        Choice distraction = new ChoiceRandom(
                "Create a distraction", 1,
                distractionOutcomes,
                "You slip around the corner and cause a loud commotion — toppling a stack of crates and " +
                        "shouting about city guards. The bandits hesitate.",
                state);

        // ── ROOT (max 3 subchoices) ───────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(intervene);
        subchoices.add(negotiate);
        subchoices.add(distraction);

        Choice root = new Choice("Merchant Under Attack", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 2, "", root);
    }

    public Encounter AbandonedTavern() {

        String encounterDescription = "A tavern sits at the end of a cobbled lane, its sign hanging by one chain, " +
                "windows dark. The door is ajar. From inside comes the faint clinking of bottles " +
                "and low, grumbling voices. A faded notice on the doorpost reads: CLOSED — PEST PROBLEM. " +
                "Someone has scrawled beneath it in fresh charcoal: they're still in there.";

        // ── SNEAK IN ──────────────────────────────────────────────────────────
        ChoiceReward rewardSneakSuccess = new ChoiceReward(
                "Cellars picked clean", 2, null,
                "You move through the dim taproom without a sound. The squatters are dead drunk in the corner booth, " +
                        "snoring over empty mugs. You help yourself to the coin box behind the bar and slip back out into the lane.",
                55, 20, null, null, state, 10);

        ChoiceReward rewardSneakFail = new ChoiceReward(
                "Caught red-handed", 0, null,
                "A floorboard gives way with a crack. The figures stir, then lunge. You fight your way out " +
                        "through a haze of spilled ale and broken furniture, pocketing what you can on the way.",
                20, 15, List.of(itemGenerator.generatePotionItem()), null, state, 8);

        List<Creature> monstersSneakFail = new ArrayList<>();
        monstersSneakFail.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersSneakFail.add(MonsterGenerator.BANDIT_ARCHER.getMonster());

        Choice sneakFight = new ChoiceFight(
                "You are spotted", 0, null,
                "A floorboard gives way with a crack. The figures stir, reach for weapons, and charge.",
                0, monstersSneakFail, adventureService, rewardSneakFail, state);

        Map<Choice, Integer> sneakOutcomes = new LinkedHashMap<>();
        sneakOutcomes.put(rewardSneakSuccess, 2);
        sneakOutcomes.put(sneakFight, 1);

        Choice sneak = new ChoiceRandom(
                "Sneak inside", 1,
                sneakOutcomes,
                "You ease the door open inch by inch and creep into the gloom, stepping around the worst " +
                        "of the creaking floorboards.",
                state);

        // ── KICK THE DOOR IN ──────────────────────────────────────────────────
        ChoiceReward rewardKickDoor = new ChoiceReward(
                "The tavern is yours", 0, null,
                "The squatters scramble for the back window the moment you come through the door. " +
                        "One trips over a stool and leaves his coin purse behind in his panic. " +
                        "You search the bar at your leisure and find the owner's lockbox still behind the counter.",
                45, 35, List.of(itemGenerator.generateItem()), null, state, 12);

        List<Creature> monstersKick = new ArrayList<>();
        monstersKick.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersKick.add(MonsterGenerator.GOBLIN_BRUTE.getMonster());

        Choice kickDoorFight = new ChoiceFight(
                "They don't scare easily", 0, null,
                "Rather than flee, the occupants overturn tables for cover and reach for their weapons. " +
                        "Apparently this lot has nowhere left to run.",
                0, monstersKick, adventureService, rewardKickDoor, state);

        Map<Choice, Integer> kickOutcomes = new LinkedHashMap<>();
        kickOutcomes.put(rewardKickDoor, 1);
        kickOutcomes.put(kickDoorFight, 2);

        Choice kickDoor = new ChoiceRandom(
                "Kick the door in", 2,
                kickOutcomes,
                "Subtlety is overrated. You put your boot through the door and announce your presence at full volume. " +
                        "There's a crash of chairs from inside.",
                state);

        // ── FIND THE OWNER ────────────────────────────────────────────────────
        ChoiceReward rewardOwnerFound = new ChoiceReward(
                "A grateful landlord", 3, null,
                "The owner is found two streets away, wringing his hands outside a neighbour's house. " +
                        "His eyes light up when you offer to clear the place out. He hands you a spare key and promises " +
                        "a cut of whatever is recovered — plus whatever the squatters had on them.",
                40, 40, List.of(itemGenerator.generateItem()), Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14);

        List<Creature> monstersOwner = new ArrayList<>();
        monstersOwner.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersOwner.addAll(MonsterGenerator.BANDIT_ARCHER.getMonster(2));

        Choice ownerFight = new ChoiceFight(
                "Clear the tavern", 2, null,
                "Key in hand, you head back and open the door properly. The squatters inside are not pleased " +
                        "to see new management has arrived.",
                1, monstersOwner, adventureService, rewardOwnerFound, state);

        List<Choice> ownerSubchoices = new ArrayList<>();
        ownerSubchoices.add(ownerFight);

        Choice findOwner = new Choice(
                "Find the owner", 1,
                ownerSubchoices,
                "There must be a landlord somewhere nearby. You ask around the lane until a nervous-looking " +
                        "man in an apron is pointed out to you.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(sneak);
        subchoices.add(kickDoor);
        subchoices.add(findOwner);

        Choice root = new Choice("The Abandoned Tavern", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 3, "", root);
    }

    public Encounter CollapsedBridge() {

        String encounterDescription = "The mountain path ends abruptly at a collapsed rope bridge. " +
                "Far below, a river churns white through a narrow gorge. On the far side, " +
                "a stone waystation promises shelter — and through its cracked window, " +
                "the glint of supply crates. A rusted iron handline still spans the gap, " +
                "bolted into the cliff face on both sides. Nearby, a precarious ledge path " +
                "winds down into the gorge itself. High above, a family of wyverns circles — " +
                "so far uninterested.";

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 1 — CROSS ON THE HANDLINE
        // ══════════════════════════════════════════════════════════════════

        // 1a) Handline holds — reach the waystation safely
        ChoiceReward rewardHandlineSuccess = new ChoiceReward(
                "Across — barely", 2, null,
                "The iron pins hold. You drag yourself to the far ledge, arms burning, " +
                        "and push open the waystation door. Inside: expedition supplies left by " +
                        "some previous party that never came back for them. You help yourself.",
                45, 20,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1),
                state, 12);

        // 1b) Handline snaps mid-crossing — wyverns close in on the commotion
        ChoiceReward rewardHandlineFightReward = new ChoiceReward(
                "Waystation, hard-won", 0, null,
                "The wyverns wheel off once they've lost interest. Shaken but alive, " +
                        "you limp into the waystation and raid its stores.",
                30, 20,
                List.of(itemGenerator.generatePotionItem()),
                null,
                state, 10);

        List<Creature> monstersHandline = new ArrayList<>();
        monstersHandline.addAll(MonsterGenerator.HARPY.getMonster(2));
        monstersHandline.add(MonsterGenerator.WYVERN.getMonster());

        Choice handlineFight = new ChoiceFight(
                "The line snaps — and the wyverns dive", 3, null,
                "A pin tears free mid-crossing. The chaos draws the circling wyverns straight at you. " +
                        "You haul yourself to a ledge and meet them there.",
                0, monstersHandline, adventureService, rewardHandlineFightReward, state);

        Map<Choice, Integer> handlineOutcomes = new LinkedHashMap<>();
        handlineOutcomes.put(rewardHandlineSuccess, 2);
        handlineOutcomes.put(handlineFight, 1);

        Choice crossHandline = new ChoiceRandom(
                "Cross on the handline", 1,
                handlineOutcomes,
                "You grip the iron cable and begin to haul yourself across hand over hand. " +
                        "The wind picks up. The cable groans.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 2 — DESCEND THE GORGE LEDGE PATH
        // ══════════════════════════════════════════════════════════════════

        // 2a) Gorge floor: discover a flooded smuggler's cache
        ChoiceReward rewardGorgeLoot = new ChoiceReward(
                "A smuggler's fortune, half-submerged", 3, null,
                "Wedged beneath an overhang, waterproofed in oilskin — a cache. " +
                        "Someone hid this and never came back. Their loss.",
                60, 40,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1),
                state, 18);

        // 2b) Gorge floor: ambushed by dire wolves denning in the ravine
        ChoiceReward rewardGorgeWolves = new ChoiceReward(
                "The den is yours now", 0, null,
                "The wolves are down. At the back of their den, half-covered in bones, " +
                        "you find what looks like a traveller's pack — untouched.",
                40, 20,
                List.of(itemGenerator.generatePotionItem()),
                null,
                state, 14);

        List<Creature> monstersGorge = new ArrayList<>();
        monstersGorge.addAll(MonsterGenerator.DIRE_WOLF.getMonster(3));

        Choice gorgeFight = new ChoiceFight(
                "Dire wolves in the ravine", 3, null,
                "You round a boulder and stumble into a wolf den. Three dire wolves rise, " +
                        "hackles up, blocking the only way forward.",
                1, monstersGorge, adventureService, rewardGorgeWolves, state);

        Map<Choice, Integer> gorgeOutcomes = new LinkedHashMap<>();
        gorgeOutcomes.put(rewardGorgeLoot, 1);
        gorgeOutcomes.put(gorgeFight, 2);

        Choice descendGorge = new ChoiceRandom(
                "Descend into the gorge", 2,
                gorgeOutcomes,
                "You pick your way down the crumbling ledge path into the roaring dark of the gorge. " +
                        "The river is loud here. Something lives down here.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 3 — REBUILD THE BRIDGE
        // ══════════════════════════════════════════════════════════════════

        // 3a) Bridge holds — harpies notice and attack mid-construction
        ChoiceReward rewardBridgeFightReward = new ChoiceReward(
                "Bridge complete, harpies routed", 0, null,
                "The bridge holds your weight. You cross and barricade the waystation, " +
                        "stripping it of everything useful before the next flock arrives.",
                55, 25,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1),
                state, 16);

        List<Creature> monstersBridge = new ArrayList<>();
        monstersBridge.addAll(MonsterGenerator.HARPY.getMonster(3));

        Choice bridgeFight = new ChoiceFight(
                "Harpies attack during construction", 4, null,
                "The hammering draws a nesting flock of harpies from the cliff face above. " +
                        "They descend in a screaming mass before the bridge is fully set.",
                2, monstersBridge, adventureService, rewardBridgeFightReward, state);

        // 3b) Bridge collapses under first person — everyone must find another way
        ChoiceReward rewardBridgeCollapse = new ChoiceReward(
                "Survived the fall", 2, null,
                "The first person across tumbles into the safety line just in time. " +
                        "You salvage what you can from the gorge bank before regrouping on the road.",
                35, 15,
                null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 2),
                state, 6);

        Map<Choice, Integer> bridgeOutcomes = new LinkedHashMap<>();
        bridgeOutcomes.put(bridgeFight, 2);
        bridgeOutcomes.put(rewardBridgeCollapse, 1);

        Choice rebuildBridge = new ChoiceRandom(
                "Attempt to rebuild the bridge", 2,
                bridgeOutcomes,
                "You scavenge timber from a collapsed lean-to nearby and begin lashing together " +
                        "a rough replacement. It takes time — and the noise carries.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // ROOT
        // ══════════════════════════════════════════════════════════════════

        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(crossHandline);
        subchoices.add(descendGorge);
        subchoices.add(rebuildBridge);

        Choice root = new Choice(
                "Collapsed Bridge", 2, subchoices, encounterDescription, state);

        return new Encounter(Biome.MOUNTAINS, 3, "", root);
    }

    public Encounter GraveyardShift() {

        String encounterDescription = "The city's eastern graveyard backs up against the old district wall. " +
                "A night watchman is slumped against the iron gate, very much alive but very much asleep, " +
                "his lantern guttering low. Beyond the gate, between the headstones, shapes are moving. " +
                "Not animals. The lock on the gate hangs open.";

        // ── WAKE THE WATCHMAN ─────────────────────────────────────────────────
        ChoiceReward rewardWatchmanCoward = new ChoiceReward(
                "On your own then", 2, null,
                "The watchman opens one eye, takes in the moving shapes behind you, and resolutely closes it again. " +
                        "\"I don't get paid enough for that,\" he mutters, pulling his collar up. " +
                        "He does slide his ring of keys toward you without being asked.",
                20, 10, null, null, state, 3);

        List<Creature> monstersWatchman = new ArrayList<>();
        monstersWatchman.addAll(MonsterGenerator.ZOMBIE.getMonster(3));
        monstersWatchman.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));

        ChoiceReward rewardWatchmanHelps = new ChoiceReward(
                "Graveyard cleared", 0, null,
                "To his credit the watchman fights decently once roused. Afterwards he files through his coat " +
                        "pockets and produces a crumpled city bounty note — undead in the graveyard, who knew. " +
                        "He stamps it paid on the spot.",
                50, 20, List.of(itemGenerator.generatePotionItem()), null, state, 12);

        Choice watchmanFight = new ChoiceFight(
                "Head inside together", 2, null,
                "The watchman grabs his halberd with more confidence than you expected and follows you through the gate.",
                1, monstersWatchman, adventureService, rewardWatchmanHelps, state);

        List<Choice> watchmanSubchoices = new ArrayList<>();
        watchmanSubchoices.add(rewardWatchmanCoward);
        watchmanSubchoices.add(watchmanFight);

        Choice wakeWatchman = new Choice(
                "Wake the watchman", 1,
                watchmanSubchoices,
                "You shake the guard by the shoulder. He snorts awake, hand flying to his halberd, " +
                        "then blinks at you with bleary suspicion.",
                state);

        // ── GO IN QUIETLY ─────────────────────────────────────────────────────
        ChoiceReward rewardQuietSuccess = new ChoiceReward(
                "Undisturbed findings", 2, null,
                "Moving carefully between the headstones you find the source — a freshly disturbed grave, " +
                        "dirt piled to one side. Whatever crawled out left behind a burial cache. " +
                        "Grave goods, untouched for decades.",
                35, 45, List.of(itemGenerator.generateItem()), null, state, 11);

        ChoiceReward rewardQuietFail = new ChoiceReward(
                "Surrounded", 0, null,
                "You dispatch what you can see — only to find more shapes closing in from the tree line. " +
                        "You fight back to the gate and slam it shut behind you, breathing hard. " +
                        "The watchman doesn't stir.",
                25, 15, List.of(itemGenerator.generatePotionItem()), null, state, 9);

        List<Creature> monstersQuiet = new ArrayList<>();
        monstersQuiet.addAll(MonsterGenerator.ZOMBIE.getMonster(2));
        monstersQuiet.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));

        Choice quietFight = new ChoiceFight(
                "They close in", 0, null,
                "A twig snaps underfoot. The shapes turn in unison and begin moving toward you with grim purpose.",
                0, monstersQuiet, adventureService, rewardQuietFail, state);

        Map<Choice, Integer> quietOutcomes = new LinkedHashMap<>();
        quietOutcomes.put(rewardQuietSuccess, 1);
        quietOutcomes.put(quietFight, 2);

        Choice goInQuietly = new ChoiceRandom(
                "Slip inside quietly", 1,
                quietOutcomes,
                "You ease the gate open and move low between the headstones, keeping to the shadows. " +
                        "The shapes haven't noticed you yet.",
                state);

        // ── LOOK FOR ANOTHER WAY IN ───────────────────────────────────────────
        ChoiceReward rewardWallSuccess = new ChoiceReward(
                "Grave goods recovered", 0, null,
                "From the top of the wall you count only three of them, slow and spread apart. " +
                        "You drop in behind the nearest before it can react. The others are dealt with cleanly. " +
                        "A systematic search of the grounds turns up a groundskeeper's stash — tools, coin, " +
                        "and a locked box that yields to persuasion.",
                60, 25, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 15);

        List<Creature> monstersWall = new ArrayList<>();
        monstersWall.addAll(MonsterGenerator.ZOMBIE.getMonster(2));
        monstersWall.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersWall.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(2));

        Choice wallFight = new ChoiceFight(
                "Drop in from above", 2, null,
                "You haul yourselves over the wall and drop into the graveyard behind the undead. " +
                        "Surprise is entirely on your side.",
                3, monstersWall, adventureService, rewardWallSuccess, state);

        List<Choice> wallSubchoices = new ArrayList<>();
        wallSubchoices.add(wallFight);

        Choice climbWall = new Choice(
                "Scale the perimeter wall", 1,
                wallSubchoices,
                "The gate is one option. The crumbling district wall bordering the graveyard is another. " +
                        "You work your way around to a section low enough to climb, peering over to assess what you are dealing with.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(wakeWatchman);
        subchoices.add(goInQuietly);
        subchoices.add(climbWall);

        Choice root = new Choice("Graveyard Shift", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 4, "", root);
    }

    public Encounter AbandonedMineEntrance() {

        String encounterDescription = "A worked tunnel mouth gapes in the mountainside, " +
                "its timber supports rotted but holding. Someone dug deep here once — " +
                "ore-carts still sit on rusted rails disappearing into the dark. " +
                "A faded company banner hangs over the entrance: the Ironpeak Mining Consortium, " +
                "dissolved decades ago. Scattered outside are the remnants of a camp: " +
                "a toppled foreman's chest, a locked equipment shed, and the remains of a " +
                "cook-fire still warm. Whoever was here left in a hurry. " +
                "From somewhere deep in the tunnel comes a rhythmic, mechanical grinding.";

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 1 — ENTER THE MINE
        // ══════════════════════════════════════════════════════════════════

        // 1a) Deep shaft — crack the ore-vault, but wake the golem guardian
        ChoiceReward rewardVaultReward = new ChoiceReward(
                "The vault cracks open", 0, null,
                "The lock yields. Inside: refined ore bars, gemstones, and sealed expedition " +
                        "supplies the Consortium never retrieved. You fill every spare pocket.",
                70, 40,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 2, itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1),
                state, 22);

        List<Creature> monstersGolem = new ArrayList<>();
        monstersGolem.addAll(MonsterGenerator.GOLEM.getMonster(2));

        Choice fightGolem = new ChoiceFight(
                "Force the vault — wake the guardian", 5, null,
                "The grinding grows louder as you chisel at the vault door. " +
                        "A shape fills the tunnel behind you: a golem of compacted ore and " +
                        "iron bolts, its eyes glowing dull orange. It does not speak. It charges.",
                0, monstersGolem, adventureService, rewardVaultReward, state);

        // 1b) Upper gallery — find a survivor and escort them out
        ChoiceReward rewardSurvivorEscort = new ChoiceReward(
                "A miner's gratitude", 3, null,
                "The old miner limps into daylight clutching a worn satchel. " +
                        "\"Took everything I had left in there,\" he says, pressing coins and a " +
                        "battered kit into your hands. \"Take it. You earned it.\"",
                50, 20,
                List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1),
                state, 14);

        List<Creature> monstersSurvivorPath = new ArrayList<>();
        monstersSurvivorPath.addAll(MonsterGenerator.CAVE_BAT.getMonster(8));
        monstersSurvivorPath.add(MonsterGenerator.SPIDER_BROODMOTHER.getMonster());

        Choice escortSurvivor = new ChoiceFight(
                "Clear the gallery — escort the survivor", 4, null,
                "A faint voice echoes from the upper gallery. A miner, trapped for two days, " +
                        "too injured to fight through the infestation blocking the exit tunnel. " +
                        "You find the source of it: a broodmother and her bats, nesting in the only way out.",
                1, monstersSurvivorPath, adventureService, rewardSurvivorEscort, state);

        List<Choice> mineSubchoices = new ArrayList<>();
        mineSubchoices.add(fightGolem);
        mineSubchoices.add(escortSurvivor);

        Choice enterMine = new Choice(
                "Enter the mine", 2, mineSubchoices,
                "You take a torch from the camp and step inside. The rails lead two ways: " +
                        "down toward a heavy vault door, or up toward the sound of a faint voice.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 2 — SEARCH THE CAMP
        // ══════════════════════════════════════════════════════════════════

        // 2a) Foreman's chest — locked, pry it open
        ChoiceReward rewardForemanChest = new ChoiceReward(
                "The foreman's emergency cache", 2, null,
                "Inside the chest: a ledger, a company seal worth melting down, " +
                        "emergency rations, and a sealed coin purse marked 'PAYROLL — DO NOT TOUCH'. " +
                        "You touch it.",
                55, 25,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 2),
                state, 12);

        // 2b) Equipment shed — inhabited by plague rats
        ChoiceReward rewardShedFightReward = new ChoiceReward(
                "The shed is yours", 0, null,
                "You kick open the shed and deal with its tenants. Inside: mining tools " +
                        "with good steel, spare lamp oil, and a locked strongbox under a workbench.",
                40, 15,
                List.of(itemGenerator.generatePotionItem()),
                null,
                state, 10);

        List<Creature> monstersShed = new ArrayList<>();
        monstersShed.addAll(MonsterGenerator.PLAGUE_RAT.getMonster(3));

        Choice shedFight = new ChoiceFight(
                "Pry open the equipment shed", 2, null,
                "The shed door bursts open and a tide of plague rats boils out, " +
                        "driven mad by days of confinement. They're on you before you can step back.",
                0, monstersShed, adventureService, rewardShedFightReward, state);

        // 2c) Cook-fire — still warm, search the surrounding area
        ChoiceReward rewardCookfire = new ChoiceReward(
                "Abandoned in haste", 1, null,
                "Dropped in the scramble to flee: a full coin purse, a sealed " +
                        "medicine pouch, and a half-eaten loaf that still won't kill you. " +
                        "Whoever left these isn't coming back.",
                35, 20,
                null,
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1),
                state, 7);

        List<Choice> campSubchoices = new ArrayList<>();
        campSubchoices.add(rewardForemanChest);
        campSubchoices.add(shedFight);
        campSubchoices.add(rewardCookfire);

        Choice searchCamp = new Choice(
                "Search the camp", 1, campSubchoices,
                "You leave the mine for now and pick through the abandoned camp. " +
                        "Three things stand out: the foreman's chest, the locked equipment shed, " +
                        "and the still-warm cook-fire with packs scattered around it.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // BRANCH 3 — INVESTIGATE THE GRINDING SOUND
        // ══════════════════════════════════════════════════════════════════

        // 3a) The golem is non-hostile — if you're careful
        ChoiceReward rewardObserveGolem = new ChoiceReward(
                "A ghost in the machine", 3, null,
                "The golem never acknowledges you. It simply works, endlessly sorting ore " +
                        "that will never be shipped. On its cart: refined ingots ready for transport, " +
                        "left behind when the Consortium collapsed. You take them.",
                65, 30,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 2),
                state, 16);

        ChoiceReward rewardObserveFightReward = new ChoiceReward(
                "Golem down, loot recovered", 0, null,
                "The thing fought like it was built to — because it was. " +
                        "You crack open its chest cavity and find the operator's cache still inside: " +
                        "tools, coin, and a sealed directive that's now yours to ignore.",
                50, 30,
                List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1),
                state, 18);

        List<Creature> monstersObserve = new ArrayList<>();
        monstersObserve.addAll(MonsterGenerator.GOLEM.getMonster(2));

        Choice observeFight = new ChoiceFight(
                "It notices you — fight", 4, null,
                "The moment you reach for the ingots the golem's head swivels. " +
                        "Its orange eyes fix on you. Its fist raises. " +
                        "Apparently the Consortium's instructions included 'protect stock at all costs'.",
                2, monstersObserve, adventureService, rewardObserveFightReward, state);

        Map<Choice, Integer> observeOutcomes = new LinkedHashMap<>();
        observeOutcomes.put(rewardObserveGolem, 1);
        observeOutcomes.put(observeFight, 2);

        Choice investigateGrinding = new ChoiceRandom(
                "Investigate the grinding sound", 2,
                observeOutcomes,
                "You ease down the main rail toward the noise. The tunnel opens into a " +
                        "vaulted sorting chamber — and there it is: a company golem, still operating, " +
                        "sorting ore by rote. It hasn't stopped in decades. It doesn't seem to see you. Yet.",
                state);

        // ══════════════════════════════════════════════════════════════════
        // ROOT
        // ══════════════════════════════════════════════════════════════════

        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(enterMine);
        subchoices.add(searchCamp);
        subchoices.add(investigateGrinding);

        Choice root = new Choice(
                "Abandoned Mine Entrance", 2, subchoices, encounterDescription, state);

        return new Encounter(Biome.MOUNTAINS, 4, "", root);
    }

    public Encounter TheForger() {

        String encounterDescription = "Tucked between a tannery and a collapsed cooperage, a narrow shopfront " +
                "shows a faint light behind oiled paper windows. A small brass plate beside the door reads: " +
                "ALDRIC VOSS — DOCUMENTS & CERTIFICATIONS. " +
                "You have heard the name before. Every criminal in the city has heard the name before. " +
                "The question is what brings you to his door.";

        // ── BUY DOCUMENTS ─────────────────────────────────────────────────────
        ChoiceReward rewardBuyClean = new ChoiceReward(
                "Legitimate as you like", 3, null,
                "Aldric doesn't ask questions. He takes your coin, scratches his pen across a sheet of " +
                        "official-looking vellum, and slides it across the counter with a wax seal that looks " +
                        "entirely real. You leave feeling considerably more respectable than when you arrived.",
                0, 0, List.of(itemGenerator.generateItem()), null, state, 8);

        ChoiceReward rewardBuyFake = new ChoiceReward(
                "Spotted at the checkpoint", 1, null,
                "The documents looked perfect. A particularly sharp-eyed city guard disagreed. " +
                        "You talk your way clear but the papers are confiscated and your coin is gone. " +
                        "At least nobody followed you.",
                0, 0, null, null, state, 2);

        Map<Choice, Integer> buyOutcomes = new LinkedHashMap<>();
        buyOutcomes.put(rewardBuyClean, 2);
        buyOutcomes.put(rewardBuyFake, 1);

        Choice buyDocuments = new ChoiceRandom(
                "Purchase documents", 2,
                buyOutcomes,
                "You knock twice, wait, knock once. The door opens a crack. A pale eye regards you. " +
                        "You name your price and slide forty gold under the gap. The door opens fully.",
                state);

        // ── ROB HIM ───────────────────────────────────────────────────────────
        ChoiceReward rewardRobSuccess = new ChoiceReward(
                "A productive visit", 0, null,
                "Aldric keeps his hands where you can see them and his mouth shut — a professional to the last. " +
                        "His strongbox is behind a loose hearthstone, exactly where you guessed it would be. " +
                        "Documents, seals, coin. You take the lot.",
                70, 50, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14);
        ChoiceReward rewardRobFail = new ChoiceReward(
                "Not as defenceless as he looked", 0, null,
                "The little man moves faster than expected. A hidden lever drops a grate and suddenly " +
                        "the room is considerably more crowded than it was. You fight your way out empty-handed " +
                        "and rather embarrassed.",
                15, 10, null, null, state, 4);

        List<Creature> monstersRob = new ArrayList<>();
        monstersRob.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersRob.add(MonsterGenerator.BANDIT_ARCHER.getMonster());

        Choice robFight = new ChoiceFight(
                "Guards drop from the ceiling", 0, null,
                "A hidden lever triggers somewhere behind the counter. A grate swings open in the ceiling " +
                        "and three hired thugs drop into the room between you and the door.",
                0, monstersRob, adventureService, rewardRobFail, state);

        Map<Choice, Integer> robOutcomes = new LinkedHashMap<>();
        robOutcomes.put(rewardRobSuccess, 1);
        robOutcomes.put(robFight, 2);

        Choice robHim = new ChoiceRandom(
                "Rob the forger", 2,
                robOutcomes,
                "You let him open the door fully before pushing inside, blade first. " +
                        "Aldric backs against the counter with practiced calm. A man in his trade has been here before.",
                state);

        // ── TIP OFF THE CITY GUARD ────────────────────────────────────────────
        ChoiceReward rewardTipoffClean = new ChoiceReward(
                "Civic duty rewarded", 3, null,
                "The guard captain listens with a straight face and an expression that suggests she already " +
                        "knew and was waiting for an excuse. The raid happens at dawn. " +
                        "An envelope arrives at your lodgings by midday — informant's fee, no questions asked.",
                60, 30, List.of(itemGenerator.generatePotionItem()), null, state, 10);

        List<Creature> monstersTipoff = new ArrayList<>();
        monstersTipoff.addAll(MonsterGenerator.BANDIT.getMonster(2));
        monstersTipoff.add(MonsterGenerator.GOBLIN_BRUTE.getMonster());

        ChoiceReward rewardTipoffAmbush = new ChoiceReward(
                "Bounty collected", 0, null,
                "Aldric's men were waiting. Someone in the guard leaks, apparently. " +
                        "You deal with the ambush and collect the bounty anyway — the captain pays on results, not process.",
                40, 20, List.of(itemGenerator.generatePotionItem()), null, state, 10);

        Choice tipoffFight = new ChoiceFight(
                "Aldric's men intercept you", 1, null,
                "Halfway to the guard post a whistle sounds from a rooftop above. " +
                        "Three figures drop into the lane ahead of you. Aldric has friends watching his street.",
                2, monstersTipoff, adventureService, rewardTipoffAmbush, state);

        Map<Choice, Integer> tipoffOutcomes = new LinkedHashMap<>();
        tipoffOutcomes.put(rewardTipoffClean, 1);
        tipoffOutcomes.put(tipoffFight, 1);

        Choice tipOff = new ChoiceRandom(
                "Tip off the city guard", 2,
                tipoffOutcomes,
                "A forger this well known is worth something to the right people. " +
                        "You turn from the door and head toward the guard post two streets north.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(buyDocuments);
        subchoices.add(robHim);
        subchoices.add(tipOff);

        Choice root = new Choice("The Forger", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 3, "", root);
    }

    public Encounter TheHermitsHut() {

        String encounterDescription = "A thin trail of smoke rises through the canopy ahead. Following it leads " +
                "you to a moss-covered hut barely distinguishable from the undergrowth around it. " +
                "Bundles of dried herbs hang from the eaves. A crow regards you from the roof with " +
                "evident disapproval. The door is open and from inside comes the smell of something " +
                "cooking and the sound of someone muttering to themselves at length and with conviction.";

        // ── CALL OUT A GREETING ───────────────────────────────────────────────
        ChoiceReward rewardGreetingWelcome = new ChoiceReward(
                "A surprisingly good meal", 3, null,
                "The muttering stops. A wiry old woman appears in the doorway, looks your party up and down, " +
                        "and apparently decides you will do. You spend an hour eating surprisingly good stew " +
                        "and listening to opinions about the forest you will not soon forget. " +
                        "She sends you off with a bundle from her shelves, pressed into your hands without ceremony.",
                20, 10, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 8);

        ChoiceReward rewardGreetingHostile = new ChoiceReward(
                "Firmly redirected", 2, null,
                "The muttering stops. Something is thrown at the door from inside, hitting it with considerable " +
                        "force. A voice informs you, with impressive specificity, where you can go and how to get there. " +
                        "You find a small cache of supplies left on a stump a little further down the path — " +
                        "whether by the hermit or someone else entirely is unclear.",
                15, 15, null, null, state, 4);

        Map<Choice, Integer> greetingOutcomes = new LinkedHashMap<>();
        greetingOutcomes.put(rewardGreetingWelcome, 1);
        greetingOutcomes.put(rewardGreetingHostile, 1);

        Choice callGreeting = new ChoiceRandom(
                "Call out a greeting", 1,
                greetingOutcomes,
                "You stop at the treeline and announce yourself politely. The muttering inside pauses.",
                state);

        // ── SEARCH THE AREA ───────────────────────────────────────────────────
        ChoiceReward rewardSearchCache = new ChoiceReward(
                "Useful findings", 3, null,
                "Behind the hut you find a small garden, a woodpile, and a leather satchel hanging " +
                        "from a branch that was almost certainly not meant for you. " +
                        "You leave the garden alone. The satchel comes with you.",
                25, 20, List.of(itemGenerator.generateItem()), null, state, 9);

        List<Creature> monstersSearch = new ArrayList<>();
        monstersSearch.addAll(MonsterGenerator.DIRE_WOLF.getMonster(2));
        monstersSearch.add(MonsterGenerator.CAVE_BAT.getMonster());

        ChoiceReward rewardSearchFail = new ChoiceReward(
                "Chased off empty handed", 0, null,
                "The undergrowth around the hut turns out to be considerably more occupied than it looked. " +
                        "You fight your way clear and decide this particular hermit has adequate security.",
                10, 10, null, null, state, 5);

        Choice searchFight = new ChoiceFight(
                "Something moves in the undergrowth", 0, null,
                "The bushes around the hut erupt. A pair of wolves, large and clearly territorial, " +
                        "come out of the treeline at speed. The crow on the roof watches with interest.",
                1, monstersSearch, adventureService, rewardSearchFail, state);

        Map<Choice, Integer> searchOutcomes = new LinkedHashMap<>();
        searchOutcomes.put(rewardSearchCache, 1);
        searchOutcomes.put(searchFight, 2);

        Choice searchArea = new ChoiceRandom(
                "Search the area", 1,
                searchOutcomes,
                "While whoever lives here is occupied inside you slip around the perimeter of the hut, " +
                        "eyes open for anything useful left outside.",
                state);

        // ── KNOCK AND OFFER TO TRADE ──────────────────────────────────────────
        ChoiceReward rewardTradeSuccess = new ChoiceReward(
                "A fair exchange", 3, null,
                "The old woman trades shrewdly and without sentiment. You come away having spent " +
                        "more than you intended and feeling inexplicably good about it. " +
                        "Whatever she put in that last vial is probably legal in most jurisdictions.",
                0, 0, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 11);

        ChoiceReward rewardTradePoor = new ChoiceReward(
                "Nothing to trade", 2, null,
                "The door opens a crack. An eye looks at what you are offering. The door closes. " +
                        "After a long pause a single potion is pushed under the gap with one gnarled finger " +
                        "and you hear the bolt slide home. Apparently that is that.",
                0, 0, List.of(itemGenerator.generatePotionItem()), null, state, 5);

        Map<Choice, Integer> tradeOutcomes = new LinkedHashMap<>();
        tradeOutcomes.put(rewardTradeSuccess, 1);
        tradeOutcomes.put(rewardTradePoor, 1);

        Choice knockTrade = new ChoiceRandom(
                "Knock and offer to trade", 1,
                tradeOutcomes,
                "You approach the door and knock twice, holding up your pack where it can be seen " +
                        "through the gap in the doorframe. Everyone in the forest wants something.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(callGreeting);
        subchoices.add(searchArea);
        subchoices.add(knockTrade);

        Choice root = new Choice("The Hermit's Hut", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 3, "", root);
    }

    public Encounter TheWoundedHunter() {

        String encounterDescription = "The sound reaches you before the sight — a low, controlled breathing " +
                "that speaks of someone managing significant pain. Propped against the roots of a great oak " +
                "is a hunter, one leg trapped beneath a fallen branch of considerable size. His bow lies " +
                "just out of reach. He watches your approach with eyes that are alert and cautious in equal measure. " +
                "'I'd offer to stand,' he says, 'but circumstances prevent it.'";

        // ── LIFT THE BRANCH ───────────────────────────────────────────────────
        ChoiceReward rewardLiftReward = new ChoiceReward(
                "A hunter's gratitude", 3, null,
                "It takes three of you to shift the branch. The hunter gets his feet under him slowly, " +
                        "tests the leg, and nods once. He is not a man who says thank you easily but he manages it. " +
                        "He reaches into his coat and produces a small wrapped bundle — a good day's take before " +
                        "the branch had other ideas. He presses it on you and limps off into the trees.",
                30, 20, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 10);

        Choice liftBranch = new ChoiceReward(
                "Lift the branch", 2, null,
                "You put your shoulders into it. The hunter grits his teeth and pulls himself clear " +
                        "the moment there is room to do so.",
                30, 20, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 10);

        // ── ASK WHAT HE KNOWS ─────────────────────────────────────────────────
        ChoiceReward rewardKnowsSafe = new ChoiceReward(
                "Useful intelligence", 3, null,
                "The hunter knows this forest the way most people know their own kitchen. " +
                        "He describes a game trail that cuts two hours off your path, a hollow tree " +
                        "with a ranger's cache inside, and warns you away from the northern ridge entirely. " +
                        "'Something big moved in three days ago,' he says. 'I'm not paid enough to find out what.' " +
                        "The cache is exactly where he said.",
                40, 20, List.of(itemGenerator.generateItem()), null, state, 11);

        List<Creature> monstersKnows = new ArrayList<>();
        monstersKnows.addAll(MonsterGenerator.DIRE_WOLF.getMonster(2));
        monstersKnows.add(MonsterGenerator.HARPY.getMonster());

        ChoiceReward rewardKnowsDanger = new ChoiceReward(
                "He wasn't wrong", 0, null,
                "The cache is real. So is whatever has been stalking the area since you found it. " +
                        "You fight your way clear and resolve to listen more carefully next time a wounded man " +
                        "tells you to avoid somewhere.",
                20, 15, List.of(itemGenerator.generatePotionItem()), null, state, 8);

        Choice dangerFight = new ChoiceFight(
                "Something found you first", 0, null,
                "The ranger's cache is nestled in a hollow oak exactly as described. " +
                        "Something large and territorial has apparently had the same idea.",
                0, monstersKnows, adventureService, rewardKnowsDanger, state);

        Map<Choice, Integer> knowsOutcomes = new LinkedHashMap<>();
        knowsOutcomes.put(rewardKnowsSafe, 1);
        knowsOutcomes.put(dangerFight, 1);

        Choice askWhatHeKnows = new ChoiceRandom(
                "Ask what he knows", 1,
                knowsOutcomes,
                "A man who hunts this forest for a living knows things worth knowing. " +
                        "You crouch beside him and ask what he has seen lately.",
                state);

        // ── TAKE HIS GEAR AND LEAVE ───────────────────────────────────────────
        ChoiceReward rewardTakeGearLeave = new ChoiceReward(
                "Walked away richer", 2, null,
                "He watches you take the bow without a word. His expression says everything his mouth doesn't. " +
                        "You are fifty yards down the path when something hits a tree trunk next to your head " +
                        "— a throwing knife, from a man with a broken leg and apparently excellent aim. " +
                        "A warning, not a miss. You keep walking.",
                0, 0, List.of(itemGenerator.generateItem()), null, state, 1);

        List<Creature> monstersTakeGear = new ArrayList<>();
        monstersTakeGear.add(MonsterGenerator.WEREWOLF.getMonster());

        ChoiceReward rewardTakeGearFight = new ChoiceReward(
                "Poetic justice", 0, null,
                "Whatever has been tracking the hunter all morning catches up with you instead — " +
                        "apparently you inherited more than his bow. " +
                        "You deal with it and reflect that the forest has a long memory.",
                10, 10, null, null, state, 0);

        Choice takeGearFight = new ChoiceFight(
                "Something was following him", 0, null,
                "You are barely out of sight of the oak when a shape drops from the canopy ahead. " +
                        "Large. Fast. It was tracking the hunter. Now it is tracking you.",
                0, monstersTakeGear, adventureService, rewardTakeGearFight, state);

        Map<Choice, Integer> takeGearOutcomes = new LinkedHashMap<>();
        takeGearOutcomes.put(rewardTakeGearLeave, 1);
        takeGearOutcomes.put(takeGearFight, 2);

        Choice takeGearAndLeave = new ChoiceRandom(
                "Take his gear and leave", 1,
                takeGearOutcomes,
                "He can't stop you and you both know it. His bow is a fine one. " +
                        "You reach for it.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(liftBranch);
        subchoices.add(askWhatHeKnows);
        subchoices.add(takeGearAndLeave);

        Choice root = new Choice("The Wounded Hunter", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 3, "", root);
    }

    public Encounter SpiderSilkAndWarnings() {

        String encounterDescription = "The path ahead is wrong. It takes a moment to place why — the undergrowth " +
                "on either side is laced with threads of silk, fine enough to miss in poor light but catching " +
                "the afternoon sun now in long silver lines between the branches. A cartwheel lies abandoned " +
                "in the ditch, wrapped almost entirely in webbing. Sitting on a milestone at the edge of the " +
                "silk line is a young farmhand, knees together, not moving, staring at the trees. " +
                "He looks up when you approach. 'They took my horse,' he says. 'Twenty minutes ago.'";

        // ── FOLLOW THE SILK INTO THE TREES ────────────────────────────────────
        ChoiceReward rewardFollowSuccess = new ChoiceReward(
                "Horse recovered", 0, null,
                "You find the horse thirty yards into the trees, upright and indignant, wrapped loosely " +
                        "from shoulder to flank. It takes a knife and some patience to cut it free. " +
                        "The farmhand nearly weeps. He empties his pockets without being asked — " +
                        "not much, but given sincerely. On the way back you notice the silk lines run " +
                        "deeper into the forest than you initially thought. Much deeper.",
                35, 15, List.of(itemGenerator.generatePotionItem()), null, state, 8);

        List<Creature> monstersFollow = new ArrayList<>();
        monstersFollow.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(3));
        monstersFollow.add(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster());

        Choice followFight = new ChoiceFight(
                "The spiders are still there", 0, null,
                "The horse is easy enough to find. The spiders that took it are less pleased " +
                        "about your arrival than the horse is.",
                2, monstersFollow, adventureService, rewardFollowSuccess, state);

        List<Choice> followSubchoices = new ArrayList<>();
        followSubchoices.add(followFight);

        Choice followSilk = new Choice(
                "Follow the silk into the trees", 1,
                followSubchoices,
                "You draw weapons and push into the undergrowth along the heaviest line of webbing. " +
                        "The farmhand stays on his milestone.",
                state);

        // ── EXAMINE THE WEBBING ───────────────────────────────────────────────
        ChoiceReward rewardExamineOnly = new ChoiceReward(
                "Troubling findings", 2, null,
                "The silk is thicker than any spider you have encountered before should be able to produce. " +
                        "The cartwheel has been wrapped since this morning at most — the wood beneath is still dry. " +
                        "Whatever is out there is working fast and there is more than one of them. " +
                        "You advise the farmhand to find a different road and make a note of the location. " +
                        "Someone ought to know about this.",
                15, 10, null, null, state, 5);

        List<Creature> monstersExamine = new ArrayList<>();
        monstersExamine.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(2));
        monstersExamine.add(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster());

        ChoiceReward rewardExamineFight = new ChoiceReward(
                "They noticed you noticing", 0, null,
                "You are midway through your examination when the silk nearest your hand goes taut. " +
                        "Something on the other end pulls back. Then several things come out of the treeline at once.",
                20, 10, null, null, state, 6);

        Choice examineFight = new ChoiceFight(
                "The silk goes taut", 0, null,
                "You are midway through your examination when the nearest strand pulls tight " +
                        "and the undergrowth begins to move.",
                0, monstersExamine, adventureService, rewardExamineFight, state);

        Map<Choice, Integer> examineOutcomes = new LinkedHashMap<>();
        examineOutcomes.put(rewardExamineOnly, 2);
        examineOutcomes.put(examineFight, 1);

        Choice examineWebbing = new ChoiceRandom(
                "Examine the webbing", 1,
                examineOutcomes,
                "Before committing to anything you crouch beside the cartwheel and look more carefully " +
                        "at what you are dealing with.",
                state);

        // ── TALK TO THE FARMHAND ──────────────────────────────────────────────
        ChoiceReward rewardTalkLeave = new ChoiceReward(
                "Forewarned", 2, null,
                "The farmhand saw more than he initially let on. The spiders came from the north — " +
                        "from the direction of the old Thornwood. He has seen silk on the road twice this week " +
                        "and heard that a shepherd two valleys over lost an entire flock overnight. " +
                        "He doesn't know what to make of it. You are beginning to have some ideas. " +
                        "You send him south and continue with your eyes open.",
                20, 0, null, null, state, 6);

        List<Creature> monstersTalk = new ArrayList<>();
        monstersTalk.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(2));
        monstersTalk.addAll(MonsterGenerator.SPIDER_JUMPER.getMonster(2));

        ChoiceReward rewardTalkFight = new ChoiceReward(
                "No time to finish the conversation", 0, null,
                "The farmhand is mid-sentence when his eyes go wide at something behind you. " +
                        "The jumping spiders were in the canopy the entire time, apparently waiting. " +
                        "The farmhand runs. You do not have that option.",
                25, 10, List.of(itemGenerator.generatePotionItem()), null, state, 7);

        Choice talkFight = new ChoiceFight(
                "Ambushed from above", 0, null,
                "The farmhand's eyes go wide at something over your shoulder. " +
                        "Shapes drop from the canopy on silk lines — fast, precise, and already mid-leap.",
                5, monstersTalk, adventureService, rewardTalkFight, state);

        Map<Choice, Integer> talkOutcomes = new LinkedHashMap<>();
        talkOutcomes.put(rewardTalkLeave, 2);
        talkOutcomes.put(talkFight, 1);

        Choice talkToFarmhand = new ChoiceRandom(
                "Talk to the farmhand", 1,
                talkOutcomes,
                "The farmhand looks like a man with more to say if someone would sit with him a moment. " +
                        "You settle onto the milestone beside him and ask what he actually saw.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(followSilk);
        subchoices.add(examineWebbing);
        subchoices.add(talkToFarmhand);

        Choice root = new Choice("Silk on the Road", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 2, "", root);
    }

    public Encounter TheThornwoodHeart() {

        String encounterDescription = "The Thornwood lives up to its name. The trees here grow wrong — " +
                "bark split and pale, branches bent inward as though pulled by something underneath. " +
                "The silk is everywhere now, not threads but sheets, draped between trunks like sails, " +
                "heavy and opaque. The light is wrong. The sound is wrong. Nothing in here is singing " +
                "or calling or moving except you. At the centre of it all stands what was once a " +
                "woodcutter's settlement — four buildings, a well, a fence. All of it encased. " +
                "All of it silent. Except the well. From the well comes a voice, hoarse and very small, " +
                "that says: 'Please. Is someone there.'";

        // ── GO TO THE WELL ────────────────────────────────────────────────────
        ChoiceReward rewardWellSurvivor = new ChoiceReward(
                "A survivor recovered", 0, null,
                "It is a girl, twelve at most, who has been in the well for two days living on the " +
                        "knowledge that spiders do not like water. She is dehydrated and ferocious and knows " +
                        "exactly what happened here. Three nights ago something came from deeper in the Thornwood " +
                        "— vast, she says, many-legged, with eyes that caught the firelight in a ring. " +
                        "It did not come alone. The settlement was wrapped before anyone could run. " +
                        "She went for the well and she does not know about the others. " +
                        "She makes you promise before she will climb out. You promise. " +
                        "She is not the sort of child who forgets a promise. " +
                        "She presses a locket into your hand — her father's, she says. Good luck, she says. " +
                        "You are going to need it.",
                0, 0, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 20);

        List<Creature> monstersWell = new ArrayList<>();
        monstersWell.addAll(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster(2));
        monstersWell.add(MonsterGenerator.SPIDER_VENOM_SAC.getMonster());

        Choice wellFight = new ChoiceFight(
                "Clear the well", 0, null,
                "Three spiders crest the nearest rooftop the moment you step into the open. " +
                        "They have been watching the well. They know what is in it.",
                1, monstersWell, adventureService, rewardWellSurvivor, state);

        List<Choice> wellSubchoices = new ArrayList<>();
        wellSubchoices.add(wellFight);

        Choice goToWell = new Choice(
                "Go to the well", 1,
                wellSubchoices,
                "You move toward the voice, weapons drawn, eyes on the rooftops. " +
                        "Something shifts in the webbing above the nearest building.",
                state);

        // ── SEARCH THE SETTLEMENT ─────────────────────────────────────────────
        ChoiceReward rewardSearchSettlement = new ChoiceReward(
                "Evidence recovered", 0, null,
                "The buildings are empty of people. They are not empty of everything. " +
                        "A journal on the woodcutter's table, last entry three nights ago, describes tracks " +
                        "found at the Thornwood's edge — not animal tracks, the writer notes with evident " +
                        "unease, but impressions, eight of them, each the size of a wagon wheel, " +
                        "arranged in a pattern he has never seen. He underlines the date. " +
                        "It is the same night the farmhand's horse was taken. " +
                        "Beneath the floorboards of the storehouse you find the settlement's lockbox, " +
                        "missed in the chaos. Whatever came here was not interested in gold.",
                55, 35, List.of(itemGenerator.generateItem()), null, state, 14);

        List<Creature> monstersSearch = new ArrayList<>();
        monstersSearch.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(3));
        monstersSearch.addAll(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster(2));

        Choice searchFight = new ChoiceFight(
                "The settlement is not as empty as it looks", 0, null,
                "The first building is clear. The second is not. They were waiting in the rafters, " +
                        "still and patient, and you did not look up.",
                0, monstersSearch, adventureService, rewardSearchSettlement, state);

        Map<Choice, Integer> searchOutcomes = new LinkedHashMap<>();
        searchOutcomes.put(rewardSearchSettlement, 1);
        searchOutcomes.put(searchFight, 2);

        Choice searchSettlement = new ChoiceRandom(
                "Search the settlement", 1,
                searchOutcomes,
                "The buildings may hold answers. Or supplies. Possibly both. " +
                        "You push open the nearest door with the tip of a blade.",
                state);

        // ── FOLLOW THE SILK TO ITS SOURCE ─────────────────────────────────────
        ChoiceReward rewardFollowSource = new ChoiceReward(
                "The source located", 0, null,
                "The silk grows thicker the further you push into the Thornwood until the trees " +
                        "themselves are no longer fully visible, wrapped to their crowns in dense white. " +
                        "Then the trees stop. A clearing opens that should not exist this deep in the forest, " +
                        "a perfect circle of bare earth. At its centre the ground rises in a mound " +
                        "ten feet high and breathing — actually breathing, a slow rhythmic expansion and " +
                        "contraction, as though something underneath is sleeping. " +
                        "The silk all leads here. Every line in the Thornwood originates from this point. " +
                        "At the edge of the clearing you find a ranger's pack, cut open and emptied, " +
                        "one boot still attached to what remains of its owner. " +
                        "You back away slowly and do not look away until the trees are between you and the mound again.",
                30, 20, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        List<Creature> monstersFollow = new ArrayList<>();
        monstersFollow.add(MonsterGenerator.SPIDER_JUMPER.getMonster());
        monstersFollow.add(MonsterGenerator.SPIDER_VENOM_SAC.getMonster());
        monstersFollow.add(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster());

        Choice followFight = new ChoiceFight(
                "The sentinels find you first", 0, null,
                "You are two hundred yards from the settlement when the silk nearest your face " +
                        "vibrates once, deliberately, like a plucked string. " +
                        "The answer comes from three directions simultaneously.",
                0, monstersFollow, adventureService, rewardFollowSource, state);

        List<Choice> followSubchoices = new ArrayList<>();
        followSubchoices.add(followFight);

        Choice followSilkSource = new Choice(
                "Follow the silk to its source", 2,
                followSubchoices,
                "Every line of silk in this place originates from somewhere. " +
                        "You follow the heaviest concentration deeper into the Thornwood.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(goToWell);
        subchoices.add(searchSettlement);
        subchoices.add(followSilkSource);

        Choice root = new Choice("The Thornwood Heart", 3, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 5, "", root);
    }

    public Encounter ArachnisTheBossEncounter() {

        String encounterDescription = "The clearing is exactly as you left it — the perfect circle of bare earth, " +
                "the silk running to the mound from every direction like spokes on a wheel. " +
                "Except the mound is not breathing anymore. " +
                "It is still. " +
                "You are halfway across the clearing when the ground splits. " +
                "Not the mound — the ground, in a ring around you, eight points simultaneously, " +
                "and from each point a leg emerges, pale as birch wood and thick as a man's torso, " +
                "followed by seven more, and then the body, vast and low and patient, " +
                "rising from beneath the earth as though the Thornwood itself has been hiding her. " +
                "She does not rush. She has never needed to rush. " +
                "The silk begins to move. " +
                "From the treeline, smaller shapes pour into the clearing.";

        // ── FOCUS ON ARACHNIS ─────────────────────────────────────────────────
        ChoiceReward rewardFocusBoss = new ChoiceReward(
                "The heart of it cut out", 0, null,
                "She is the source. You always knew she was the source. " +
                        "When she falls the smaller ones stop — not flee, stop, mid-step, as though a string " +
                        "was cut. The silk around the settlement begins to sag. " +
                        "The Thornwood is quiet for the first time in weeks. " +
                        "In the silence you hear, from somewhere to the north, " +
                        "a well-shaft echoing the sound of a girl beginning to cry with relief. " +
                        "You promised. You came back. " +
                        "The clearing holds more than you expected — she had been collecting, " +
                        "pulling anything shiny into the mound over months. A dragon's hoard it is not, " +
                        "but for a spider it is remarkable.",
                80, 40, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 35);

        List<Creature> monstersFocusBoss = new ArrayList<>();
        monstersFocusBoss.add(MonsterGenerator.ARACHNIS_THE_VAST.getMonster());
        monstersFocusBoss.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(3));

        Choice focusBossFight = new ChoiceFight(
                "Kill Arachnis — ignore the small ones", 2, null,
                "You drive straight for the body, absorbing what the spiderlings can dish out, " +
                        "trusting that killing the source ends everything else. " +
                        "Arachnis does not retreat. She has never retreated.",
                0, monstersFocusBoss, adventureService, rewardFocusBoss, state);

        List<Choice> focusSubchoices = new ArrayList<>();
        focusSubchoices.add(focusBossFight);

        Choice focusOnBoss = new Choice(
                "Drive straight for Arachnis", 1,
                focusSubchoices,
                "The adds are a distraction and you treat them as one. " +
                        "Every blade, every spell, every arrow points at the vast pale body at the centre of the clearing. " +
                        "She knows what you are doing. She watches you come.",
                state);

        // ── CLEAR THE ADDS FIRST ──────────────────────────────────────────────
        ChoiceReward rewardClearAdds = new ChoiceReward(
                "Methodical victory", 0, null,
                "Without her children to harry your flanks, Arachnis is dangerous but containable. " +
                        "You take her apart piece by piece, the way the girl in the well would have wanted. " +
                        "The mound holds a season's worth of collection from a creature who has been here " +
                        "far longer than anyone in the nearest village realised. " +
                        "The locket the girl gave you grows warm in your pocket when the last leg stills. " +
                        "You have no explanation for that.",
                70, 50, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 35);

        List<Creature> monstersAddsFirst = new ArrayList<>();
        monstersAddsFirst.add(MonsterGenerator.ARACHNIS_THE_VAST.getMonster());
        monstersAddsFirst.add(MonsterGenerator.SPIDER_BROODMOTHER.getMonster());
        monstersAddsFirst.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(3));

        Choice clearAddsFight = new ChoiceFight(
                "Fight Arachnis and her brood", 3, null,
                "You sweep the clearing of smaller spiders before turning your full attention " +
                        "to Arachnis herself. She is patient. She can afford to be. " +
                        "Her broodmother circles left while the spiderlings test your formation from the right.",
                1, monstersAddsFirst, adventureService, rewardClearAdds, state);

        List<Choice> addsSubchoices = new ArrayList<>();
        addsSubchoices.add(clearAddsFight);

        Choice clearAddsFirst = new Choice(
                "Clear the brood before engaging Arachnis", 2,
                addsSubchoices,
                "You have fought enough of her children to know how they move. " +
                        "You deal with the smaller ones methodically, keeping formation, " +
                        "making her watch while you dismantle everything she made. " +
                        "Arachnis does not like this. Her movements become less patient.",
                state);

        // ── USE THE CLEARING AGAINST HER ─────────────────────────────────────
        ChoiceReward rewardTacticalSuccess = new ChoiceReward(
                "The hunter's victory", 0, null,
                "The bare earth works for you. No silk underfoot, no webbing to slow your movement, " +
                        "no trees to trap you against. You keep moving, keep her turning, " +
                        "force her to come to you on ground she chose for sleeping not fighting. " +
                        "When it is over you are breathing hard but largely intact, " +
                        "which against something this size counts as a triumph. " +
                        "She was collecting things for the mound long before the settlement was built. " +
                        "Some of what she gathered is older than the Thornwood itself.",
                60, 60, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 35);

        ChoiceReward rewardTacticalFail = new ChoiceReward(
                "The silk finds you anyway", 0, null,
                "The plan was sound. The silk was faster. " +
                        "You fight your way out of the clearing by instinct and desperation, " +
                        "leaving her wounded in the bare earth, not dead, not done. " +
                        "You regroup at the treeline and go back in. " +
                        "The second attempt is less elegant but more effective.",
                40, 20, List.of(itemGenerator.generatePotionItem()), null, state, 25);

        List<Creature> monstersTactical = new ArrayList<>();
        monstersTactical.add(MonsterGenerator.ARACHNIS_THE_VAST.getMonster());
        monstersTactical.addAll(MonsterGenerator.SPIDER_JUMPER.getMonster(2));

        Choice tacticalFightSuccess = new ChoiceFight(
                "Use the open ground", 2, null,
                "You spread out across the clearing, deny her the angles she wants, " +
                        "and make the jumping spiders come to you in the open where they lose their advantage.",
                2, monstersTactical, adventureService, rewardTacticalSuccess, state);

        Choice tacticalFightFail = new ChoiceFight(
                "Regroup and finish it", 1, null,
                "Bloodied but not beaten, you go back into the clearing with nothing left to lose.",
                0, List.of(MonsterGenerator.ARACHNIS_THE_VAST.getMonster()),
                adventureService, rewardTacticalFail, state);

        Map<Choice, Integer> tacticalOutcomes = new LinkedHashMap<>();
        tacticalOutcomes.put(tacticalFightSuccess, 2);
        tacticalOutcomes.put(tacticalFightFail, 1);

        Choice useClearingTactically = new ChoiceRandom(
                "Use the clearing tactically", 1,
                tacticalOutcomes,
                "The bare earth is the only thing in this forest not working against you. " +
                        "You use it — spread formation, deny her angles, keep moving.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(focusOnBoss);
        subchoices.add(clearAddsFirst);
        subchoices.add(useClearingTactically);

        Choice root = new Choice("Arachnis the Vast", 3, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 25, "", root);
    }

    public Encounter TwinMatriarchs() {

        String encounterDescription = "The silk here is different. You noticed it an hour ago but could not " +
                "place why — then it becomes clear. Two patterns. Two centres. " +
                "The lines do not radiate from one point but from two, overlapping in the middle " +
                "like a venn diagram drawn by something with no interest in geometry. " +
                "The forest between the two anchor points has been stripped of sound entirely. " +
                "Not quiet — stripped. Even your footsteps feel muffled. " +
                "You find the first one watching you from the left. " +
                "You find the second one watching you from the right. " +
                "They have been watching you since before you noticed the silk. " +
                "Neither moves. They are waiting for something. " +
                "Then you realise — they are waiting for you to choose which one to look at.";

        // ── SPLIT THE PARTY ───────────────────────────────────────────────────
        ChoiceReward rewardSplitSuccess = new ChoiceReward(
                "Both flanks held", 0, null,
                "It is the right call and everyone knows it immediately — the moment you divide " +
                        "the matriarchs stop coordinating, each focused on the threat in front of her. " +
                        "Two smaller fights instead of one impossible one. " +
                        "You regroup in the middle of the overlap zone, the silk sagging around you, " +
                        "and take stock. Bruised, spent, but standing. " +
                        "Between the two anchor mounds you find the accumulated spoils of two territories " +
                        "worth of hunting. They had been at this a long time.",
                70, 50, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 30);

        List<Creature> monstersSplitLeft = new ArrayList<>();
        monstersSplitLeft.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersSplitLeft.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(2));

        List<Creature> monstersSplitRight = new ArrayList<>();
        monstersSplitRight.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersSplitRight.addAll(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster(2));

        List<Creature> monstersSplit = new ArrayList<>();
        monstersSplit.addAll(monstersSplitLeft);
        monstersSplit.addAll(monstersSplitRight);

        Choice splitFight = new ChoiceFight(
                "Engage both simultaneously", 3, null,
                "Half the party breaks left, half breaks right. " +
                        "The matriarchs react immediately — they did not expect this. " +
                        "For a moment, just a moment, they hesitate.",
                2, monstersSplit, adventureService, rewardSplitSuccess, state);

        List<Choice> splitSubchoices = new ArrayList<>();
        splitSubchoices.add(splitFight);

        Choice splitParty = new Choice(
                "Split the party", 1,
                splitSubchoices,
                "Two of them, five of you. The arithmetic suggests an obvious answer. " +
                        "You split down the middle and hit both at once before they can react to each other.",
                state);

        // ── FOCUS ONE DOWN FIRST ──────────────────────────────────────────────
        ChoiceReward rewardFocusSuccess = new ChoiceReward(
                "One down, one to go", 0, null,
                "The first matriarch falls and the second is already moving — faster now, " +
                        "differently, no longer coordinating with something that no longer exists. " +
                        "A creature fighting alone fights differently to a creature fighting in concert. " +
                        "You use that. " +
                        "Afterwards the overlap zone is silent in the ordinary way, " +
                        "not the stripped way, and that feels like a significant improvement.",
                60, 40, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 28);

        ChoiceReward rewardFocusFail = new ChoiceReward(
                "The second one flanked you", 0, null,
                "You kill the first cleanly. The second was not being patient — " +
                        "she was repositioning. By the time the first falls she is already behind you. " +
                        "The fight becomes ugly before it becomes won.",
                35, 25, List.of(itemGenerator.generatePotionItem()), null, state, 20);

        List<Creature> monstersFocusFirst = new ArrayList<>();
        monstersFocusFirst.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersFocusFirst.addAll(MonsterGenerator.SPIDER_SPIDERLING.getMonster(2));
        monstersFocusFirst.add(MonsterGenerator.SPIDER_BROODMOTHER.getMonster());

        List<Creature> monstersFocusSecond = new ArrayList<>();
        monstersFocusSecond.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersFocusSecond.addAll(MonsterGenerator.SPIDER_JUMPER.getMonster(2));

        Choice focusFirstFight = new ChoiceFight(
                "Burn down the left matriarch", 2, null,
                "Everything on the left one. You keep two party members watching the right, " +
                        "harrying her, keeping her attention split while the rest bring the first down.",
                1, monstersFocusFirst, adventureService, rewardFocusSuccess, state);

        Choice focusSecondFight = new ChoiceFight(
                "She flanked you — finish it", 1, null,
                "The second matriarch is faster than the first and she has had time to position. " +
                        "You fight her on her terms and make the best of it.",
                0, monstersFocusSecond, adventureService, rewardFocusFail, state);

        Map<Choice, Integer> focusOutcomes = new LinkedHashMap<>();
        focusOutcomes.put(focusFirstFight, 2);
        focusOutcomes.put(focusSecondFight, 1);

        Choice focusOneDown = new ChoiceRandom(
                "Focus one down first", 1,
                focusOutcomes,
                "You pick the left one — she seems fractionally closer — and commit everything. " +
                        "Two party members hold the right matriarch's attention. " +
                        "Whether that holds is another question.",
                state);

        // ── LOOK FOR AN ADVANTAGE ─────────────────────────────────────────────
        ChoiceReward rewardAdvantageFound = new ChoiceReward(
                "The overlap used against them", 0, null,
                "It works better than expected. In the overlap zone the silk lines from both " +
                        "matriarchs cross and tangle — they have never had to share ground before " +
                        "and it shows. You exploit every snarl and contradiction in their web. " +
                        "Fighting in the space between two territorial creatures who have never " +
                        "quite resolved their border turns out to be an advantage you did not anticipate. " +
                        "The mounds yield well. Two territories, undisturbed, for longer than you want to calculate.",
                75, 55, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 32);

        ChoiceReward rewardAdvantageFail = new ChoiceReward(
                "The plan collapsed", 0, null,
                "The overlap zone was a trap, not an opportunity. " +
                        "The silk from both matriarchs converges here for a reason — " +
                        "it is denser than anywhere else, layered, almost solid underfoot. " +
                        "You fight your way out of it slower than you went in " +
                        "and with considerably less dignity.",
                30, 20, List.of(itemGenerator.generatePotionItem()), null, state, 18);

        List<Creature> monstersAdvantage = new ArrayList<>();
        monstersAdvantage.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersAdvantage.add(MonsterGenerator.SPIDER_MATRIARCH.getMonster());
        monstersAdvantage.addAll(MonsterGenerator.SPIDER_WEB_SPINNER.getMonster(2));

        Choice advantageFight = new ChoiceFight(
                "Fight from the overlap zone", 2, null,
                "You position the party in the centre of the overlap and force both matriarchs " +
                        "to come to you through each other's silk. " +
                        "If it works they will be slowed and tangled. " +
                        "If it does not work you will be.",
                3, monstersAdvantage, adventureService, rewardAdvantageFound, state);

        Map<Choice, Integer> advantageOutcomes = new LinkedHashMap<>();
        advantageOutcomes.put(advantageFight, 2);
        advantageOutcomes.put(new ChoiceReward(
                "Completely entangled", 0, null,
                "The silk is above your knees before you realise the overlap zone was exactly " +
                        "where they wanted you. You cut your way out and regroup, shaken.",
                20, 10, null, null, state, 8), 1);

        Choice lookForAdvantage = new ChoiceRandom(
                "Look for an advantage", 1,
                advantageOutcomes,
                "Two matriarchs means two territories. Two territories means a border. " +
                        "Borders are always contested. You look for where the silk tangles " +
                        "and cross-purposes — somewhere in this clearing they disagree.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(splitParty);
        subchoices.add(focusOneDown);
        subchoices.add(lookForAdvantage);

        Choice root = new Choice("The Twin Matriarchs", 3, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 15, "", root);
    }

    public Encounter TheBurningLibrary() {

        String encounterDescription = "The smell reaches you first — not woodsmoke but something chemical and wrong, " +
                "the kind of burning that leaves colours in the air. " +
                "The city's archive library is on fire, except fire is not quite the right word. " +
                "The flames are the wrong colour. Purple at the base, white at the tips, " +
                "and completely silent — no crackle, no roar, just a profound and terrible quiet " +
                "while an entire city's worth of recorded history comes apart at the edges. " +
                "A crowd has gathered but nobody is moving toward it. " +
                "On the steps, half in and half out of the door, " +
                "a young archivist is dragging an unconscious colleague by the collar, " +
                "losing ground. Inside, through the warping air above the silent flames, " +
                "a figure in dark robes moves with complete unhurried calm between the shelves, " +
                "pulling specific volumes and leaving the rest to burn.";

        // ── HELP THE ARCHIVIST ────────────────────────────────────────────────
        ChoiceReward rewardArchivistSaved = new ChoiceReward(
                "Both archivists recovered", 3, null,
                "You get them both clear. The conscious one — Petra, she says, third year archivist, " +
                        "she says this as though it matters and perhaps it does — " +
                        "will not stop talking once the shock wears off. " +
                        "The robed figure came in an hour before close. Browsed. Asked questions. " +
                        "Specific questions, she says, about the Valdric Succession and the Seal of Unmaking " +
                        "and other things she was not familiar with and wishes she still wasn't. " +
                        "When she went to fetch the restricted index he locked the doors from inside " +
                        "and the flames started immediately, which suggests preparation. " +
                        "She grabbed her colleague and ran. She did not see his face. " +
                        "She saw his hands — too long, she says, the fingers too long — " +
                        "and the ring on his left hand, black stone, eating the light around it. " +
                        "She gives you the one volume she managed to carry out. " +
                        "She does not know why she grabbed it specifically. " +
                        "Neither do you, but the title makes your stomach move in an unpleasant way: " +
                        "On the Unmaking of Bindings, Vol. III.",
                25, 15, List.of(itemGenerator.generateItem()), null, state, 12);

        List<Choice> archivistSubchoices = new ArrayList<>();
        archivistSubchoices.add(new ChoiceReward(
                "Pull them clear", 2, null,
                "You take the weight of the unconscious archivist and haul. " +
                        "Petra collapses onto the steps, gulping air, and immediately starts talking.",
                25, 15, List.of(itemGenerator.generateItem()), null, state, 12));

        Choice helpArchivist = new Choice(
                "Help the archivist", 1,
                List.of(new ChoiceReward(
                        "Both archivists recovered", 3, null,
                        "You get them both clear. The conscious one — Petra, she says, third year archivist, " +
                                "she says this as though it matters and perhaps it does — " +
                                "will not stop talking once the shock wears off. " +
                                "The robed figure came in an hour before close. Browsed. Asked questions. " +
                                "Specific questions about the Valdric Succession and the Seal of Unmaking " +
                                "and other things she was not familiar with and wishes she still wasn't. " +
                                "When she went to fetch the restricted index he locked the doors from inside " +
                                "and the flames started immediately, which suggests preparation. " +
                                "She did not see his face. She saw his hands — too long, the fingers too long — " +
                                "and the ring on his left hand, black stone, eating the light around it. " +
                                "She gives you the one volume she managed to carry out. " +
                                "She does not know why she grabbed it. " +
                                "Neither do you, but the title makes your stomach move: " +
                                "On the Unmaking of Bindings, Vol. III.",
                        25, 15, List.of(itemGenerator.generateItem()), null, state, 12)),
                "You take the weight of the unconscious archivist and haul. " +
                        "Petra collapses onto the steps, gulping air, and immediately starts talking.",
                state);

        // ── GO INSIDE ─────────────────────────────────────────────────────────
        ChoiceReward rewardGoInside = new ChoiceReward(
                "Driven back empty handed", 0, null,
                "The flames do not behave like flames. They do not spread — they wait, " +
                        "positioned between you and the robed figure as deliberately as guards. " +
                        "You get ten feet inside before the air becomes impossible. " +
                        "On your way out you pass a reading desk with a single sheet of paper on it, " +
                        "untouched by the fire, which is either careless or deliberate. " +
                        "Written on it in a precise, academic hand is a single line: " +
                        "The third seal requires the willing blood of a reader of the old tongue. " +
                        "Below that, in different ink, added recently: Found three. Need one more. " +
                        "You take the paper.",
                0, 0, null, null, state, 10);

        List<Creature> monstersInside = new ArrayList<>();
        monstersInside.add(MonsterGenerator.DARK_MAGE.getMonster());
        monstersInside.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));

        ChoiceReward rewardFightInside = new ChoiceReward(
                "The mage escapes", 0, null,
                "You fight through the guardian skeletons but the mage does not stay to finish it. " +
                        "A door opens in the air behind him — not a real door, the wrong shape for a door — " +
                        "and he steps through it while watching you over his shoulder with an expression " +
                        "you will spend some time trying to categorise. Not fear. Not hurry. " +
                        "Closer to mild interest. The flames go out the moment he leaves. " +
                        "In the sudden dark and silence you find what he left behind on the floor: " +
                        "three books, discarded, apparently not what he was looking for. " +
                        "Beside them, a list of titles in that precise academic hand, " +
                        "most items crossed off. Two remain uncrossed.",
                40, 20, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 18);

        Choice goInsideFight = new ChoiceFight(
                "Push through the flames", 2, null,
                "The flames part for nothing. You go through them anyway. " +
                        "Inside the air is cold, which is wrong, and the robed figure has company — " +
                        "two skeletal forms standing between the shelves with no interest in the fire " +
                        "because fire does not trouble them.",
                0, monstersInside, adventureService, rewardFightInside, state);

        Map<Choice, Integer> insideOutcomes = new LinkedHashMap<>();
        insideOutcomes.put(rewardGoInside, 1);
        insideOutcomes.put(goInsideFight, 1);

        Choice goInside = new ChoiceRandom(
                "Go inside after him", 1,
                insideOutcomes,
                "Someone has to. You cover your faces and move toward the doors. " +
                        "The flames watch you come.",
                state);

        // ── FIND A WITNESS ────────────────────────────────────────────────────
        ChoiceReward rewardWitnessFound = new ChoiceReward(
                "A thread to pull", 3, null,
                "An old bookseller who runs a stall across the square saw everything " +
                        "and has the memory of a man who has spent sixty years cataloguing details. " +
                        "The robed figure arrived by carriage — black, no markings, " +
                        "but the horses were shod in a style the bookseller recognises from the northern provinces. " +
                        "He was inside for exactly fifty three minutes before the flames started. " +
                        "He left once, briefly, spoke to no one, then went back in. " +
                        "The bookseller noted his ring. " +
                        "He has seen that ring before, in an illustration, in a book he sold three years ago " +
                        "to a collector in the merchant quarter — a book about a man called Mordecai " +
                        "who was hanged for heresy two hundred years ago and is the subject of " +
                        "more footnotes in more obscure texts than anyone the bookseller has ever researched. " +
                        "He gives you the collector's address without being asked. " +
                        "He seems relieved to give it to someone.",
                30, 20, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14);

        Choice findWitness = new ChoiceReward(
                "Search for witnesses", 2, null,
                "The crowd saw something. Most of them saw a fire. " +
                        "One of them saw considerably more.",
                30, 20, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(helpArchivist);
        subchoices.add(goInside);
        subchoices.add(new ChoiceReward(
                "Search for witnesses", 2, null,
                "The crowd saw something. Most of them saw a fire. " +
                        "One of them saw considerably more. " +
                        "An old bookseller who runs a stall across the square saw everything " +
                        "and has the memory of a man who has spent sixty years cataloguing details. " +
                        "The robed figure arrived by carriage — black, no markings, " +
                        "but the horses were shod in a style the bookseller recognises from the northern provinces. " +
                        "He noted the ring. He has seen it before, in an illustration, in a book he sold " +
                        "three years ago to a collector in the merchant quarter — a book about a man called Mordecai " +
                        "who was hanged for heresy two hundred years ago and is the subject of " +
                        "more footnotes in more obscure texts than any name the bookseller has encountered. " +
                        "He gives you the collector's address without being asked. " +
                        "He seems relieved to give it to someone.",
                30, 20, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 14));

        Choice root = new Choice("The Burning Library", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 4, "", root);
    }

    public Encounter TheCollectorsManor() {

        String encounterDescription = "The address the bookseller gave you leads to a manor house in the merchant quarter " +
                "that has been expensively maintained and completely unvisited for some time — " +
                "the kind of place where the brass is polished but the step has no wear on it. " +
                "The gate is unlocked. The garden is geometrically perfect and utterly without birds. " +
                "The front door opens before you knock, swinging inward on well-oiled hinges " +
                "to reveal a hallway full of glass cases, each containing a book, " +
                "each book open to a specific page, each page illuminated by a thin beam of light " +
                "coming from somewhere you cannot identify. " +
                "At the end of the hallway, behind a desk that costs more than most houses, " +
                "sits a man of perhaps sixty with the careful stillness of someone who has spent " +
                "a long time being very precise about everything. " +
                "He looks up when you enter as though he was expecting you. " +
                "He looks up as though he has been expecting you for some time. " +
                "'The library,' he says. 'I wondered when someone would come. Please sit down. " +
                "I have been trying to decide for three days whether to go to the guard " +
                "and I find I am very glad the decision has been made for me.'";

        // ── SIT AND LISTEN ────────────────────────────────────────────────────
        Choice listenToCollector = new ChoiceReward(
                "Sit and listen", 3, null,
                "His name is Aldous Fenn. He has been collecting texts related to Mordecai Vane " +
                        "for thirty one years, which he acknowledges sounds obsessive and is. " +
                        "Mordecai Vane was a court mage hanged two hundred years ago for attempting " +
                        "something the historical record describes only as the Unmaking — " +
                        "the records beyond that were sealed by the crown and most of them, " +
                        "Aldous notes with a thin smile, were in the library that is now ash. " +
                        "He was not hanged successfully. This is the part Aldous has spent thirty one years " +
                        "establishing and has never been able to tell anyone without being shown the door. " +
                        "The execution was performed incorrectly — deliberately, he believes, " +
                        "by someone on the inside — and Mordecai Vane did not die. " +
                        "He was bound instead, into an object, using a technique Aldous can describe " +
                        "but not fully explain, and the object was split into four pieces and hidden. " +
                        "Someone has been finding the pieces. " +
                        "The man at the library — Aldous does not think it was Mordecai himself, " +
                        "the binding holds, he is almost certain the binding holds — " +
                        "was a servant of some kind, a reader of the old tongue sent to find " +
                        "the last piece of the index that maps the hiding places. " +
                        "Aldous has a copy. He made one thirty years ago because he is a careful man. " +
                        "He slides it across the desk with the relieved expression of someone " +
                        "setting down a very heavy thing. " +
                        "He also slides across a small leather case. " +
                        "Inside is a vial of something silver that moves against gravity. " +
                        "'I do not know what it does,' he says, 'but it was in the same " +
                        "collection as the index copy and I have always felt they belong together.'",
                35, 15, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 18);

        // ── SEARCH THE COLLECTION ─────────────────────────────────────────────
        ChoiceReward rewardSearchSuccess = new ChoiceReward(
                "The hidden volume found", 0, null,
                "Aldous watches with the expression of a man who has decided to let events proceed " +
                        "and is finding it more comfortable than expected. " +
                        "The glass cases hold nothing you could not find in any good library. " +
                        "The back room is different. Floor to ceiling, no cases, just shelves, " +
                        "and on the shelves an organizational system that takes you twenty minutes to decode " +
                        "and turns out to be based on the date of the subject's death rather than the author's name. " +
                        "Under the date two hundred and three years ago you find seven texts. " +
                        "Six of them are academic. The seventh is a journal, handwritten, " +
                        "no name on the cover, and the handwriting inside matches the note you found " +
                        "in the burning library precisely. " +
                        "Aldous, when you show him, sits down heavily and says nothing for a long time. " +
                        "'That was not in my collection yesterday,' he says eventually. " +
                        "'I would have noticed.'",
                40, 20, List.of(itemGenerator.generateItem()), null, state, 16);

        ChoiceReward rewardSearchFound = new ChoiceReward(
                "Already been here", 0, null,
                "The back room has been visited recently. Not ransacked — whoever it was knew " +
                        "exactly what they wanted and took only that, leaving everything else undisturbed " +
                        "in a way that is almost more unsettling than a mess would have been. " +
                        "One shelf has a gap. The date organisational system puts the gap " +
                        "at two hundred and three years ago. " +
                        "Aldous counts his remaining texts with shaking hands and confirms: " +
                        "the journal is gone. The journal that was not supposed to exist. " +
                        "He looks at you with the expression of a man recalculating something important. " +
                        "'He has been in my house,' he says. " +
                        "'While I was sitting at that desk. He has been in my house.'",
                15, 10, null, null, state, 10);

        Map<Choice, Integer> searchOutcomes = new LinkedHashMap<>();
        searchOutcomes.put(rewardSearchSuccess, 1);
        searchOutcomes.put(rewardSearchFound, 1);

        Choice searchCollection = new ChoiceRandom(
                "Ask to search the collection", 1,
                searchOutcomes,
                "Whatever Mordecai's servant was looking for in the library, " +
                        "a collector this thorough may have a copy. " +
                        "Aldous gestures toward the back room without hesitation.",
                state);

        // ── PRESS HIM ON WHAT HE KNOWS ────────────────────────────────────────
        ChoiceReward rewardPressSuccess = new ChoiceReward(
                "The location revealed", 3, null,
                "He knows more than he led with. This is not a surprise. " +
                        "People who spend thirty years on one subject always know more than they led with. " +
                        "The binding object — the thing Mordecai was put into — was a seal, " +
                        "a physical object, a disc of black iron about the size of a fist, " +
                        "and Aldous knows where two of the four pieces are. " +
                        "Were, he corrects himself. One was in the library. " +
                        "He does not think it survived. " +
                        "The other is in the vault of a trading company in the northern port city " +
                        "that has been in continuous operation for two hundred years " +
                        "under three different names and one unbroken ownership family " +
                        "who have never been told what they are storing or why. " +
                        "He gives you the name of the current family head. " +
                        "He gives you a letter of introduction in his own name " +
                        "which he says will open more doors than you might expect " +
                        "because the family owes him a considerable favour " +
                        "that he has never called in and has always regretted not using for something better. " +
                        "'Use it for this,' he says. 'That will do.'",
                30, 25, null,
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 20);

        ChoiceReward rewardPressFail = new ChoiceReward(
                "A partial account", 2, null,
                "He gives you more than he intended and less than you need, " +
                        "which is the nature of careful men under pressure. " +
                        "The seal was split into four. One piece per cardinal direction, " +
                        "hidden by four different hands who were told not to communicate with each other. " +
                        "He knows the system. He does not know the locations. " +
                        "He knows the name of the archivist who designed the hiding system " +
                        "and that archivist has been dead for one hundred and ninety years " +
                        "which Aldous delivers as though it is a personal affront. " +
                        "He promises to send word if he finds more. " +
                        "You believe him, which is either good instinct or poor judgment.",
                15, 10, null, null, state, 10);

        Map<Choice, Integer> pressOutcomes = new LinkedHashMap<>();
        pressOutcomes.put(rewardPressSuccess, 1);
        pressOutcomes.put(rewardPressFail, 1);

        Choice pressHim = new ChoiceRandom(
                "Press him on what he is not saying", 1,
                pressOutcomes,
                "He has the expression of a man delivering a rehearsed account. " +
                        "You have seen that expression before. You push.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(listenToCollector);
        subchoices.add(searchCollection);
        subchoices.add(pressHim);

        Choice root = new Choice("The Collector's Manor", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 5, "", root);
    }

    public Encounter TheNorthernVault() {

        String encounterDescription = "The trading company occupies a building that has been added to " +
                "so many times over two centuries that the original structure is visible only as a " +
                "slightly different shade of stone in the foundation layer. " +
                "The current family head — a woman named Sera Voss, no relation to the forger, " +
                "she says this immediately and with the weariness of someone who has said it many times — " +
                "reads Aldous Fenn's letter twice, sets it down, " +
                "and looks at you with the expression of someone who has been waiting " +
                "for a knock on this particular door for a long time. " +
                "'My grandmother told my mother,' she says. " +
                "'My mother told me. I told my daughter last year because I am not a fool.' " +
                "She takes you through the building, past the counting rooms and the bonded warehouse, " +
                "to a staircase behind a false wall that leads down to a vault " +
                "that does not appear in any of the building's official plans. " +
                "The vault door is already open. " +
                "Sera Voss stops walking when she sees this. " +
                "She stops walking and she does not start again. " +
                "'That door,' she says very quietly, 'has not been opened in sixty years. " +
                "I had to oil the hinges myself when I took the responsibility. " +
                "I oiled them so that I would hear if it was ever opened.' " +
                "From below comes no sound at all. " +
                "From below comes a cold that has no business being this far underground in this season. " +
                "On the floor at the top of the stairs, placed deliberately, " +
                "is a single black iron shard the size of a thumb. " +
                "Not taken. Left. " +
                "Sera Voss looks at it for a long time. " +
                "'He left one,' she says. 'Why would he leave one.'";

        // ── GO DOWN INTO THE VAULT ─────────────────────────────────────────────
        ChoiceReward rewardVaultCleared = new ChoiceReward(
                "The vault secured", 0, null,
                "The vault is three chambers deep. The first two are cold and empty and have been " +
                        "methodically searched — display cases opened and resealed, drawers pulled and replaced, " +
                        "nothing disturbed beyond what was needed, which is a habit of mind you are " +
                        "beginning to find more unsettling than chaos would be. " +
                        "The third chamber is not empty. " +
                        "Whatever was left behind to guard the place while the work was done " +
                        "has had time to settle into position and is not pleased about the interruption. " +
                        "You clear it. It takes longer than it should. " +
                        "Afterward the third chamber holds what the servant did not take — " +
                        "or did not find, which is a distinction worth considering. " +
                        "In a cavity behind a false panel that a thorough search reveals, " +
                        "wrapped in oilcloth that has kept it dry for two centuries, " +
                        "is a second shard of black iron identical to the one left on the stairs. " +
                        "He missed one. " +
                        "Sera Voss, when you bring it up, wraps it in her own handkerchief " +
                        "and will not look at it directly. " +
                        "'Take it,' she says. 'Take it and don't come back " +
                        "and I mean that with the greatest possible respect.'",
                60, 40, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 22);

        List<Creature> monstersVault = new ArrayList<>();
        monstersVault.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(4));
        monstersVault.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));
        monstersVault.addAll(MonsterGenerator.ZOMBIE.getMonster(3));

        Choice goDownFight = new ChoiceFight(
                "Clear the vault", 3, null,
                "You go down. The cold gets worse with each step. " +
                        "The third chamber answers the question of what was left behind " +
                        "before you have time to ask it properly.",
                1, monstersVault, adventureService, rewardVaultCleared, state);

        List<Choice> vaultSubchoices = new ArrayList<>();
        vaultSubchoices.add(goDownFight);

        Choice goDownIntoVault = new Choice(
                "Go down into the vault", 1,
                vaultSubchoices,
                "Someone has to go down. Sera Voss is not going to go down. " +
                        "You light a lantern from the bracket on the wall and take the stairs.",
                state);

        // ── EXAMINE THE SHARD ─────────────────────────────────────────────────
        ChoiceReward rewardExamineLeave = new ChoiceReward(
                "More questions than answers", 2, null,
                "The shard is cold in a way that has nothing to do with temperature. " +
                        "It does not warm in your hand. It does not reflect light correctly — " +
                        "the lantern flame bends slightly toward it, as though the iron is curious. " +
                        "There is text on it, fine as a hair, running in a spiral from edge to centre, " +
                        "in a script none of you can read except that one character repeats " +
                        "at regular intervals and you have seen it before. " +
                        "In the book Petra grabbed from the burning library. " +
                        "On the page it was open to when she ran. " +
                        "You do not know what it means but you know it is the same character " +
                        "and you know that is not a coincidence. " +
                        "Sera Voss watches you examine it from the doorway and will not come closer. " +
                        "'My grandmother said not to touch it,' she says. " +
                        "'I see now that she had good instincts.'",
                20, 10, null, null, state, 10);

        ChoiceReward rewardExamineTaken = new ChoiceReward(
                "It wants to be somewhere else", 2, null,
                "The shard pulls. Not physically — or not only physically — " +
                        "but in the way a compass needle pulls, a directional insistence, " +
                        "and the direction it insists on is down the stairs and to the left " +
                        "which is not a direction you were planning to go without better preparation. " +
                        "You wrap it in cloth and the pull dims but does not stop. " +
                        "You are going to have to go down eventually. " +
                        "The shard has already decided this.",
                20, 10, null, null, state, 10);

        Map<Choice, Integer> examineOutcomes = new LinkedHashMap<>();
        examineOutcomes.put(rewardExamineLeave, 1);
        examineOutcomes.put(rewardExamineTaken, 1);

        Choice examineShard = new ChoiceRandom(
                "Examine the shard", 1,
                examineOutcomes,
                "He left it deliberately. Things left deliberately are either traps or messages " +
                        "and you would like to know which before you go any further.",
                state);

        // ── TALK TO SERA VOSS ──────────────────────────────────────────────────
        ChoiceReward rewardSeraVoss = new ChoiceReward(
                "Two centuries of inherited knowledge", 3, null,
                "She knows more than she showed initially, which you suspected. " +
                        "The family's responsibility was not simply to store the shard — " +
                        "it was to watch for signs that the other pieces were being sought. " +
                        "A list of those signs was passed down alongside the responsibility. " +
                        "She retrieves it from a lockbox in her office — " +
                        "a single sheet of paper, much folded, in handwriting so old " +
                        "the ink has turned brown. " +
                        "She reads it aloud without touching it more than necessary. " +
                        "The signs include: silent fire of unnatural colour, " +
                        "the appearance of long-fingered strangers asking about old successions, " +
                        "the death of birds in a specific pattern around a location of concealment, " +
                        "and the spontaneous opening of sealed doors. " +
                        "She stops reading and looks up. " +
                        "'All of them,' she says. 'In the last two weeks. All of them.' " +
                        "The list ends with an instruction she has apparently been composing herself " +
                        "to deliver to whoever arrived: the fourth piece was never hidden. " +
                        "It was carried. By a family whose name she has, " +
                        "whose last known location she has, " +
                        "and who have been entirely unreachable for the past ten days. " +
                        "She gives you everything. She gives you a route, a name, a description, " +
                        "and a second letter in her own name that she says will not help " +
                        "but might at least establish that you are not the worst people " +
                        "who have come looking. " +
                        "She also gives you a ring her grandmother left with the shard, " +
                        "which the original note said should go to whoever came when the signs appeared. " +
                        "It fits whichever finger you put it on. " +
                        "This is not normal ring behaviour.",
                30, 20, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20);

        Choice talkToSera = new ChoiceReward(
                "Talk to Sera Voss properly", 2, null,
                "She has been carrying this for thirty years and the door is already open. " +
                        "You sit her down and ask her everything.",
                30, 20, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(goDownIntoVault);
        subchoices.add(examineShard);
        subchoices.add(new ChoiceReward(
                "Talk to Sera Voss properly", 2, null,
                "She has been carrying this for thirty years and the door is already open. " +
                        "You sit her down and ask her everything. " +
                        "She knows more than she showed initially, which you suspected. " +
                        "The family's responsibility was not simply to store the shard — " +
                        "it was to watch for signs that the other pieces were being sought. " +
                        "A list of those signs was passed down. She retrieves it: a single sheet, " +
                        "much folded, ink turned brown with age. She reads aloud. " +
                        "The signs include silent fire of unnatural colour, long-fingered strangers " +
                        "asking about old successions, birds dying in a specific pattern, " +
                        "and the spontaneous opening of sealed doors. " +
                        "She stops and looks up. 'All of them,' she says. 'In the last two weeks. All of them.' " +
                        "The list ends with an instruction: the fourth piece was never hidden. " +
                        "It was carried. By a family whose name she has, whose last known location she has, " +
                        "and who have been entirely unreachable for the past ten days. " +
                        "She gives you everything — a route, a name, a description, and a letter. " +
                        "She also gives you a ring her grandmother left with the shard, " +
                        "which the original note said should go to whoever came when the signs appeared. " +
                        "It fits whichever finger you put it on. " +
                        "This is not normal ring behaviour.",
                30, 20, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20));

        Choice root = new Choice("The Northern Vault", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 12, "", root);
    }

    public Encounter TheCarryingFamily() {

        String encounterDescription = "The route Sera Voss gave you leads out of the city and into the low hills " +
                "northeast, where the road narrows to a track and the track narrows to nothing " +
                "and the nothing eventually opens into a shallow valley with a farmstead at its centre. " +
                "The farmstead is intact. This is the first thing you notice " +
                "because you were not sure it would be. " +
                "The second thing you notice is that it is too intact — " +
                "no animals in the yard, no smoke from the chimney, no tools left out, " +
                "no ordinary comfortable disorder of a working farm. " +
                "Everything has been put away. Everything has been closed and latched and shuttered " +
                "with the specific tidiness of people who did not know if they were coming back " +
                "and wanted to leave things right regardless. " +
                "The third thing you notice is the symbol carved into the gatepost. " +
                "Small, precise, at eye level if you know to look. " +
                "The same character that appears on the shard. " +
                "The same character that was open in Petra's rescued book. " +
                "Cut recently — the wood is pale at the edges, not yet weathered. " +
                "Someone was here and wanted whoever came next to know it.";

        // ── SEARCH THE FARMSTEAD ──────────────────────────────────────────────
        ChoiceReward rewardSearchClues = new ChoiceReward(
                "The farmstead speaks", 3, null,
                "The family left in a hurry that they disguised as order, " +
                        "which is a specific and telling combination. " +
                        "In the main house, under the hearthstone — " +
                        "a hiding place so traditional it is almost insulting, " +
                        "except that traditional hiding places work — " +
                        "you find a tin box containing three things. " +
                        "First: a folded letter addressed to whoever finds this, " +
                        "written in a steady hand that only shakes on the last line. " +
                        "The family name is Ardenne. They have carried the fourth shard for six generations. " +
                        "Ten days ago a man came to the gate — long fingers, black ring, " +
                        "very polite, which she found more frightening than hostility would have been. " +
                        "He did not ask for the shard. He asked about the family's history, " +
                        "their connections, their travel patterns. " +
                        "He knew they had it without being told and she understood from this " +
                        "that pretending otherwise was not an option. " +
                        "They left that night. They did not take the shard. " +
                        "Second: a map, hand drawn, showing a location two days northeast " +
                        "marked only with the same character from the gatepost. " +
                        "Third: the shard itself, wrapped in cloth older than anyone alive, " +
                        "tied with a cord that has been retied so many times " +
                        "the original knot is completely buried under subsequent ones. " +
                        "Six generations of people retying the same knot. " +
                        "You hold it and the ring on your finger goes warm. " +
                        "In your pocket, the shard from the vault responds. " +
                        "Two pieces of the same broken thing, recognising each other " +
                        "across your coat lining with a patience that has been waiting " +
                        "two hundred years for this specific moment. " +
                        "The last line of the letter, the one where the hand shakes, reads: " +
                        "I am sorry we could not do more. We were always only keeping it until you came.",
                40, 20, List.of(itemGenerator.generateItem()), null, state, 20);

        List<Choice> searchSubchoices = new ArrayList<>();
        searchSubchoices.add(new ChoiceReward(
                "Check the main house", 2, null,
                "The hearthstone is loose. Under it, a tin box. " +
                        "Inside the tin box, three things that change the shape of everything.",
                40, 20, List.of(itemGenerator.generateItem()), null, state, 20));

        Choice searchFarmstead = new Choice(
                "Search the farmstead", 1,
                List.of(rewardSearchClues),
                "The symbol on the gatepost was left deliberately. " +
                        "Whatever else was left deliberately is probably inside.",
                state);

        // ── FOLLOW THE TRACKS ─────────────────────────────────────────────────
        ChoiceReward rewardTracksFamily = new ChoiceReward(
                "The family found", 3, null,
                "The tracks lead northeast for half a day before cutting into the treeline " +
                        "and doubling back in a way that suggests someone who knew they might be followed " +
                        "and had thought about it in advance. " +
                        "You find them in a forester's shelter two miles off the road — " +
                        "a woman of perhaps fifty, two grown children, a teenager, " +
                        "and a dog that announces you from forty yards out " +
                        "and then immediately accepts a piece of dried meat and considers the matter closed. " +
                        "The woman — Mira Ardenne — watches you approach with the expression of someone " +
                        "who has been waiting for either you or something much worse " +
                        "and is reserving judgment on which you are. " +
                        "The ring decides it. She sees it on your finger and something in her shoulders " +
                        "goes down about an inch. " +
                        "'You found Sera Voss,' she says. Not a question. " +
                        "She tells you everything her letter would have told you and more besides — " +
                        "the man at the gate asked about the other carriers, " +
                        "which means he is building a picture of the hiding system, " +
                        "which means he does not have it fully yet, " +
                        "which means there is still time, which is the first good news " +
                        "in this entire sequence of events. " +
                        "She gives you the shard from inside her coat where she has been carrying it " +
                        "against her body for ten days because she did not trust it anywhere else. " +
                        "It is warm from her. The ring responds immediately. " +
                        "She grips your wrist for a moment before she lets you go. " +
                        "'Six generations,' she says. 'Don't waste it.'",
                35, 25, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 22);

        ChoiceReward rewardTracksAmbush = new ChoiceReward(
                "They were being watched", 0, null,
                "The tracks lead you northeast and then into an ambush " +
                        "that was not meant for you specifically but is perfectly happy to include you. " +
                        "Mordecai's servant left someone watching the farm in case the family came back " +
                        "or in case someone came looking. You deal with the watchers. " +
                        "The family is not here — they went further than the tracks suggested " +
                        "and you do not find them today. " +
                        "You find their camp, abandoned recently, " +
                        "and in the camp the shard, wrapped and hidden under a flat stone " +
                        "with a note that says only: if we didn't make it, take this north. " +
                        "They made it. You just don't know where they went. " +
                        "The ring goes warm when you pick up the shard. " +
                        "Two pieces together now. The pull is stronger.",
                30, 15, List.of(itemGenerator.generatePotionItem()), null, state, 15);

        List<Creature> monstersAmbush = new ArrayList<>();
        monstersAmbush.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersAmbush.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersAmbush.add(MonsterGenerator.DARK_MAGE.getMonster());

        Choice tracksFight = new ChoiceFight(
                "Someone was watching the farm", 0, null,
                "The tracks lead into the trees and the trees lead into a clearing " +
                        "and the clearing contains people who were not expecting company " +
                        "but have been waiting long enough to be ready for it.",
                0, monstersAmbush, adventureService, rewardTracksAmbush, state);

        Map<Choice, Integer> tracksOutcomes = new LinkedHashMap<>();
        tracksOutcomes.put(rewardTracksFamily, 2);
        tracksOutcomes.put(tracksFight, 1);

        Choice followTracks = new ChoiceRandom(
                "Follow the tracks", 1,
                tracksOutcomes,
                "The farmyard mud holds clear impressions — a family, moving quickly, " +
                        "northeast, made within the last two days. " +
                        "They are not far ahead.",
                state);

        // ── WAIT AND WATCH ────────────────────────────────────────────────────
        ChoiceReward rewardWaitServant = new ChoiceReward(
                "He sent someone back", 0, null,
                "You wait three hours, settled into the treeline with a clear view of the gate. " +
                        "At the second hour a figure comes down the track from the north — " +
                        "not the long-fingered man, someone else, " +
                        "moving with the specific purposefulness of a person running an errand " +
                        "they would rather not be running. " +
                        "He goes to the gatepost, examines the carved symbol, " +
                        "makes a note of something, and turns to leave. " +
                        "You take him before he reaches the treeline. " +
                        "He is not a fighter. He is, he tells you with the speed of someone " +
                        "who has correctly assessed the situation, a courier. " +
                        "He carries a sealed message in cipher that he cannot read " +
                        "and an address in the northern port city that he absolutely can. " +
                        "He gives you both without significant persuasion " +
                        "and asks only to be pointed toward the nearest city and left alone thereafter. " +
                        "You oblige. The address is a warehouse. The cipher you cannot break today " +
                        "but Aldous Fenn probably can.",
                25, 25, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        ChoiceReward rewardWaitNothing = new ChoiceReward(
                "A quiet farm stays quiet", 3, null,
                "Nothing comes. The valley stays empty. The shuttered farmstead " +
                        "sits in the afternoon light looking like exactly what it is — " +
                        "a place people left in a hurry and have not come back to. " +
                        "After three hours you go inside and find the hearthstone " +
                        "and everything under it, which turns out to be more productive " +
                        "than the waiting was but suggests the waiting was not entirely wasted — " +
                        "if someone had come while you watched you would have had a different conversation.",
                40, 20, List.of(itemGenerator.generateItem()), null, state, 14);

        Map<Choice, Integer> waitOutcomes = new LinkedHashMap<>();
        waitOutcomes.put(rewardWaitServant, 1);
        waitOutcomes.put(rewardWaitNothing, 1);

        Choice waitAndWatch = new ChoiceRandom(
                "Wait and watch the farmstead", 1,
                waitOutcomes,
                "The symbol on the gatepost was left for someone to find. " +
                        "Possibly for you. Possibly for someone else. " +
                        "You settle into the treeline and find out which.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(searchFarmstead);
        subchoices.add(followTracks);
        subchoices.add(waitAndWatch);

        Choice root = new Choice("The Carrying Family", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 6, "", root);
    }

    public Encounter MordecaiTheUnmaking() {

        String encounterDescription = "The warehouse address led to a cellar. " +
                "The cellar led to a passage. " +
                "The passage led to a chamber that should not exist under the northern port city " +
                "because it is older than the city by at least a century and was not built by human hands " +
                "in any conventional sense of the word built. " +
                "The walls are not constructed — they are convinced, " +
                "stone that has been persuaded into different arrangements " +
                "by something that understood stone at a level that made asking unnecessary. " +
                "At the centre of the chamber is a plinth. " +
                "On the plinth are three shards of black iron, " +
                "arranged with the specific care of someone who has been waiting two hundred years " +
                "for this exact configuration and finds the reality of it somewhat overwhelming. " +
                "The fourth shard — yours, the one the Ardenne family carried for six generations — " +
                "pulls so hard toward the plinth that holding it feels like holding a dog that has " +
                "seen something it very much wants to reach. " +
                "Standing behind the plinth, hands clasped, " +
                "in the same dark robes described by everyone who has seen him and survived the experience, " +
                "is a man who looks approximately fifty and is approximately two hundred and fifty. " +
                "The fingers are too long. The ring on his left hand eats the light around it. " +
                "He looks at you with the mild interest you last saw " +
                "through the smoke of a burning library. " +
                "'You have been very thorough,' he says. " +
                "'I want you to know that I mean that without sarcasm. " +
                "Sera Voss, the Ardenne woman, Aldous Fenn — " +
                "you assembled the entire picture. That is genuinely impressive. " +
                "It does not change anything, but I wanted to acknowledge it " +
                "before we proceed to the part where it stops mattering.' " +
                "He looks at the shard in your hand. " +
                "He looks at the ring on your finger. " +
                "Something crosses his face that is not quite surprise " +
                "but is the closest thing to it you suspect he has experienced in decades. " +
                "'Ah,' he says. 'She gave you that. I did not account for that.' " +
                "He unclasp his hands. " +
                "'Well,' he says. 'Let us see what it does.'";

        // ── USE THE RING ──────────────────────────────────────────────────────
        ChoiceReward rewardRingWorks = new ChoiceReward(
                "The binding remembered", 0, null,
                "The ring knows what it is for. " +
                        "You hold the fourth shard toward the plinth and the ring does the rest — " +
                        "a sound that is not a sound, a light that is not light, " +
                        "and Mordecai Vane moves for the first time with something other than deliberate calm. " +
                        "He moves fast. He moves like a man who has spent two hundred years " +
                        "thinking about what he would do if this specific situation arose " +
                        "and has a great many prepared responses. " +
                        "The servants he kept in reserve come from the passage behind you. " +
                        "He comes from the front. " +
                        "But the ring is already doing something to the chamber — " +
                        "the walls are remembering their original arrangement, " +
                        "the stone is unconvincing itself, " +
                        "and Mordecai fights with one eye on the plinth " +
                        "and the expression of a man watching a plan he spent two centuries on " +
                        "develop a significant structural problem. " +
                        "You give the problem time to develop. " +
                        "When it is over the plinth is inert and Mordecai Vane is bound again, " +
                        "this time not in iron but in the chamber itself, " +
                        "which closes around him with the patience of stone that has been asked nicely " +
                        "and found the request reasonable. " +
                        "The ring is cool on your finger. " +
                        "In the silence that follows you can hear, very faintly, " +
                        "from somewhere above you, the sound of the city going about its business " +
                        "with no idea what just happened underneath it. " +
                        "You think about the girl in the well. " +
                        "You think about Mira Ardenne retying the knot. " +
                        "You think about Aldous Fenn setting down a very heavy thing. " +
                        "You brought all of it here and it was enough. " +
                        "It was exactly enough.",
                100, 80, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 2, itemGenerator.generatePotionItem(), 3), state, 50);

        List<Creature> monstersRing = new ArrayList<>();
        monstersRing.add(MonsterGenerator.MORDECAI_THE_WICKED.getMonster());
        monstersRing.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(3));
        monstersRing.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(2));

        Choice ringFight = new ChoiceFight(
                "Let the ring lead", 2, null,
                "You hold the shard forward and open your hand around the ring " +
                        "and trust that something made two hundred years ago " +
                        "for exactly this moment knows what it is doing.",
                2, monstersRing, adventureService, rewardRingWorks, state);

        List<Choice> ringSubchoices = new ArrayList<>();
        ringSubchoices.add(ringFight);

        Choice useTheRing = new Choice(
                "Use the ring", 1,
                ringSubchoices,
                "He said he did not account for it. " +
                        "That is the first uncertainty he has shown " +
                        "and you intend to make it the last thing he underestimates.",
                state);

        // ── PLACE THE FOURTH SHARD ────────────────────────────────────────────
        ChoiceReward rewardShardPlaced = new ChoiceReward(
                "The seal completed — and broken", 0, null,
                "The moment the fourth shard touches the plinth the chamber responds — " +
                        "not with the gentle unbinding the ring would have managed " +
                        "but with something considerably less controlled. " +
                        "The seal completes itself and then immediately tries to do what it was made to do " +
                        "with no one at the mechanism to moderate the process. " +
                        "Mordecai moves. You fight him in a chamber that is actively restructuring itself " +
                        "around you both, stone shifting underfoot, " +
                        "the light from the completed seal throwing everything into sharp relief " +
                        "and then no relief and then sharp again. " +
                        "He is extraordinary. Two hundred years of preparation and a mind " +
                        "that has had nothing to do but think. " +
                        "You are five people who have been walking very fast for several weeks " +
                        "and have run out of patience entirely. " +
                        "It turns out this is sufficient. " +
                        "The seal takes him mid-sentence — he is explaining something, " +
                        "which you suspect is a habit he never managed to break — " +
                        "and the chamber seals after him with a sound like an argument " +
                        "that has finally been resolved. ",
                80, 60, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 45);

        List<Creature> monstersShardPlaced = new ArrayList<>();
        monstersShardPlaced.add(MonsterGenerator.MORDECAI_THE_WICKED.getMonster());
        monstersShardPlaced.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersShardPlaced.addAll(MonsterGenerator.ZOMBIE.getMonster(3));
        monstersShardPlaced.add(MonsterGenerator.DARK_MAGE.getMonster());

        Choice shardFight = new ChoiceFight(
                "Fight in the restructuring chamber", 3, null,
                "The chamber is moving and Mordecai is moving " +
                        "and you commit to the chaos entirely " +
                        "because controlled situations are where he has the advantage " +
                        "and chaos is something you have considerably more recent experience with.",
                0, monstersShardPlaced, adventureService, rewardShardPlaced, state);

        List<Choice> shardSubchoices = new ArrayList<>();
        shardSubchoices.add(shardFight);

        Choice placeTheShard = new Choice(
                "Place the fourth shard on the plinth", 1,
                shardSubchoices,
                "He wants the fourth shard. He has spent two hundred years wanting it. " +
                        "You put it down and give it to him " +
                        "and let the seal decide what happens next.",
                state);

        // ── TALK TO HIM ───────────────────────────────────────────────────────
        ChoiceReward rewardTalkTurns = new ChoiceReward(
                "The conversation that mattered", 0, null,
                "He talks because he has not talked to anyone capable of following him " +
                        "in longer than you have been alive. " +
                        "The Unmaking, he explains, is not destruction. " +
                        "It is a correction. The world was made with a flaw — " +
                        "he found it, two hundred years ago, in a footnote in a text " +
                        "that no longer exists because he burned it after memorising it, " +
                        "which he acknowledges was perhaps not his best decision. " +
                        "The flaw compounds. Slowly, but it compounds. " +
                        "In another three centuries it will be irreversible. " +
                        "The Unmaking corrects it. The process is, he concedes, " +
                        "somewhat catastrophic for anyone in the immediate vicinity " +
                        "but the long-term benefits are — " +
                        "you stop listening at this point and use the ring. " +
                        "He is mid-sentence when you do it, which you feel slightly bad about, " +
                        "but his argument had a significant flaw in the section about immediate vicinity " +
                        "and you decided not to engage with the rest of it. " +
                        "The ring and the shard together do what they were made to do. " +
                        "The chamber does the rest. ",
                80, 40, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 40);

        List<Creature> monstersTalk = new ArrayList<>();
        monstersTalk.add(MonsterGenerator.MORDECAI_THE_WICKED.getMonster());
        monstersTalk.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));
        monstersTalk.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersTalk.add(MonsterGenerator.DARK_MAGE.getMonster());

        ChoiceReward rewardTalkBetrayed = new ChoiceReward(
                "He was always going to do that", 0, null,
                "He talks. You listen. He is compelling, which you expected, " +
                        "and reasonable, which you did not, " +
                        "and somewhere in the third minute of his explanation " +
                        "the servants he kept in the passage make their move " +
                        "because he was always going to do that " +
                        "and the talking was the oldest distraction in the world " +
                        "and you walked into it with both eyes open " +
                        "because you wanted to know what he had to say. " +
                        "You fight your way through it. " +
                        "Mordecai, to his credit, stays to finish the fight " +
                        "rather than running, which suggests he respects you " +
                        "or has nowhere left to go, and you are not sure which. " +
                        "When it is over you use the ring on the plinth " +
                        "and the chamber closes and it is done " +
                        "and you still do not know what the flaw in the world is " +
                        "and you have decided this is probably fine.",
                60, 40, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 35);

        Choice talkFight = new ChoiceFight(
                "He was always going to do that", 0, null,
                "The servants come from the passage at his signal, " +
                        "which was the pause between his third and fourth sentences " +
                        "and which you only identify as a signal in retrospect.",
                0, monstersTalk, adventureService, rewardTalkBetrayed, state);

        Map<Choice, Integer> talkOutcomes = new LinkedHashMap<>();
        talkOutcomes.put(rewardTalkTurns, 1);
        talkOutcomes.put(talkFight, 1);

        Choice talkToMordecai = new ChoiceRandom(
                "Talk to him", 1,
                talkOutcomes,
                "He is two hundred and fifty years old and has been waiting for someone " +
                        "to have this conversation. " +
                        "You would like to know what he actually wants before you decide anything. " +
                        "You ask.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(useTheRing);
        subchoices.add(placeTheShard);
        subchoices.add(talkToMordecai);

        Choice root = new Choice("The Unmaking of Mordecai Vane", 3, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 25, "", root);
    }

    public Encounter TheFrozenPass() {

        String encounterDescription = "The mountain pass looked manageable from the valley. " +
                "Most things look manageable from the valley. " +
                "Three hours in, the path has narrowed to a ledge, " +
                "the wind has developed opinions, " +
                "and the temperature has dropped in the specific way that suggests " +
                "it is not finished dropping. " +
                "The pass curves ahead around a granite outcrop " +
                "and from beyond the curve comes a sound that is not wind — " +
                "rhythmic, low, the sound of something large breathing in a place " +
                "where large things should not be comfortable. " +
                "At the curve itself, sitting on a pack with his back against the granite " +
                "and his eyes on the path ahead, is a mountain guide. " +
                "Experienced, from the look of him — the kind of weathered " +
                "that only comes from decades of poor decisions at altitude. " +
                "He has a pickaxe across his knees and the expression of a man " +
                "who has decided to wait for someone else to go first " +
                "and is entirely comfortable with that decision. " +
                "'Wyvern,' he says, without looking at you.";

        // ── FIND ANOTHER WAY AROUND ───────────────────────────────────────────
        ChoiceReward rewardAroundSuccess = new ChoiceReward(
                "The long way works", 3, null,
                "The guide knows a traverse — barely a path, more of a suggestion " +
                        "scratched into the rock face by someone with a very different " +
                        "relationship to personal safety than you currently have. " +
                        "It takes two hours and one moment that nobody mentions afterward " +
                        "but everyone is thinking about for the rest of the day. " +
                        "You come out above the pass on the far side " +
                        "and look down to where the wyvern is still settled on the path below, " +
                        "vast and bronze-coloured and completely unaware of you, " +
                        "and there is something about seeing it from above and safe " +
                        "that is almost worth the traverse. Almost. " +
                        "The guide finds a cache of supplies tucked into a crevice " +
                        "by a previous party who did not come back for them. " +
                        "He splits it without comment.",
                30, 20, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 10);

        ChoiceReward rewardAroundFail = new ChoiceReward(
                "The traverse disagreed", 0, null,
                "The traverse is worse than the guide described, " +
                        "which is saying something given how he described it. " +
                        "You make it across but arrive on the far side more shaken than you left " +
                        "and minus one pack that nobody is going back for. " +
                        "The guide is unsympathetic. " +
                        "'Mountains,' he says, as though this explains everything. " +
                        "It mostly does.",
                15, 10, null, null, state, 6);

        Map<Choice, Integer> aroundOutcomes = new LinkedHashMap<>();
        aroundOutcomes.put(rewardAroundSuccess, 1);
        aroundOutcomes.put(rewardAroundFail, 1);

        Choice findWayAround = new ChoiceRandom(
                "Ask the guide for another route", 1,
                aroundOutcomes,
                "The guide has been sitting here for two hours. " +
                        "He has had time to consider options. " +
                        "You ask if any of them are viable.",
                state);

        // ── DRIVE IT OFF ──────────────────────────────────────────────────────
        ChoiceReward rewardDriveOff = new ChoiceReward(
                "The pass cleared", 0, null,
                "The wyvern is juvenile and, once engaged, " +
                        "considerably less committed to the confrontation than a mature one would be. " +
                        "It tests you twice, decides the ledge is not worth the argument, " +
                        "and launches itself off the edge of the path with the sulky dignity " +
                        "of something that has decided to leave on its own terms. " +
                        "The guide watches it go with professional interest. " +
                        "'Faster than I expected,' he says. " +
                        "'Usually they're more stubborn at that age.' " +
                        "He falls in behind you without being asked, " +
                        "apparently having decided that anyone who can move a juvenile wyvern " +
                        "is worth following through a mountain pass. " +
                        "He pays his way — he knows where things are cached up here " +
                        "the way other people know where things are in their own kitchen.",
                45, 25, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        List<Creature> monstersDriveOff = new ArrayList<>();
        monstersDriveOff.add(MonsterGenerator.WYVERN.getMonster());
        monstersDriveOff.addAll(MonsterGenerator.CAVE_BAT.getMonster(3));

        Choice driveOffFight = new ChoiceFight(
                "Drive the wyvern from the path", 2, null,
                "You round the outcrop weapons drawn. " +
                        "The wyvern is exactly where the guide said — " +
                        "large, bronze, and deeply unimpressed by your arrival. " +
                        "The bats roosting in the rock face above it are a surprise. " +
                        "They are not a pleasant surprise.",
                1, monstersDriveOff, adventureService, rewardDriveOff, state);

        List<Choice> driveSubchoices = new ArrayList<>();
        driveSubchoices.add(driveOffFight);

        Choice driveItOff = new Choice(
                "Drive it off", 1,
                driveSubchoices,
                "A juvenile wyvern is not a mature one. " +
                        "You have dealt with worse. " +
                        "You round the outcrop and make your position clear.",
                state);

        // ── WAIT IT OUT ───────────────────────────────────────────────────────
        ChoiceReward rewardWaitLeaves = new ChoiceReward(
                "Patience rewarded", 3, null,
                "An hour later the wyvern lifts its head, considers something, " +
                        "and departs with the unhurried confidence of a creature " +
                        "that has never once been told what to do. " +
                        "The guide watches it go and nods once, satisfied. " +
                        "'Always move eventually,' he says. " +
                        "'People forget that. They panic and do something loud " +
                        "and then they're dealing with an annoyed wyvern on a narrow ledge " +
                        "which is nobody's preferred situation.' " +
                        "He stands, shoulders his pack, and leads you through at a pace " +
                        "that suggests he has been ready to go for some time. " +
                        "He stops at a specific rock formation on the far side " +
                        "and removes three stones to reveal a hollow. " +
                        "Inside: a small cache, his own, left last season. " +
                        "'I always leave something on the way out,' he says. " +
                        "'In case I need something on the way back. " +
                        "I don't think I'll be coming back this way.' " +
                        "He gives you the cache without further explanation.",
                35, 15, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 10);

        ChoiceReward rewardWaitStays = new ChoiceReward(
                "It is not moving", 2, null,
                "An hour passes. The breathing continues. " +
                        "The guide eats something from his pack without offering to share, " +
                        "which seems fair given that he has been here considerably longer. " +
                        "Another hour. " +
                        "The wyvern has apparently decided this is home now. " +
                        "'Sometimes they do that,' the guide says, " +
                        "with the equanimity of a man for whom this is a known category of problem. " +
                        "'We should find another way.' " +
                        "He stands, shoulders his pack, and takes you on the traverse " +
                        "as though the last two hours were a perfectly normal investment of time.",
                15, 10, null, null, state, 4);

        Map<Choice, Integer> waitOutcomes = new LinkedHashMap<>();
        waitOutcomes.put(rewardWaitLeaves, 1);
        waitOutcomes.put(rewardWaitStays, 2);

        Choice waitItOut = new ChoiceRandom(
                "Wait it out with the guide", 1,
                waitOutcomes,
                "The guide has been waiting two hours and seems content to wait indefinitely. " +
                        "You settle in beside him. " +
                        "He does not make conversation. " +
                        "This is restful.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(findWayAround);
        subchoices.add(driveItOff);
        subchoices.add(waitItOut);

        Choice root = new Choice("The Frozen Pass", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 3, "", root);
    }

    public Encounter TheScorchedVillage() {

        String encounterDescription = "The smell comes first — not woodsmoke but the specific acrid character " +
                "of stone that has been heated beyond what stone is designed to experience. " +
                "The village of Ashford sits in a bowl in the mountains " +
                "the way villages in bowls in mountains always sit, " +
                "sheltered on three sides, open to the south, " +
                "which is the direction it came from based on the scorch pattern. " +
                "The scorch pattern is considerable. " +
                "The village is not gone — this is the first surprise. " +
                "Three buildings burned, one completely, " +
                "but the rest stand intact with the slightly stunned quality " +
                "of things that expected to be ash and aren't. " +
                "The second surprise is the size of the impact marks in the snow " +
                "on the southern approach — " +
                "eight of them, arranged in a pattern you have seen before " +
                "in a clearing in a forest, in the impressions left by something " +
                "with eight legs the size of wagon wheels, " +
                "except these are not eight-legged impressions. " +
                "These are four. " +
                "Each one is roughly the size of a cart. " +
                "The third surprise is the villagers — " +
                "they are still here. " +
                "All of them, gathered in the square around a fire " +
                "that seems almost offensively small given recent events, " +
                "looking at you with the expression of people who have " +
                "decided that whatever comes next cannot be worse than what just happened " +
                "and are already being proven uncertain about this.";

        // ── TALK TO THE VILLAGERS ─────────────────────────────────────────────
        ChoiceReward rewardTalkElder = new ChoiceReward(
                "The account of it", 3, null,
                "The village elder is a woman named Brynn who delivers information " +
                        "the way she probably delivers everything — " +
                        "without embellishment and without particular interest " +
                        "in whether you find it comfortable. " +
                        "It came from the south at mid-morning, she says. " +
                        "Not diving, not hunting — passing through, " +
                        "which is a distinction she makes with some emphasis. " +
                        "It was not interested in the village. " +
                        "The burning was incidental, she believes, " +
                        "the way fire is incidental when something that large moves through cold air " +
                        "and the temperature differential does things to its breath. " +
                        "It landed once, briefly, in the southern field. " +
                        "It looked at something on the ground — she could not see what from where she stood — " +
                        "and then it left, northeast, following the high ridge. " +
                        "She sends her grandson to fetch what they found in the field after it left. " +
                        "He comes back with a leather satchel, scorched on one side, " +
                        "that belonged to a merchant who passed through four days ago " +
                        "heading northeast on the ridge road. " +
                        "Inside the satchel: trade goods, a journal, and a map " +
                        "with a route marked to a location three days northeast " +
                        "labelled in handwriting she does not recognise: " +
                        "SUMMIT CACHE — DO NOT APPROACH WITHOUT SIGNAL. " +
                        "The dragon followed the merchant's road. " +
                        "Brynn looks at the map and then at you " +
                        "with the expression of someone who has connected two things " +
                        "and found the connection troubling. " +
                        "'It knew where he was going,' she says. " +
                        "'It was following him. Not hunting him. Following him.' " +
                        "She gives you the satchel and everything in it " +
                        "and the clear implication that she would like you " +
                        "to go northeast and find out why.",
                30, 20, List.of(itemGenerator.generateItem()), null, state, 14);

        List<Choice> talkSubchoices = new ArrayList<>();
        talkSubchoices.add(rewardTalkElder);

        Choice talkToVillagers = new Choice(
                "Talk to the villagers", 1,
                List.of(rewardTalkElder),
                "They were here. They saw it. " +
                        "You settle beside their fire and ask Brynn to start from the beginning.",
                state);

        // ── EXAMINE THE IMPACT MARKS ──────────────────────────────────────────
        ChoiceReward rewardExamineMarks = new ChoiceReward(
                "The scale of it established", 2, null,
                "The impact marks are deeper on the right side than the left, " +
                        "which means it favours one side when it lands, " +
                        "which means it has preferences, " +
                        "which means it has been landing long enough to develop them. " +
                        "Old. Not ancient — the marks have a precision that deteriorates with age — " +
                        "but old enough that landing is a considered act rather than an instinctive one. " +
                        "In the centre of the landing zone the snow is entirely gone, " +
                        "melted and then refrozen in a ring, " +
                        "and in the centre of the ring the frozen ground has been disturbed. " +
                        "Something was here before it landed. " +
                        "You dig carefully and find, six inches down, " +
                        "a small bronze disc the size of a coin but heavier, " +
                        "stamped with a mark you do not recognise " +
                        "on one side and worn completely smooth on the other " +
                        "from what must have been decades of handling. " +
                        "It is warm in a way the frozen ground cannot account for. " +
                        "The dragon landed specifically here, specifically on this, " +
                        "and then specifically left it. " +
                        "You are beginning to develop a sense that specifically " +
                        "is the correct word for most of what this creature does.",
                25, 15, List.of(itemGenerator.generateItem()), null, state, 12);

        List<Choice> examineSubchoices = new ArrayList<>();
        examineSubchoices.add(rewardExamineMarks);

        Choice examineMarks = new Choice(
                "Examine the impact marks", 1,
                List.of(rewardExamineMarks),
                "Whatever made those marks made them deliberately. " +
                        "You walk the southern approach and look carefully at what the snow recorded.",
                state);

        // ── HELP THE VILLAGERS ────────────────────────────────────────────────
        ChoiceReward rewardHelpSuccess = new ChoiceReward(
                "Ashford stabilised", 0, null,
                "The burned building is a loss but the other two can be made weather-tight " +
                        "before nightfall with enough hands. " +
                        "You provide the hands. " +
                        "The villagers provide directions, information delivered sideways " +
                        "while everyone is doing something else, " +
                        "and a meal that is considerably better than the circumstances suggest it should be. " +
                        "A man named Corvin who lost the most — the completely burned building was his — " +
                        "turns out to be the one who got closest. " +
                        "He was in his doorway when it landed. " +
                        "He describes it with the flat precision of someone who has been over it " +
                        "many times in his head since this morning. " +
                        "Bronze-coloured, he says — not the deep bronze of old metal " +
                        "but the bright bronze of something that has been in cold air " +
                        "at high altitude for a very long time and is coloured by it. " +
                        "The eyes, he says, were the part he keeps returning to. " +
                        "Not feral. Not hunting. " +
                        "Considering. " +
                        "It looked at the field, at the satchel specifically, " +
                        "and then it looked at him, and then it left " +
                        "and he has been trying to decide what the look meant ever since. " +
                        "'It knew I was there,' he says. " +
                        "'It just didn't care. " +
                        "I've been hunted by things before. " +
                        "This wasn't that.' " +
                        "He gives you his father's climbing gear — " +
                        "good quality, mountain-made, worth considerably more than he implies. " +
                        "'If you're going up the ridge,' he says, " +
                        "'you'll want it more than I will for a while.'",
                35, 20, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        List<Creature> monstersHelp = new ArrayList<>();
        monstersHelp.addAll(MonsterGenerator.CAVE_BAT.getMonster(4));
        monstersHelp.addAll(MonsterGenerator.HARPY.getMonster(2));

        ChoiceReward rewardHelpFail = new ChoiceReward(
                "Interrupted", 0, null,
                "You are halfway through boarding up Corvin's ruin " +
                        "when the bats come down from the scorched rafters " +
                        "and the harpies that were roosting in the burned eaves " +
                        "decide that the disturbance is your fault specifically. " +
                        "You deal with it. The villagers help with improvised tools " +
                        "and more confidence than you expected from people " +
                        "who have already had a difficult morning. " +
                        "Afterward Brynn gives you what the dragon left in the field " +
                        "and the clear expectation that you will do something about the situation. " +
                        "The expectation is delivered without words. " +
                        "It does not need words.",
                20, 15, List.of(itemGenerator.generatePotionItem()), null, state, 10);

        Choice helpFight = new ChoiceFight(
                "The ruins are not empty", 0, null,
                "Something in the scorched rafters does not appreciate the disturbance. " +
                        "Several somethings, in fact, and they have friends on the eaves.",
                0, monstersHelp, adventureService, rewardHelpFail, state);

        Map<Choice, Integer> helpOutcomes = new LinkedHashMap<>();
        helpOutcomes.put(rewardHelpSuccess, 2);
        helpOutcomes.put(helpFight, 1);

        Choice helpVillagers = new ChoiceRandom(
                "Help repair the damage", 1,
                helpOutcomes,
                "The village is not gone but it is damaged and winter in the mountains " +
                        "does not make allowances for structural problems. " +
                        "You put your packs down and start working.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(talkToVillagers);
        subchoices.add(examineMarks);
        subchoices.add(helpVillagers);

        Choice root = new Choice("The Scorched Village", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 3, "", root);
    }

    public Encounter TheSummitCache() {

        String encounterDescription = "The ridge road is not a road in any sense that would satisfy " +
                "someone who had not spent time in mountains. " +
                "It is a series of cairns connected by the idea of intention, " +
                "ascending northeast along a spine of granite " +
                "that the wind has been working on for longer than anyone has been counting. " +
                "Three days of it brings you to a place where the ridge widens " +
                "into a shelf of rock large enough to be called a plateau " +
                "if you were being generous and a ledge if you were being accurate. " +
                "At the back of the shelf, built into the rock face itself, " +
                "is a structure — not a building exactly, more a negotiation between " +
                "the existing stone and someone's determination to have walls. " +
                "It has survived up here for long enough that the stone used to build it " +
                "and the stone it is built against have developed a similar patina " +
                "and are becoming difficult to tell apart. " +
                "The door is iron, set flush, with no handle on the outside " +
                "and a symbol above the frame that you have seen before " +
                "on the map from the merchant's satchel: SUMMIT CACHE — DO NOT APPROACH WITHOUT SIGNAL. " +
                "In front of the door, sitting cross-legged on the stone " +
                "with the absolute stillness of someone who has been meditating " +
                "or possibly frozen and you cannot immediately tell which, " +
                "is the merchant. " +
                "He opens his eyes when you are six feet away. " +
                "'You took longer than I expected,' he says. " +
                "'I've been here four days. " +
                "I was beginning to think Brynn kept the satchel.'";

        // ── TALK TO THE MERCHANT ──────────────────────────────────────────────
        ChoiceReward rewardTalkMerchant = new ChoiceReward(
                "The shape of it", 3, null,
                "His name is Davin Coyle and he is not a merchant " +
                        "in the way that Aldous Fenn is not merely a collector " +
                        "and Sera Voss is not merely a trading family. " +
                        "He has been coming to this cache for eleven years. " +
                        "He did not build it — it was here when he found it, " +
                        "along with a letter inside addressed to whoever found it next, " +
                        "which was him, which he found unsettling at the time " +
                        "and has found progressively less unsettling as the years have passed " +
                        "because he has had time to adjust. " +
                        "The cache contains records. Not treasure — records. " +
                        "Eleven years of records that Davin has been adding to " +
                        "and however many years of records that preceded him, " +
                        "all of them on the same subject: " +
                        "the dragon that has been flying this ridge for as long as anyone who left a record " +
                        "has been leaving records. " +
                        "His name — the dragon's name, Davin says this with the slight self-consciousness " +
                        "of a man who is aware how it sounds — is Varath. " +
                        "He is not a wild creature. He is not a territorial predator. " +
                        "He is, as best as eleven years of careful observation can establish, " +
                        "a custodian. " +
                        "Of what, Davin says, he has spent eleven years trying to determine, " +
                        "and the most honest answer he can give is: everything above the snowline. " +
                        "The burning at Ashford was not aggression. " +
                        "Something moved through the village the night before Varath arrived — " +
                        "Davin saw it from the ridge, could not identify it, " +
                        "lost it in the dark below the treeline. " +
                        "Varath arrived the next morning and landed in the field " +
                        "and Davin believes, from eleven years of watching, " +
                        "that he was checking. " +
                        "That the landing was an inspection, not an attack. " +
                        "That whatever passed through Ashford in the dark " +
                        "was what Varath was actually following. " +
                        "Davin looks at you steadily. " +
                        "'Something is moving in these mountains,' he says. " +
                        "'Something that Varath is concerned about. " +
                        "In eleven years I have never seen him concerned before.' " +
                        "He opens the iron door with a signal device inside his coat " +
                        "and takes you into the cache.",
                30, 20, List.of(itemGenerator.generateItem()), null, state, 18);

        List<Choice> talkSubchoices = new ArrayList<>();
        talkSubchoices.add(rewardTalkMerchant);

        Choice talkToMerchant = new Choice(
                "Talk to him", 1,
                List.of(rewardTalkMerchant),
                "He has been sitting here for four days waiting for someone. " +
                        "He clearly has things to say. " +
                        "You sit down on the cold stone across from him and ask.",
                state);

        // ── EXAMINE THE CACHE ─────────────────────────────────────────────────
        ChoiceReward rewardExamineCache = new ChoiceReward(
                "Eleven years of watching", 3, null,
                "The interior of the cache is one room, " +
                        "dry in the way that only very old deliberate construction stays dry, " +
                        "with shelves on three walls holding bound journals " +
                        "in two distinct hands — one old, one newer. " +
                        "The older records go back further than the newer ones can date precisely, " +
                        "written in a style that places them at least a century past. " +
                        "The subject is consistent across all of them: " +
                        "flight patterns, landing sites, behavioural observations, " +
                        "a cross-referenced index of locations that receives regular attention " +
                        "and locations that receive irregular attention " +
                        "and locations that have received attention exactly once " +
                        "and never again. " +
                        "The dragon has a name in the older records. Varath. " +
                        "The older records also contain something the newer ones don't — " +
                        "a section titled Varath's Purpose, " +
                        "which is written with the confidence of someone who has spent " +
                        "considerably longer than eleven years on the question " +
                        "and arrived at an answer they found alarming enough to record carefully. " +
                        "The section is three pages. " +
                        "You read all three. " +
                        "When you finish, Davin is watching you from the door " +
                        "with the expression of a man who read the same three pages eleven years ago " +
                        "and has been living with them since. " +
                        "'The short version,' he says, " +
                        "'is that something in these mountains was put here on purpose. " +
                        "Something old. And Varath has been making sure it stays put.' " +
                        "He pauses. " +
                        "'Until recently.'",
                35, 15, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20);

        List<Choice> examineSubchoices = new ArrayList<>();
        examineSubchoices.add(rewardExamineCache);

        Choice examineCache = new Choice(
                "Ask to see inside the cache", 1,
                List.of(rewardExamineCache),
                "The door has no handle on the outside and a warning above the frame. " +
                        "Davin has a signal device. " +
                        "You ask him to use it.",
                state);

        // ── LOOK FOR VARATH ───────────────────────────────────────────────────
        ChoiceReward rewardVarathSeen = new ChoiceReward(
                "Seen from a distance", 2, null,
                "The plateau gives a clear view to the northeast " +
                        "where the ridge continues toward the high peaks. " +
                        "You scan for twenty minutes before you find him — " +
                        "not flying but perched, " +
                        "on a prominence three peaks distant, " +
                        "facing southwest, facing you, " +
                        "absolutely motionless in the way that very large things can be motionless " +
                        "when they choose to be and the wind does not trouble them. " +
                        "He is bronze in the mountain light and considerably larger " +
                        "than the impact marks in the snow prepared you for. " +
                        "He watches you for a long time. " +
                        "You watch him back. " +
                        "After perhaps ten minutes he turns his head northeast " +
                        "and then back to you, " +
                        "once, deliberately, " +
                        "and then lifts from the prominence and is gone " +
                        "over the ridgeline before you have finished processing " +
                        "what the gesture looked like. " +
                        "Davin, beside you, says nothing for a moment. " +
                        "'He's never done that,' he says eventually. " +
                        "'In eleven years. He has never acknowledged anyone on this plateau.' " +
                        "He looks at the ring on your finger. " +
                        "'What is that?' he says.",
                20, 10, null, null, state, 14);

        ChoiceReward rewardVarathNotSeen = new ChoiceReward(
                "The sky stays empty", 2, null,
                "You watch the ridge for the better part of an hour " +
                        "and see nothing larger than a hawk. " +
                        "Davin tells you this is unusual. " +
                        "In eleven years there has not been a day when Varath " +
                        "was not visible from the plateau at least once. " +
                        "Not once, he says, with the emphasis of a man " +
                        "for whom eleven years of consistent data " +
                        "makes a single absence feel like a very loud sound. " +
                        "'He's not gone,' Davin says. " +
                        "'He doesn't leave. This is his range — all of it, " +
                        "every peak you can see from here, his. " +
                        "If he's not visible he's below the ridgeline ' " +
                        "He pauses. " +
                        "'He's never below the ridgeline during the day. " +
                        "Something is happening.'",
                15, 10, null, null, state, 10);

        Map<Choice, Integer> varathOutcomes = new LinkedHashMap<>();
        varathOutcomes.put(rewardVarathSeen, 1);
        varathOutcomes.put(rewardVarathNotSeen, 1);

        Choice lookForVarath = new ChoiceRandom(
                "Scan the peaks for the dragon", 1,
                varathOutcomes,
                "If Varath follows this ridge and Davin has been watching for eleven years " +
                        "he knows where to look. " +
                        "You shade your eyes against the mountain light and search the high prominences.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(talkToMerchant);
        subchoices.add(examineCache);
        subchoices.add(lookForVarath);

        Choice root = new Choice("The Summit Cache", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 5, "", root);
    }

    public Encounter WhatMovesInTheDark() {

        String encounterDescription = "Davin's records give you three locations below the ridgeline " +
                "where Varath has shown what eleven years of observation " +
                "have taught Davin to recognise as agitation — " +
                "circling patterns, lower altitude than usual, " +
                "the specific wingbeat cadence he documented as alert rather than patrol. " +
                "The closest is a canyon two hours southwest, " +
                "where a glacial river has spent several thousand years " +
                "making a case for itself against the rock " +
                "and won convincingly. " +
                "You find the canyon without difficulty. " +
                "You find what is in the canyon with rather more difficulty " +
                "because what is in the canyon is doing something to the light. " +
                "Not darkness — the sun is directly overhead and the canyon walls " +
                "catch it and hold it the way canyon walls do. " +
                "Something else. A quality to the air that makes depth perception " +
                "slightly unreliable and edges slightly imprecise, " +
                "as though the canyon is being seen through water. " +
                "At the river's edge, half submerged, " +
                "is a structure that was not built so much as extruded — " +
                "black stone pushed up through the riverbed " +
                "in columns that lean toward each other " +
                "without quite meeting at the top, " +
                "and between the columns something moves " +
                "that is not water and not air and not anything " +
                "you have an immediate word for. " +
                "On the near bank, keeping distance from the columns " +
                "with the specific wariness of creatures that know exactly " +
                "what they are being wary of, " +
                "are three figures in travelling clothes " +
                "who are clearly not travellers. " +
                "They have the look of people doing a job " +
                "and the look of people who have realised the job " +
                "is considerably larger than advertised. " +
                "One of them sees you. " +
                "She does not reach for a weapon. " +
                "She reaches for a notebook.";

        // ── APPROACH THE FIGURES ──────────────────────────────────────────────
        ChoiceReward rewardApproachTalks = new ChoiceReward(
                "Scholars, of a kind", 3, null,
                "The one with the notebook is called Essie. " +
                        "She introduces the other two as her colleagues " +
                        "in a way that suggests the word colleagues " +
                        "is doing significant work. " +
                        "They are from an institution she names " +
                        "with the careful neutrality of someone who has learned " +
                        "that naming it tends to end conversations. " +
                        "They came to the canyon three days ago following records " +
                        "that suggested this site had been dormant for two centuries " +
                        "and was now, as of approximately six weeks ago, not. " +
                        "The structure in the river — she calls it a seam, " +
                        "which is a technical term she does not fully explain " +
                        "but which you understand to mean a place where something " +
                        "on the other side is pressing against the boundary " +
                        "between that side and this one. " +
                        "The boundary is thinning. " +
                        "Not broken — not yet — but thinning, " +
                        "which she says with the equanimity of someone " +
                        "who has decided that professional detachment " +
                        "is the only available response to this information. " +
                        "Six weeks ago, she says, is when the records changed. " +
                        "Six weeks ago is also, she notes, looking at you " +
                        "with an expression that has more in it than the neutral voice suggests, " +
                        "when Varath began his altered flight patterns. " +
                        "He knows. He has always known about the seam — " +
                        "her institution's older records suggest he is in some sense " +
                        "responsible for keeping it closed — " +
                        "and something has changed in the last six weeks " +
                        "that has him flying lower and slower over this canyon " +
                        "than he has in any observation her institution has on file. " +
                        "'Something on the other side is pushing,' she says. " +
                        "'We don't know what. We don't know why now. " +
                        "We don't know if Varath can hold it alone.' " +
                        "She looks at the columns in the river. " +
                        "The thing between them moves in a way that has no name. " +
                        "'We were sent to observe,' she says. " +
                        "'I am beginning to think observation is insufficient.'",
                30, 20, List.of(itemGenerator.generateItem()), null, state, 18);

        List<Choice> approachSubchoices = new ArrayList<>();
        approachSubchoices.add(rewardApproachTalks);

        Choice approachFigures = new Choice(
                "Approach the figures", 1,
                List.of(rewardApproachTalks),
                "They are not surprised to see you. " +
                        "The one with the notebook is already writing something down. " +
                        "You walk toward them with your hands visible " +
                        "and your weapons where they are.",
                state);

        // ── EXAMINE THE STRUCTURE ─────────────────────────────────────────────
        ChoiceReward rewardExamineSeam = new ChoiceReward(
                "The seam examined", 2, null,
                "Closer than is probably wise, " +
                        "the columns resolve from extruded stone " +
                        "into something that was never stone in the way stone usually is — " +
                        "the grain runs wrong, vertically where it should run horizontally, " +
                        "and the surface is not cold. " +
                        "It is not warm either. " +
                        "It is the temperature of a place where temperature " +
                        "has not been asked to have an opinion. " +
                        "Between the columns the movement is worse up close — " +
                        "not threatening, not directed, " +
                        "but present in the way that pressure is present, " +
                        "the way a room feels full before you count the people in it. " +
                        "On the nearest column, at eye level, " +
                        "scratched into the not-stone with something sharp " +
                        "and considerable conviction, is a date. " +
                        "Two hundred and seven years ago. " +
                        "Beside the date a single word in the old tongue " +
                        "that you cannot read except that Aldous Fenn " +
                        "would be able to and that you make a careful copy of " +
                        "in case you find yourself talking to Aldous Fenn again. " +
                        "Below the date and the word, " +
                        "added much more recently — the scratching is pale, not yet weathered — " +
                        "a second date. " +
                        "Six weeks ago. " +
                        "No word this time. Just the date " +
                        "and three vertical lines that might be a tally " +
                        "or might be something else " +
                        "and you stand in the distorted light of the canyon " +
                        "and look at the gap between the two dates " +
                        "and feel the weight of two hundred years of something " +
                        "that has been sitting very still and is now, apparently, not.",
                25, 15, null, null, state, 14);

        ChoiceReward rewardExaminePulls = new ChoiceReward(
                "It noticed you", 0, null,"You get within four feet of the nearest column " +
                        "before the ring on your finger goes cold. " +
                        "Not cool — cold, the cold of the bronze disc from Ashford field, " +
                        "the cold of the shard from the Ardenne family, " +
                        "the specific cold of old things recognising other old things " +
                        "across a distance that is not entirely physical. " +
                        "The movement between the columns changes. " +
                        "It orients. " +
                        "You cannot see eyes but you understand that you are being looked at " +
                        "from a direction that does not correspond to any of the cardinal points " +
                        "you have navigational confidence in. " +
                        "You step back. " +
                        "The movement follows your step, tracking, " +
                        "and then — after a moment that stretches — " +
                        "loses interest, or decides against, " +
                        "or makes a choice you cannot interpret, " +
                        "and returns to its previous undirected state. " +
                        "Essie, from the bank behind you, says: " +
                        "'Don't do that again.' " +
                        "'What happened?' you ask. " +
                        "'It looked at you,' she says. " +
                        "'They don't usually look.'",
                20, 10, null, null, state, 12);

        Map<Choice, Integer> examineOutcomes = new LinkedHashMap<>();
        examineOutcomes.put(rewardExamineSeam, 1);
        examineOutcomes.put(rewardExaminePulls, 1);

        Choice examineStructure = new ChoiceRandom(
                "Examine the structure", 1,
                examineOutcomes,
                "The columns are wrong in ways you want to understand better. " +
                        "You move toward the river bank for a closer look. " +
                        "Essie says something behind you that might be a warning " +
                        "or might be a note she is dictating to herself. " +
                        "Possibly both.",
                state);

        // ── WATCH THE RIDGELINE ───────────────────────────────────────────────
        ChoiceReward rewardVarathComes = new ChoiceReward(
                "He came to look at you", 0, null,
                "You have been watching the ridgeline for twenty minutes " +
                        "when Varath comes over it. " +
                        "Not patrolling — descending, " +
                        "which Davin's records establish he does not do in daylight " +
                        "except in the three locations of observed agitation, " +
                        "of which this is one. " +
                        "He circles the canyon once at low altitude, " +
                        "the wingbeat cadence Davin documented as alert, " +
                        "and then he sees you. " +
                        "The circle tightens. " +
                        "He is very large at low altitude. " +
                        "The three scholars have stopped moving entirely " +
                        "with the practiced stillness of people who have been in this situation before " +
                        "and have learned that stillness is the correct response. " +
                        "You stay still. " +
                        "Varath completes one more circle and then does something " +
                        "that none of Davin's records document: " +
                        "he lands. " +
                        "Not on the canyon floor — on the ridgeline opposite, " +
                        "at the canyon's edge, close enough that the wind off his wings " +
                        "arrives at you two seconds after he folds them. " +
                        "He looks at the seam. " +
                        "He looks at the scholars. " +
                        "He looks at you. " +
                        "At the ring on your finger. " +
                        "He looks at the ring for a long time. " +
                        "Then he looks at the seam again " +
                        "and makes a sound you feel in your back teeth " +
                        "and lifts back over the ridgeline and is gone. " +
                        "Essie has filled four pages of her notebook. " +
                        "'He's never landed,' she says. " +
                        "'In any record we have. " +
                        "He has never landed near a person.' " +
                        "She looks at your ring again. " +
                        "'What is that?'",
                30, 20, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20);

        ChoiceReward rewardVarathPatrols = new ChoiceReward(
                "The patrol noted", 2, null,
                "Varath crosses the canyon twice while you watch — " +
                        "high, fast, the alert cadence Davin documented, " +
                        "not descending, not circling, passing through " +
                        "with the specific efficiency of something " +
                        "that is checking many locations in a limited time. " +
                        "On his second pass he tilts slightly — " +
                        "not a banking turn, something else, " +
                        "a fractional reorientation toward the canyon floor " +
                        "that lasts less than a second " +
                        "and in which you are reasonably certain " +
                        "he has registered your presence, assessed it, " +
                        "and filed it somewhere in whatever passes for memory " +
                        "in a creature that has been flying this ridge " +
                        "for longer than your civilisation has been writing things down. " +
                        "Then he is over the far ridgeline and gone. " +
                        "Essie has written two pages. " +
                        "'He's moving faster than usual,' she says. " +
                        "'He's covering more ground per hour than any recorded observation. " +
                        "Something is making him hurry.'",
                20, 10, null, null, state, 14);

        Map<Choice, Integer> watchOutcomes = new LinkedHashMap<>();
        watchOutcomes.put(rewardVarathComes, 1);
        watchOutcomes.put(rewardVarathPatrols, 2);

        Choice watchRidgeline = new ChoiceRandom(
                "Watch the ridgeline for Varath", 1,
                watchOutcomes,
                "If Varath is agitated about this canyon " +
                        "he will come back to it. " +
                        "You find a position with clear sightlines to the ridgeline above " +
                        "and wait.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(approachFigures);
        subchoices.add(examineStructure);
        subchoices.add(watchRidgeline);

        Choice root = new Choice("What Moves in the Dark", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 10, "", root);
    }

    public Encounter TheBreachingPoint() {

        String encounterDescription = "Essie's second location is a day north — " +
                "a collapsed monastery on a shelf of rock " +
                "that someone chose for the view and the defensibility " +
                "and got neither when the mountain disagreed with the foundations. " +
                "The collapse is old but the activity around it is not. " +
                "Fresh tracks in the snow, multiple sets, " +
                "moving with purpose toward the ruins rather than away from them. " +
                "Inside the collapsed nave, where the roof has become the floor " +
                "and the floor has become somewhere else, " +
                "the same distorted quality of light as the canyon, " +
                "but worse here — concentrated, " +
                "the air thick with it the way air gets thick before a storm " +
                "except the pressure is coming from the wrong direction. " +
                "The seam here is not in water. " +
                "It is in the altar stone, " +
                "a crack running its full length that pulses " +
                "with something that is almost light " +
                "the way something almost dead is almost alive. " +
                "Around the altar, working with the focused efficiency " +
                "of people on a schedule, " +
                "are six cultists and two skeletal forms " +
                "that are not moving the way things move " +
                "when they are moved by muscle and bone. " +
                "They have not seen you yet. " +
                "The altar crack widens slightly as you watch. " +
                "Then widens again.";

        // ── HIT THEM FAST ─────────────────────────────────────────────────────
        ChoiceReward rewardHitFast = new ChoiceReward(
                "Ritual interrupted", 0, null,
                "Fast enough that two of them don't have time to turn around. " +
                        "The skeletons are the priority and you make them the priority. " +
                        "The cultists scatter when the skeletons fall — " +
                        "most of them, anyway. " +
                        "The two who don't scatter are the two who matter. " +
                        "When it is over the altar crack has stopped widening. " +
                        "It has not closed. " +
                        "But it has stopped. " +
                        "In the snow outside, arriving at speed from the northeast, " +
                        "Varath clears the ridgeline and circles once and sees " +
                        "that the situation has been handled " +
                        "and climbs back without landing. " +
                        "Almost without landing. " +
                        "He drops low enough that you could have touched him " +
                        "if you'd had a ladder " +
                        "and something falls from his foreleg into the snow beside you. " +
                        "A scale, bronze, the size of your palm, " +
                        "warm even in the mountain air. " +
                        "Deliberately dropped. " +
                        "Essie, who arrived twelve minutes after the fight ended, " +
                        "stares at it for a long time. " +
                        "'In forty years of records,' she says, " +
                        "'he has never given anything to anyone.'",
                55, 35, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 22);

        List<Creature> monstersHitFast = new ArrayList<>();
        monstersHitFast.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersHitFast.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersHitFast.addAll(MonsterGenerator.ZOMBIE.getMonster(2));

        Choice hitFastFight = new ChoiceFight(
                "Strike before they know you are there", 2, null,
                "You have surprise and you use it immediately. " +
                        "No discussion, no assessment, no hesitation. " +
                        "The altar crack just widened twice.",
                3, monstersHitFast, adventureService, rewardHitFast, state);

        List<Choice> hitFastSubchoices = new ArrayList<>();
        hitFastSubchoices.add(hitFastFight);

        Choice hitThemFast = new Choice(
                "Hit them fast", 1,
                hitFastSubchoices,
                "Whatever they are doing to the altar they are doing quickly. " +
                        "You do not have time to be careful.",
                state);

        // ── ASSESS FIRST ──────────────────────────────────────────────────────
        ChoiceReward rewardAssessGood = new ChoiceReward(
                "Better footing, harder fight", 0, null,
                "Three minutes of watching tells you where the dangerous ones are " +
                        "and what the skeletons are guarding " +
                        "and which cultists have weapons and which are just present. " +
                        "You go in with that information and it helps. " +
                        "It does not help as much as you hoped " +
                        "because in the three minutes of watching " +
                        "the altar crack widened four more times " +
                        "and whatever is on the other side of it " +
                        "is considerably more present in the room by the time you engage. " +
                        "The fight is harder than the fast approach would have been " +
                        "but you are standing at the end of it " +
                        "and the crack has stopped moving " +
                        "and that is the correct outcome. " +
                        "Essie finds you in the ruins afterward. " +
                        "She looks at the altar and writes three pages without speaking.",
                40, 25, List.of(itemGenerator.generatePotionItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 18);

        ChoiceReward rewardAssessBad = new ChoiceReward(
                "They spotted you watching", 0, null,
                "One of them turns at the wrong moment " +
                        "and the shout goes up before you are ready. " +
                        "You lose the surprise and gain a fight " +
                        "on their terms in a room where the air " +
                        "is getting thicker by the minute. " +
                        "You win it. Not elegantly. " +
                        "The crack in the altar is narrower when you finish " +
                        "than when you started, which you choose to interpret as progress.",
                30, 15, List.of(itemGenerator.generatePotionItem()), null, state, 14);

        List<Creature> monstersAssess = new ArrayList<>();
        monstersAssess.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersAssess.addAll(MonsterGenerator.DARK_MAGE.getMonster(1));
        monstersAssess.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersAssess.addAll(MonsterGenerator.ZOMBIE.getMonster(2));

        Choice assessFight = new ChoiceFight(
                "Go in with what you know", 1, null,
                "Three minutes of watching, then you move. " +
                        "The crack widens twice more while you wait. " +
                        "You stop waiting.",
                1, monstersAssess, adventureService, rewardAssessGood, state);

        Choice assessFightBad = new ChoiceFight(
                "Caught watching", 0, null,
                "One of them turns. The shout goes up. " +
                        "You go in without the advantage you were building.",
                0, monstersAssess, adventureService, rewardAssessBad, state);

        Map<Choice, Integer> assessOutcomes = new LinkedHashMap<>();
        assessOutcomes.put(assessFight, 2);
        assessOutcomes.put(assessFightBad, 1);

        Choice assessFirst = new ChoiceRandom(
                "Assess before engaging", 1,
                assessOutcomes,
                "Fast is good. Informed is better. " +
                        "You watch for three minutes and work out the room.",
                state);

        // ── COLLAPSE THE ENTRANCE ─────────────────────────────────────────────
        ChoiceReward rewardCollapseSuccess = new ChoiceReward(
                "Contained", 0, null,
                "The keystone you identified takes three strikes " +
                        "and brings down enough of the remaining arch " +
                        "to seal the nave entrance completely. " +
                        "From inside: shouting, then the sounds of the fight you " +
                        "would have been in, happening to someone else, " +
                        "which is a strange thing to listen to. " +
                        "Then the sounds of something else entirely, " +
                        "something that does not shout, " +
                        "that comes through the stone itself as vibration " +
                        "rather than sound, " +
                        "and then silence. " +
                        "The crack in the altar, visible through a gap in the rubble, " +
                        "has closed. Fully closed. " +
                        "You don't know exactly what happened in there. " +
                        "You make a professional decision not to find out. " +
                        "Essie, when she arrives, spends forty minutes " +
                        "trying to get you to go in through the gap. " +
                        "You decline. " +
                        "She writes six pages about the outside of the rubble instead, " +
                        "with the focused energy of someone redirecting frustration.",
                45, 30, null,
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        ChoiceReward rewardCollapseFail = new ChoiceReward(
                "The wrong stone", 0, null,
                "The wrong section comes down " +
                        "and instead of sealing the entrance " +
                        "you have opened a second one " +
                        "and the cultists know exactly where you are now. " +
                        "You fight them in the open, in the snow, " +
                        "which is worse for everyone " +
                        "but slightly less worse for you " +
                        "than it is for them. " +
                        "The altar crack closes on its own " +
                        "sometime during the fight, " +
                        "which you notice afterward " +
                        "and cannot explain.",
                30, 15, List.of(itemGenerator.generatePotionItem()), null, state, 12);

        List<Creature> monstersCollapse = new ArrayList<>();
        monstersCollapse.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersCollapse.addAll(MonsterGenerator.BANDIT.getMonster(3));
        monstersCollapse.add(MonsterGenerator.DARK_MAGE.getMonster());

        Choice collapseFight = new ChoiceFight(
                "Wrong stone — they found you", 0, null,
                "The wrong section gives way " +
                        "and the cultists come through the new gap " +
                        "before the dust settles.",
                0, monstersCollapse, adventureService, rewardCollapseFail, state);

        Map<Choice, Integer> collapseOutcomes = new LinkedHashMap<>();
        collapseOutcomes.put(rewardCollapseSuccess, 1);
        collapseOutcomes.put(collapseFight, 2);

        Choice collapseEntrance = new ChoiceRandom(
                "Collapse the entrance", 1,
                collapseOutcomes,
                "The monastery is already mostly collapsed. " +
                        "The nave entrance is held up by one questionable arch. " +
                        "You find the keystone and consider the odds.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(hitThemFast);
        subchoices.add(assessFirst);
        subchoices.add(collapseEntrance);

        Choice root = new Choice("The Breaching Point", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 15, "", root);
    }

    public Encounter VarathTheAncient() {

        String encounterDescription = "The third location in Davin's records is the highest — " +
                "a peak that does not have a name in any map you have found " +
                "because the people who might have named it " +
                "did not go there and had the sense not to. " +
                "The path up is not a path. " +
                "It is a series of decisions, each one worse than the last, " +
                "about which piece of near-vertical rock to trust with your weight. " +
                "You make it to the summit in half a day " +
                "and find that the summit is not a summit " +
                "but a caldera, long cold, " +
                "a bowl of black rock two hundred feet across " +
                "with the specific stillness of a place " +
                "where something significant has been decided before " +
                "and is about to be decided again. " +
                "At the centre of the caldera the seam is not a crack in stone " +
                "or a shimmer between columns. " +
                "It is a door. " +
                "Vertical, freestanding, made of the same not-stone as the canyon columns, " +
                "twelve feet tall and currently open " +
                "in the sense that what should be the other side of it " +
                "is not the caldera continuing. " +
                "Through it: a colour that has no name and a pressure " +
                "that arrives at your eyes before your brain has time to object. " +
                "Varath is already here. " +
                "He is not patrolling. He is not circling. " +
                "He is standing between you and the door " +
                "with the stillness of something that has made a decision " +
                "and is waiting for the last piece of it to arrive. " +
                "He looks at you. " +
                "At the ring. " +
                "At the scale you carry that he dropped into the snow two days ago. " +
                "When he speaks it is not a sound that was designed " +
                "for the equipment you are using to hear it. " +
                "It arrives as meaning rather than language. " +
                "'You found the seams,' he says, or means, or conveys. " +
                "'You stopped two of them. " +
                "I could not stop the third alone. " +
                "I have been alone here for a very long time. " +
                "The ring means you were sent.' " +
                "A pause in which geological time is implied. " +
                "'I did not expect them to send anyone. " +
                "I had stopped expecting. " +
                "You should know that what comes through that door " +
                "cannot be killed in the way you are accustomed to killing things. " +
                "It can be pushed back. " +
                "I can close the door. " +
                "But I cannot do both at once." +
                "I need the door held while I close it. " +
                "That is what the ring was made for.' " +
                "He looks at the door. Something on the other side of it " +
                "becomes aware of the conversation and begins to press. " +
                "'It knows we are here,' Varath says. " +
                "'It is coming now. " +
                "Tell me what you choose.'";

        // ── HOLD THE DOOR ─────────────────────────────────────────────────────
        ChoiceReward rewardHoldDoor = new ChoiceReward(
                "The door closed", 0, null,
                "You take the ring from your finger and hold it toward the door " +
                        "the way you held the fourth shard toward the plinth in the chamber under the city, " +
                        "trusting that something made for a purpose knows its purpose " +
                        "better than you know it. " +
                        "The ring knows. " +
                        "What comes through the door is not one thing " +
                        "but a pressure that takes shapes at the boundary — " +
                        "the shapes of things that have been pressing against the seam " +
                        "from the other side for six weeks " +
                        "and have had time to learn what the boundary expects to see. " +
                        "You fight the shapes. " +
                        "Behind you Varath works at the door with his whole self, " +
                        "not just his body — something that has no name for what it is doing " +
                        "but that makes the caldera rock hum at a frequency " +
                        "you feel in your back teeth and your oldest memories. " +
                        "The shapes are not solid in the way the things you have fought before are solid " +
                        "but the ring makes the difference — " +
                        "where you touch them with the hand that carries it " +
                        "they fray at the edges and lose coherence " +
                        "and what was almost a wyvern or almost a skeleton warrior " +
                        "becomes almost nothing. " +
                        "You hold the line. " +
                        "It takes longer than it should and shorter than you feared. " +
                        "The door closes. " +
                        "Not loudly — it closes the way a very old argument resolves, " +
                        "quietly, completely, " +
                        "with the specific finality of something that will not need " +
                        "to be reopened. " +
                        "The not-stone crumbles. " +
                        "The caldera is just a caldera. " +
                        "Varath folds his wings and is still for a long time. " +
                        "When he speaks again the meaning that arrives is quieter. " +
                        "'It is done,' he says. " +
                        "'I have been here two hundred and twelve years. " +
                        "I did not know it would end. " +
                        "I had stopped thinking of it as something that could end.' " +
                        "He looks at the ring on your finger, which is warm now, and still. " +
                        "'Keep it,' he says. " +
                        "'It was always meant to end with someone keeping it. " +
                        "I was just not sure anyone would come.' " +
                        "He lifts from the caldera without ceremony. " +
                        "You watch him go northeast, " +
                        "high and easy in a way you have not seen in Davin's records " +
                        "or Essie's observations, " +
                        "flying the way something flies when it has put something down " +
                        "that it has been carrying for a very long time.",
                100, 80, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 2, itemGenerator.generatePotionItem(), 3), state, 50);

        List<Creature> monstersHoldDoor = new ArrayList<>();
        monstersHoldDoor.add(MonsterGenerator.ANCIENT_DRAGON.getMonster());
        monstersHoldDoor.addAll(MonsterGenerator.WYVERN.getMonster(2));
        monstersHoldDoor.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(3));
        monstersHoldDoor.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));

        Choice holdDoorFight = new ChoiceFight(
                "Hold the line at the door", 3, null,
                "You take position between the door and the caldera " +
                        "and hold the ring toward what comes through. " +
                        "Varath moves to the door itself. " +
                        "Whatever comes through comes as shapes, " +
                        "and the shapes are things you have fought before " +
                        "but wrong, boundary-learned, almost-versions " +
                        "of what the seam has seen you face.",
                2, monstersHoldDoor, adventureService, rewardHoldDoor, state);

        List<Choice> holdSubchoices = new ArrayList<>();
        holdSubchoices.add(holdDoorFight);

        Choice holdTheDoor = new Choice(
                "Hold the door while Varath closes it", 1,
                holdSubchoices,
                "The ring was made for this. " +
                        "Varath says so and the ring, warm on your finger, " +
                        "does not disagree. " +
                        "You take your position.",
                state);

        // ── FIGHT THROUGH THE DOOR ────────────────────────────────────────────
        ChoiceReward rewardFightThrough = new ChoiceReward(
                "The other side survived", 0, null,
                "The other side of the door is a place " +
                        "where the colour has no name and the ground " +
                        "is a concept rather than a fact " +
                        "and the things that have been pressing against the seam " +
                        "are considerably more themselves here " +
                        "than they were as shapes at the boundary. " +
                        "You fight in a place where the rules " +
                        "you have been using to navigate reality " +
                        "are present but advisory. " +
                        "The ring is the difference. " +
                        "On this side of the door it does not merely help — " +
                        "it insists, it clarifies, it makes the not-solid solid enough " +
                        "for the purposes of hitting it. " +
                        "You push them back. " +
                        "All of them, whatever they are, " +
                        "back from the boundary far enough " +
                        "that when Varath closes the door from his side " +
                        "there is nothing close enough to stop it closing. " +
                        "Getting back to your side involves a moment you do not discuss afterward. " +
                        "The caldera is cold and real and extremely welcome. " +
                        "Varath looks at you with an expression that " +
                        "a face not built for expressions still somehow conveys clearly: " +
                        "he did not expect that to work. " +
                        "'Unconventional,' he says. " +
                        "'Effective. You are either very brave or very unclear " +
                        "on what was on the other side of that door.' " +
                        "A pause. " +
                        "'Both, perhaps. Both is fine.'",
                80, 60, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 2), state, 45);

        List<Creature> monstersFightThrough = new ArrayList<>();
        monstersFightThrough.add(MonsterGenerator.ANCIENT_DRAGON.getMonster());
        monstersFightThrough.addAll(MonsterGenerator.WYVERN.getMonster(2));
        monstersFightThrough.addAll(MonsterGenerator.BONE_COLOSSUS.getMonster(2));
        monstersFightThrough.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));
        monstersFightThrough.addAll(MonsterGenerator.ZOMBIE.getMonster(2));

        Choice fightThroughFight = new ChoiceFight(
                "Fight through to the other side", 3, null,
                "Varath said push back. " +
                        "You interpret this liberally. " +
                        "You go through the door.",
                0, monstersFightThrough, adventureService, rewardFightThrough, state);

        List<Choice> throughSubchoices = new ArrayList<>();
        throughSubchoices.add(fightThroughFight);

        Choice fightThrough = new Choice(
                "Go through the door", 1,
                throughSubchoices,
                "Varath said he cannot hold and close at the same time. " +
                        "You offer to hold it from the other side. " +
                        "The pause before he responds contains multitudes.",
                state);

        // ── GIVE VARATH THE RING ──────────────────────────────────────────────
        ChoiceReward rewardGiveRing = new ChoiceReward(
                "The gift understood", 0, null,
                "Varath is still for a long time after you offer it. " +
                        "Long enough that the door pulses twice " +
                        "and something on the other side makes a sound " +
                        "that arrives as pressure rather than noise. " +
                        "'It was not made for me,' he says. " +
                        "'It was made for a reader of the old tongue " +
                        "who could stand at a boundary and hold it. " +
                        "I am not those things.' " +
                        "Another pause. " +
                        "The door pulses again. " +
                        "'But I have been here two hundred and twelve years,' he says, " +
                        "'and I know this boundary better than the ring does. " +
                        "Perhaps that is sufficient.' " +
                        "He takes it. Not with his foot — " +
                        "he lowers his head and you place it between two scales " +
                        "just behind his eye where it sits and then " +
                        "where it does not sit because it is simply part of him, " +
                        "absorbed, integrated, accepted by something that has been " +
                        "waiting long enough to have opinions about what it needs. " +
                        "He turns to the door. " +
                        "What happens next is between Varath and the door " +
                        "and you are not equipped to follow all of it " +
                        "but the shapes that come through are fewer " +
                        "and slower and less coherent " +
                        "and you fight what reaches you " +
                        "while something vast and bronze and two centuries patient " +
                        "does what it was always going to do, " +
                        "better now, finally, with the last piece of what it needed. " +
                        "The door closes. " +
                        "Varath stands in the caldera breathing " +
                        "in a way he was not breathing before — " +
                        "slower, deeper, the breathing of something that has set something down. " +
                        "'Thank you,' he says. " +
                        "Two words that arrive as meaning " +
                        "and carry two hundred and twelve years of weight. " +
                        "'The ring is mine now. " +
                        "I will keep it better than I kept the door.' " +
                        "He looks at you steadily. " +
                        "'Come back to this mountain when you need something. " +
                        "I will be here. " +
                        "That, I can promise.'",
                90, 70, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generatePotionItem(), 3), state, 48);

        List<Creature> monstersGiveRing = new ArrayList<>();
        monstersGiveRing.add(MonsterGenerator.ANCIENT_DRAGON.getMonster());
        monstersGiveRing.addAll(MonsterGenerator.WYVERN.getMonster(2));
        monstersGiveRing.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersGiveRing.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(2));
        monstersGiveRing.add(MonsterGenerator.DARK_MAGE.getMonster());

        Choice giveRingFight = new ChoiceFight(
                "Fight what comes through", 2, null,
                "While Varath works at the door with the ring " +
                        "you fight what the door lets through in the meantime. " +
                        "Fewer than the hold branch. " +
                        "Not none.",
                1, monstersGiveRing, adventureService, rewardGiveRing, state);

        List<Choice> ringSubchoices = new ArrayList<>();
        ringSubchoices.add(giveRingFight);

        Choice giveVarathRing = new Choice(
                "Give Varath the ring", 1,
                ringSubchoices,
                "He said the ring was made for someone who could stand at a boundary. " +
                        "He has been standing at this boundary for two hundred and twelve years. " +
                        "You take it from your finger and hold it out.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(holdTheDoor);
        subchoices.add(fightThrough);
        subchoices.add(giveVarathRing);

        Choice root = new Choice("Varath the Ancient", 3, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 25, "", root);
    }

    public Encounter TheBoneColossus() {

        String encounterDescription = "The village of Crestfall has a problem — something has been pulling " +
                "the dead from the cemetery at the hill's edge, and last night it stopped " +
                "pulling the dead and started pulling the living, " +
                "and this morning a farmer found the source: a Bone Colossus, " +
                "still assembling itself in the quarry two miles north, " +
                "surrounded by the lesser dead it has been using as raw material, " +
                "not yet complete, not yet fully aware, " +
                "which is the best window anyone is going to get.";

        // ── HIT IT NOW ────────────────────────────────────────────────────────
        ChoiceReward rewardHitNow = new ChoiceReward(
                "Unfinished and unfinished", 0, null,
                "It is not complete and it fights like it knows this — " +
                        "faster than something its size should move, " +
                        "compensating for the gaps in its construction with aggression. " +
                        "You take it apart before it can finish taking itself together. " +
                        "The quarry is quiet afterward except for the wind " +
                        "and the sound of the village beginning to understand it survived.",
                55, 30, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 20);

        List<Creature> monstersHitNow = new ArrayList<>();
        monstersHitNow.add(MonsterGenerator.BONE_COLOSSUS.getMonster());
        monstersHitNow.addAll(MonsterGenerator.ZOMBIE.getMonster(3));
        monstersHitNow.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));

        Choice hitNowFight = new ChoiceFight(
                "Strike immediately", 3, null,
                "Incomplete is the best it is going to be. You go in now.",
                3, monstersHitNow, adventureService, rewardHitNow, state);

        List<Choice> hitNowSubchoices = new ArrayList<>();
        hitNowSubchoices.add(hitNowFight);

        Choice hitItNow = new Choice(
                "Hit it while it is unfinished", 1,
                hitNowSubchoices,
                "Every minute in that quarry it gets harder to kill. " +
                        "You have the window. You use it.",
                state);

        // ── COLLAPSE THE QUARRY ───────────────────────────────────────────────
        ChoiceReward rewardCollapseSuccess = new ChoiceReward(
                "Buried", 0, null,
                "The upper seam comes down exactly where you needed it to. " +
                        "The Colossus disappears under several tons of limestone " +
                        "and the lesser dead stop moving the moment it does. " +
                        "The village will have a new quarry problem and an old cemetery problem " +
                        "but it will not have a Bone Colossus problem, " +
                        "which is the one that was going to kill everyone.",
                40, 20, null,
                Map.of(itemGenerator.generateItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        ChoiceReward rewardCollapseFail = new ChoiceReward(
                "Wrong seam", 0, null,
                "The wrong section comes down and the Colossus walks out of the dust " +
                        "more complete than it was before, which was not the plan. " +
                        "You fight it in the open with no high ground and no cover " +
                        "and the distinct awareness that patience would have served you better.",
                35, 15, List.of(itemGenerator.generatePotionItem()), null, state, 12);

        List<Creature> monstersCollapse = new ArrayList<>();
        monstersCollapse.add(MonsterGenerator.BONE_COLOSSUS.getMonster());
        monstersCollapse.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(3));
        monstersCollapse.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(2));

        Choice collapseFight = new ChoiceFight(
                "Fight it in the open", 0, null,
                "The wrong section came down and now it is out in the open and angry. " +
                        "You fight it on bad ground with no advantage.",
                0, monstersCollapse, adventureService, rewardCollapseFail, state);

        Map<Choice, Integer> collapseOutcomes = new LinkedHashMap<>();
        collapseOutcomes.put(rewardCollapseSuccess, 1);
        collapseOutcomes.put(collapseFight, 2);

        Choice collapseQuarry = new ChoiceRandom(
                "Collapse the quarry walls onto it", 1,
                collapseOutcomes,
                "The quarry seams are old and badly maintained. " +
                        "The right strike in the right place brings it all down. " +
                        "Probably.",
                state);

        // ── LET IT FINISH AND FIGHT IT COMPLETE ───────────────────────────────
        ChoiceReward rewardWaitFight = new ChoiceReward(
                "Harder but possible", 0, null,
                "Complete, it is the most dangerous thing you have fought in a quarry. " +
                        "Also the only thing you have fought in a quarry. " +
                        "You use the terrain, the levels, the machinery, " +
                        "every piece of quarry infrastructure that a Bone Colossus is too large to ignore. " +
                        "When it falls the impact cracks the quarry floor " +
                        "and the lesser dead collapse with it " +
                        "and the silence that follows is the loudest thing " +
                        "you have heard all week.",
                65, 40, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 24);

        List<Creature> monstersWait = new ArrayList<>();
        monstersWait.add(MonsterGenerator.BONE_COLOSSUS.getMonster());
        monstersWait.addAll(MonsterGenerator.ZOMBIE.getMonster(3));
        monstersWait.addAll(MonsterGenerator.SKELETON_WARRIOR.getMonster(2));
        monstersWait.addAll(MonsterGenerator.SKELETON_ARCHER.getMonster(3));

        Choice waitFight = new ChoiceFight(
                "Fight the completed Colossus", 1, null,
                "Complete is harder. Complete is also cornered. " +
                        "You let it finish and then you use the quarry against it.",
                1, monstersWait, adventureService, rewardWaitFight, state);

        List<Choice> waitSubchoices = new ArrayList<>();
        waitSubchoices.add(waitFight);

        Choice waitAndFight = new Choice(
                "Let it complete and fight it properly", 1,
                waitSubchoices,
                "Incomplete things fight desperately. " +
                        "Complete things fight predictably. " +
                        "You wait, you watch, you learn its patterns, " +
                        "and then you fight it on your terms.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(hitItNow);
        subchoices.add(collapseQuarry);
        subchoices.add(waitAndFight);

        Choice root = new Choice("The Bone Colossus", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.MOUNTAINS, 15, "", root);
    }

    public Encounter TheWerewolfQuarter() {

        String encounterDescription = "Three disappearances in the tanners' quarter in five days, " +
                "all at night, all within two streets of each other, " +
                "and this morning a city watchman found claw marks " +
                "on a cobblestone wall twelve feet up " +
                "that were not there at his previous patrol. " +
                "The quarter is quiet in the way that quarters get quiet " +
                "when the people in them have started locking their doors before sunset " +
                "and not asking questions about the scratching sounds.";

        // ── PATROL THE QUARTER AT NIGHT ───────────────────────────────────────
        ChoiceReward rewardPatrolFinds = new ChoiceReward(
                "Found them", 0, null,
                "Three hours into the patrol they find you first, " +
                        "which is the nature of hunting things that hunt better than you do. " +
                        "Two of them, working together, coordinated in the way that suggests " +
                        "they have been in this city long enough to learn its rooftops. " +
                        "You fight them in the narrow street with the cobblestones " +
                        "and the locked doors and the distinct awareness " +
                        "that nobody behind those doors is coming to help.",
                60, 30, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 22);

        ChoiceReward rewardPatrolNothing = new ChoiceReward(
                "A quiet night", 2, null,
                "Nothing moves that shouldn't. " +
                        "Dawn comes and the quarter is intact " +
                        "and you have learned the rooftop layout " +
                        "and found three positions that would suit something " +
                        "that wanted to watch without being watched. " +
                        "Fresh scratches on a drainpipe. They were here. Earlier.",
                15, 10, null, null, state, 6);

        List<Creature> monstersPatrol = new ArrayList<>();
        monstersPatrol.addAll(MonsterGenerator.WEREWOLF.getMonster(2));
        monstersPatrol.addAll(MonsterGenerator.DIRE_WOLF.getMonster(2));

        Choice patrolFight = new ChoiceFight(
                "They found you first", 0, null,
                "Something drops from the rooftop ahead. " +
                        "Something else drops from behind.",
                0, monstersPatrol, adventureService, rewardPatrolFinds, state);

        Map<Choice, Integer> patrolOutcomes = new LinkedHashMap<>();
        patrolOutcomes.put(patrolFight, 2);
        patrolOutcomes.put(rewardPatrolNothing, 1);

        Choice patrolAtNight = new ChoiceRandom(
                "Patrol the quarter at night", 1,
                patrolOutcomes,
                "If it hunts at night you hunt at night. " +
                        "You split into pairs and take the streets.",
                state);

        // ── FIND THE DEN ──────────────────────────────────────────────────────
        ChoiceReward rewardDenFound = new ChoiceReward(
                "The den cleared", 0, null,
                "The tannery basement has been occupied for at least a week — " +
                        "the signs are unmistakeable to anyone who has tracked large predators. " +
                        "They are home. " +
                        "The fight is in close quarters with low ceilings " +
                        "and the distinct disadvantage of having found something " +
                        "in the place it feels safest.",
                65, 35, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 2, itemGenerator.generateNullItem(), 1), state, 26);

        List<Creature> monstersDen = new ArrayList<>();
        monstersDen.addAll(MonsterGenerator.WEREWOLF.getMonster(3));
        monstersDen.addAll(MonsterGenerator.DIRE_WOLF.getMonster(2));

        Choice denFight = new ChoiceFight(
                "Clear the den", 2, null,
                "Five of them in a basement built for barrels not battles. " +
                        "You go in anyway.",
                0, monstersDen, adventureService, rewardDenFound, state);

        ChoiceReward rewardDenNotFound = new ChoiceReward(
                "Not here", 2, null,
                "The tannery basement holds nothing but tanning equipment " +
                        "and the smell of a profession nobody chooses for the ambiance. " +
                        "Wrong building. The quarter has six tanneries " +
                        "and you have checked one.",
                10, 5, null, null, state, 4);

        Map<Choice, Integer> denOutcomes = new LinkedHashMap<>();
        denOutcomes.put(denFight, 2);
        denOutcomes.put(rewardDenNotFound, 1);

        Choice findTheDen = new ChoiceRandom(
                "Track them to their den", 1,
                denOutcomes,
                "The claw marks on the wall are highest near the old tannery on Reek Street. " +
                        "Something large has been going over that roof repeatedly.",
                state);

        // ── TALK TO THE WATCH ─────────────────────────────────────────────────
        ChoiceReward rewardWatchIntel = new ChoiceReward(
                "Better picture", 2, null,
                "The watch captain has been sitting on information " +
                        "she did not know what to do with. " +
                        "All three disappearances happened within an hour of the same bell. " +
                        "All three victims were seen earlier that evening at the Broken Wheel tavern. " +
                        "The Broken Wheel has a new barman who started six days ago " +
                        "and the captain cannot find anyone who hired him.",
                20, 10, null, null, state, 10);

        List<Choice> watchSubchoices = new ArrayList<>();
        watchSubchoices.add(rewardWatchIntel);

        Choice talkToWatch = new Choice(
                "Talk to the city watch", 1,
                List.of(rewardWatchIntel),
                "The watch has been here longer than you. " +
                        "They have seen the marks and counted the nights " +
                        "and said nothing publicly because saying something publicly " +
                        "causes a different kind of problem.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(patrolAtNight);
        subchoices.add(findTheDen);
        subchoices.add(talkToWatch);

        Choice root = new Choice("The Werewolf Quarter", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.CITY, 17, "", root);
    }

    public Encounter TheTrollsBridge() {

        String encounterDescription = "The forest road crosses a ravine on a stone bridge " +
                "that was built well enough to last centuries " +
                "and has been managed badly enough in recent weeks " +
                "that something large has taken up residence underneath it " +
                "and something small and numerous has taken up residence on top of it, " +
                "and the combination has stopped all traffic " +
                "on the only direct route through this part of the forest " +
                "for the past eleven days.";

        // ── DEAL WITH THE GOBLINS FIRST ───────────────────────────────────────
        ChoiceReward rewardGoblinsFirst = new ChoiceReward(
                "One problem at a time", 0, null,
                "The goblins scatter satisfyingly when pressed " +
                        "except for the brute and the shaman " +
                        "who have apparently decided that this bridge is worth dying for, " +
                        "which is the kind of commitment you can only respect " +
                        "right up until you don't have to anymore. " +
                        "With the bridge clear the Troll emerges " +
                        "to investigate the noise " +
                        "and finds you already waiting for it, " +
                        "which is not the ambush it was planning.",
                55, 35, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 22);

        List<Creature> monstersGoblinsFirst = new ArrayList<>();
        monstersGoblinsFirst.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monstersGoblinsFirst.add(MonsterGenerator.GOBLIN_BRUTE.getMonster());
        monstersGoblinsFirst.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());
        monstersGoblinsFirst.add(MonsterGenerator.TROLL_SMASHER.getMonster());

        Choice goblinsFirstFight = new ChoiceFight(
                "Clear the bridge then face the troll", 2, null,
                "You hit the goblins hard and fast and deal with whatever comes up from below afterward.",
                2, monstersGoblinsFirst, adventureService, rewardGoblinsFirst, state);

        List<Choice> goblinsFirstSubchoices = new ArrayList<>();
        goblinsFirstSubchoices.add(goblinsFirstFight);

        Choice dealWithGoblinsFirst = new Choice(
                "Clear the goblins first", 1,
                goblinsFirstSubchoices,
                "Six goblins on the bridge and a troll underneath it. " +
                        "You deal with what you can see before you deal with what you can't.",
                state);

        // ── DRIVE OUT THE TROLL ───────────────────────────────────────────────
        ChoiceReward rewardTrollDriven = new ChoiceReward(
                "The bridge reclaimed", 0, null,
                "The Troll comes out swinging and the goblins, " +
                        "to nobody's great surprise, immediately reconsider their position " +
                        "and most of them leave at speed in several directions. " +
                        "Two of them don't, which says something about either " +
                        "their loyalty or their intelligence, " +
                        "and you deal with those two and the Troll " +
                        "in a fight that uses the full width of the bridge " +
                        "and tests your relationship with the concept of falling.",
                60, 30, List.of(itemGenerator.generateItem()),
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 22);

        ChoiceReward rewardTrollWrong = new ChoiceReward(
                "It came out the wrong side", 0, null,
                "The Troll does not come out from under the bridge. " +
                        "It comes out onto the bridge from the far side " +
                        "where there is apparently a second access point " +
                        "that your reconnaissance did not identify, " +
                        "and now you have a troll behind you " +
                        "and six goblins in front of you " +
                        "and a bridge that seemed much wider before this started.",
                30, 15, List.of(itemGenerator.generatePotionItem()), null, state, 14);

        List<Creature> monstersTrollWrong = new ArrayList<>();
        monstersTrollWrong.add(MonsterGenerator.TROLL_SMASHER.getMonster());
        monstersTrollWrong.addAll(MonsterGenerator.GOBLIN.getMonster(3));
        monstersTrollWrong.add(MonsterGenerator.GOBLIN_BRUTE.getMonster());
        monstersTrollWrong.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());

        List<Creature> monstersTrollDriven = new ArrayList<>();
        monstersTrollDriven.add(MonsterGenerator.TROLL_SMASHER.getMonster());
        monstersTrollDriven.addAll(MonsterGenerator.GOBLIN.getMonster(2));

        Choice trollDrivenFight = new ChoiceFight(
                "Fight on the bridge", 1, null,
                "The Troll is out and the remaining goblins have chosen sides. " +
                        "You fight for the width of the bridge.",
                1, monstersTrollDriven, adventureService, rewardTrollDriven, state);

        Choice trollWrongFight = new ChoiceFight(
                "Surrounded on the bridge", 0, null,
                "The Troll came out the wrong side and you are now in the middle of everything.",
                0, monstersTrollWrong, adventureService, rewardTrollWrong, state);

        Map<Choice, Integer> trollOutcomes = new LinkedHashMap<>();
        trollOutcomes.put(trollDrivenFight, 2);
        trollOutcomes.put(trollWrongFight, 1);

        Choice driveOutTroll = new ChoiceRandom(
                "Drive the troll out first", 1,
                trollOutcomes,
                "Make enough noise under the bridge and the Troll comes out. " +
                        "Where it comes out is the variable.",
                state);

        // ── NEGOTIATE WITH THE GOBLINS ────────────────────────────────────────
        ChoiceReward rewardNegotiateWorks = new ChoiceReward(
                "Unlikely allies", 2, null,
                "The shaman — who turns out to be considerably more pragmatic " +
                        "than his face paint implies — listens to your offer " +
                        "and after a brief conference with the brute " +
                        "that involves a great deal of pointing and at least one headbutt, " +
                        "agrees that the troll is also their problem " +
                        "and has been since it arrived three weeks ago. " +
                        "The combined offensive is chaotic and loud " +
                        "and the goblins are more useful as a distraction than as fighters " +
                        "but a distraction is exactly what you needed.",
                40, 20, null,
                Map.of(itemGenerator.generatePotionItem(), 1, itemGenerator.generateNullItem(), 1), state, 16);

        List<Creature> monstersNegotiate = new ArrayList<>();
        monstersNegotiate.add(MonsterGenerator.TROLL_SMASHER.getMonster());
        monstersNegotiate.addAll(MonsterGenerator.GOBLIN.getMonster(2));

        ChoiceReward rewardNegotiateFails = new ChoiceReward(
                "Talks broke down", 0, null,
                "The shaman listens, confers, " +
                        "and throws something at you that you choose not to identify. " +
                        "Negotiation is over. " +
                        "You fight all of them, " +
                        "which was always the more likely outcome " +
                        "and at least has the virtue of simplicity.",
                35, 15, List.of(itemGenerator.generatePotionItem()), null, state, 14);

        List<Creature> monstersNegotiateFail = new ArrayList<>();
        monstersNegotiateFail.add(MonsterGenerator.TROLL_SMASHER.getMonster());
        monstersNegotiateFail.addAll(MonsterGenerator.GOBLIN.getMonster(4));
        monstersNegotiateFail.add(MonsterGenerator.GOBLIN_BRUTE.getMonster());
        monstersNegotiateFail.add(MonsterGenerator.GOBLIN_SHAMAN.getMonster());

        Choice negotiateWorksFight = new ChoiceFight(
                "Fight the troll with goblin assistance", 2, null,
                "The goblins are not disciplined. " +
                        "They are however numerous and loud and the troll hates them specifically.",
                2, monstersNegotiate, adventureService, rewardNegotiateWorks, state);

        Choice negotiateFailFight = new ChoiceFight(
                "Fight everyone", 0, null,
                "The shaman threw something. Talks are over.",
                0, monstersNegotiateFail, adventureService, rewardNegotiateFails, state);

        Map<Choice, Integer> negotiateOutcomes = new LinkedHashMap<>();
        negotiateOutcomes.put(negotiateWorksFight, 1);
        negotiateOutcomes.put(negotiateFailFight, 2);

        Choice negotiateWithGoblins = new ChoiceRandom(
                "Negotiate with the goblins", 1,
                negotiateOutcomes,
                "The goblins have been on this bridge for eleven days " +
                        "with a troll underneath it. " +
                        "They might be persuadable.",
                state);

        // ── ROOT ──────────────────────────────────────────────────────────────
        List<Choice> subchoices = new ArrayList<>();
        subchoices.add(dealWithGoblinsFirst);
        subchoices.add(driveOutTroll);
        subchoices.add(negotiateWithGoblins);

        Choice root = new Choice("The Troll's Bridge", 2, subchoices, encounterDescription, state);
        return new Encounter(Biome.FOREST, 15, "", root);
    }


}
