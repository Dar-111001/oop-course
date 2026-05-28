import java.util.List;

public class Tester {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) { System.out.println("PASS: " + testName); passed++; }
        else           { System.out.println("FAIL: " + testName); failed++; }
    }

    //  PART 1 — DoubleHashTable  (14 checks)    

    private static void testBasicPutAndGet() {
        System.out.println("\n--- Basic Put & Get ---");
        DoubleHashTable t = new DoubleHashTable(7);
        check("put returns true", t.put(new SpellSimple("Lumos","Let there be light")));
        check("getCastWords returns correct words", t.getCastWords("Lumos").equals("Let there be light"));
    }

    private static void testSizeTracking() {
        System.out.println("\n--- Size Tracking ---");
        DoubleHashTable t = new DoubleHashTable(7);
        check("size is 0 on empty", t.getSize() == 0);
        t.put(new SpellSimple("A","a")); t.put(new SpellSimple("B","b"));
        check("size increments correctly", t.getSize() == 2);
    }

    private static void testTableFull() {
        System.out.println("\n--- Table Full ---");
        DoubleHashTable t = new DoubleHashTable(3);
        t.put(new SpellSimple("X","x")); t.put(new SpellSimple("Y","y")); t.put(new SpellSimple("Z","z"));
        check("put returns false when full",   !t.put(new SpellSimple("W","w")));
        check("size unchanged after overflow", t.getSize() == 3);
    }

    private static void testSearchNotFound() {
        System.out.println("\n--- Search Not Found ---");
        DoubleHashTable t = new DoubleHashTable(7);
        t.put(new SpellSimple("Existing","words"));
        check("missing spell returns \"null\"", t.getCastWords("Ghost").equals("null"));
    }

    private static void testCollisionHandling() {
        System.out.println("\n--- Collision Handling ---");
        DoubleHashTable t = new DoubleHashTable(7);
        // "ab" and "ba" share the same char sum → same hash1
        t.put(new SpellSimple("ab","ab words")); t.put(new SpellSimple("ba","ba words"));
        check("first colliding spell retrieved",  t.getCastWords("ab").equals("ab words"));
        check("second colliding spell retrieved", t.getCastWords("ba").equals("ba words"));
    }

    private static void testStepsTracking() {
        System.out.println("\n--- Steps Tracking ---");
        DoubleHashTable t = new DoubleHashTable(7);
        t.put(new SpellSimple("Fireball","fire")); t.getCastWords("Fireball");
        check("direct-hit getCastWords takes 0 steps", t.getLastSteps() == 0);
    }

    private static void testFullTableRetrieval() {
        System.out.println("\n--- Full Table Retrieval ---");
        DoubleHashTable t = new DoubleHashTable(7);
        String[][] sp = {{"Accio","s1"},{"Alohomora","s2"},{"Expelliarmus","s3"},
                         {"Immobulus","s4"},{"Nox","s5"},{"Obliviate","s6"},{"Reducio","s7"}};
        for (String[] s : sp) t.put(new SpellSimple(s[0],s[1]));
        boolean ok = true;
        for (String[] s : sp) ok &= t.getCastWords(s[0]).equals(s[1]);
        check("all 7 spells retrievable from full table", ok);
    }

    private static void testDuplicateName() {
        System.out.println("\n--- Duplicate Name ---");
        DoubleHashTable t = new DoubleHashTable(7);
        t.put(new SpellSimple("Magic","first")); t.put(new SpellSimple("Magic","second"));
        check("first-inserted duplicate is returned on lookup", t.getCastWords("Magic").equals("first"));
    }

    private static void testSpellSimpleGetters() {
        System.out.println("\n--- SpellSimple Getters ---");
        SpellSimple s = new SpellSimple("TestSpell","cast words");
        check("getName and getWords correct",
              s.getName().equals("TestSpell") && s.getWords().equals("cast words"));
    }

    private static void testMinimumTableSize() {
        System.out.println("\n--- Minimum Table Size ---");
        boolean threw = false;
        try { new DoubleHashTable(2); } catch (IllegalArgumentException e) { threw = true; }
        check("size < 3 throws IllegalArgumentException", threw);
    }

    //  PART 2 — AVLTree + HashAVLSpellTable  (16 checks)

    private static void testSpellGetters() {
        System.out.println("\n--- Spell Getters ---");
        Spell s = new Spell("Fireball","fire",80,"ignis");
        check("all Spell getters and toString correct",
              s.getName().equals("Fireball") && s.getCategory().equals("fire") &&
              s.getPowerLevel() == 80 && s.toString().contains("80"));
    }

    private static void testAVLBasics() {
        System.out.println("\n--- AVL Constructor, Insert & Search ---");
        AVLTree tree = new AVLTree(new Spell("A","fire",50,"w"));
        check("size=1 height=1 category=fire on construction",
              tree.getSize()==1 && tree.getTreeHeight()==1 && tree.getCategory().equals("fire"));
        tree.insert(new Spell("B","fire",30,"w")); tree.insert(new Spell("C","fire",70,"w"));
        check("search finds inserted spell",    tree.search("B",30) != null);
        check("search returns null on miss",    tree.search("X",99) == null);
    }

    private static void testAVLBalance() {
        System.out.println("\n--- AVL Balance & Rotations ---");
        int[][] seqs = {{10,20,30},{30,20,10},{30,10,20},{10,30,20}};
        boolean allOk = true;
        for (int[] seq : seqs) {
            AVLTree t = new AVLTree(new Spell("A","fire",seq[0],"w"));
            t.insert(new Spell("B","fire",seq[1],"w")); t.insert(new Spell("C","fire",seq[2],"w"));
            if (t.getTreeHeight() > 2) allOk = false;
        }
        check("all 4 rotation types keep 3-node tree at height ≤ 2", allOk);
        AVLTree big = new AVLTree(new Spell("S","fire",10,"w"));
        for (int i=2; i<=7; i++) big.insert(new Spell("S"+i,"fire",i*10,"w"));
        check("7 ascending nodes stay at height ≤ 3", big.getTreeHeight() <= 3);
    }

    private static void testAVLWrongCategory() {
        System.out.println("\n--- AVL Wrong Category ---");
        AVLTree tree = new AVLTree(new Spell("A","fire",10,"w"));
        boolean threw = false;
        try { tree.insert(new Spell("B","ice",20,"w")); } catch (IllegalArgumentException e) { threw = true; }
        check("inserting wrong category throws IllegalArgumentException", threw);
    }

    private static void testAVLGetTopK() {
        System.out.println("\n--- AVL getTopK ---");
        AVLTree tree = new AVLTree(new Spell("A","fire",50,"w"));
        tree.insert(new Spell("B","fire",30,"w")); tree.insert(new Spell("C","fire",70,"w"));
        tree.insert(new Spell("D","fire",10,"w")); tree.insert(new Spell("E","fire",90,"w"));
        List<Spell> top3 = tree.getTopK(3);
        check("getTopK(3) returns exactly 3", top3.size() == 3);
        check("getTopK(3) in descending order: 90,70,50",
              top3.get(0).getPowerLevel()==90 && top3.get(1).getPowerLevel()==70 && top3.get(2).getPowerLevel()==50);
        check("getTopK(k>size)=5 and getTopK(0)=empty",
              tree.getTopK(100).size()==5 && tree.getTopK(0).isEmpty());
    }

    private static void testHashTableAddAndCount() {
        System.out.println("\n--- HashAVLSpellTable Add & Count ---");
        HashAVLSpellTable table = new HashAVLSpellTable(7);
        check("empty table: total=0, category=0",
              table.getNumberOfSpells()==0 && table.getNumberOfSpells("fire")==0);
        table.addSpell(new Spell("Fireball","fire",80,"w"));
        table.addSpell(new Spell("Thunder","lightning",90,"w"));
        table.addSpell(new Spell("Bolt","lightning",70,"w"));
        check("total=3 and lightning count=2",
              table.getNumberOfSpells()==3 && table.getNumberOfSpells("lightning")==2);
    }

    private static void testHashTableSearch() {
        System.out.println("\n--- HashAVLSpellTable Search ---");
        HashAVLSpellTable table = new HashAVLSpellTable(7);
        table.addSpell(new Spell("Fireball","fire",80,"w"));
        Spell found = table.searchSpell("fire","Fireball",80);
        check("search finds correct spell", found != null && found.getName().equals("Fireball"));
        check("search miss: wrong power / wrong category / empty table all return null",
              table.searchSpell("fire","Fireball",99)==null &&
              table.searchSpell("ice","Fireball",80)==null &&
              new HashAVLSpellTable(7).searchSpell("fire","X",1)==null);
    }

    private static void testHashTableGetTopK() {
        System.out.println("\n--- HashAVLSpellTable getTopK ---");
        HashAVLSpellTable table = new HashAVLSpellTable(7);
        int[] lvl = {10,50,30,70,90};
        for (int i=0; i<5; i++) table.addSpell(new Spell("F"+i,"fire",lvl[i],"w"));
        List<Spell> top2 = table.getTopK("fire",2);
        check("getTopK(fire,2) returns 2 spells in order 90,70",
              top2.size()==2 && top2.get(0).getPowerLevel()==90 && top2.get(1).getPowerLevel()==70);
        check("getTopK missing category is empty", table.getTopK("wind",3).isEmpty());
    }

    private static void testHashTableCollision() {
        System.out.println("\n--- HashAVLSpellTable Hash Collision ---");
        // "wind" (sum=434) and "earth" (sum=532) both hash to 0 with tableSize=7
        HashAVLSpellTable table = new HashAVLSpellTable(7);
        table.addSpell(new Spell("Gust","wind",40,"w"));   table.addSpell(new Spell("Tornado","wind",80,"w"));
        table.addSpell(new Spell("Quake","earth",30,"w")); table.addSpell(new Spell("Tremor","earth",70,"w"));
        check("counts isolated per category in same bucket",
              table.getNumberOfSpells("wind")==2 && table.getNumberOfSpells("earth")==2);
        check("search and getTopK isolated per category",
              table.searchSpell("wind","Tremor",70)==null &&
              table.getTopK("wind",1).get(0).getPowerLevel()==80 &&
              table.getTopK("earth",1).get(0).getPowerLevel()==70);
    }

    // main

    public static void main(String[] args) {
        System.out.println("====== PART 1 — DoubleHashTable ======");
        testBasicPutAndGet();
        testSizeTracking();
        testTableFull();
        testSearchNotFound();
        testCollisionHandling();
        testStepsTracking();
        testFullTableRetrieval();
        testDuplicateName();
        testSpellSimpleGetters();
        testMinimumTableSize();

        System.out.println("\n====== PART 2 — AVLTree + HashAVLSpellTable ======");
        testSpellGetters();
        testAVLBasics();
        testAVLBalance();
        testAVLWrongCategory();
        testAVLGetTopK();
        testHashTableAddAndCount();
        testHashTableSearch();
        testHashTableGetTopK();
        testHashTableCollision();

        System.out.println("\n====== Results: " + passed + " passed, " + failed + " failed. ======");
    }
}
