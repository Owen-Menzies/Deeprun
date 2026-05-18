package seng201.team0.models;

import seng201.team0.services.EncounterService;

import java.util.*;

public class EncounterGenerator {
    private List<Encounter> encounters;
    private Random rand;
    private EncounterService encounterService;
    private State state;
    private ItemGenerator itemGenerator;
    public EncounterGenerator(EncounterService encounterService, State state) {
        this.encounterService = encounterService;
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
                null,0,monsters,encounterService,rewardFightGoblins,state);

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
                2, monstersFight, encounterService, rewardFight, state);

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
                4, monstersNegotiate, encounterService, rewardNegotiateFail, state);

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
                0, monstersDistraction, encounterService, rewardDistractionFail, state);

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
                0, monstersSneakFail, encounterService, rewardSneakFail, state);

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
                0, monstersKick, encounterService, rewardKickDoor, state);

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
                1, monstersOwner, encounterService, rewardOwnerFound, state);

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
                0, monstersHandline, encounterService, rewardHandlineFightReward, state);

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
                1, monstersGorge, encounterService, rewardGorgeWolves, state);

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
                2, monstersBridge, encounterService, rewardBridgeFightReward, state);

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
                1, monstersWatchman, encounterService, rewardWatchmanHelps, state);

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
                0, monstersQuiet, encounterService, rewardQuietFail, state);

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
                3, monstersWall, encounterService, rewardWallSuccess, state);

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
                0, monstersGolem, encounterService, rewardVaultReward, state);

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
                1, monstersSurvivorPath, encounterService, rewardSurvivorEscort, state);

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
                0, monstersShed, encounterService, rewardShedFightReward, state);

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
                2, monstersObserve, encounterService, rewardObserveFightReward, state);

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
                0, monstersRob, encounterService, rewardRobFail, state);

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
                2, monstersTipoff, encounterService, rewardTipoffAmbush, state);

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
                1, monstersSearch, encounterService, rewardSearchFail, state);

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
                0, monstersKnows, encounterService, rewardKnowsDanger, state);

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
                0, monstersTakeGear, encounterService, rewardTakeGearFight, state);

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
                2, monstersFollow, encounterService, rewardFollowSuccess, state);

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
                0, monstersExamine, encounterService, rewardExamineFight, state);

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
                5, monstersTalk, encounterService, rewardTalkFight, state);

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
                1, monstersWell, encounterService, rewardWellSurvivor, state);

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
                0, monstersSearch, encounterService, rewardSearchSettlement, state);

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
                0, monstersFollow, encounterService, rewardFollowSource, state);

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
}
