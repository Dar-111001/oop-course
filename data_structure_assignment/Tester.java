public class Tester {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

// test reaching max hash table size 
// test searching for a spell that does not exist in the table
//test creating table smaller then 3 
// test creating table with negative size
// test two spells with the same hash value 

    private static void testBasicPutAndGet() {
        System.out.println("\n--- Basic Put & Get ---");
        DoubleHashTable table = new DoubleHashTable(7);

        SpellSimple s1 = new SpellSimple("Abracadabra", "Avada Kedavra");
        SpellSimple s2 = new SpellSimple("Expecto", "I summon a patronus");
        SpellSimple s3 = new SpellSimple("Lumos", "Let there be light");

        check("put returns true on first insert",  table.put(s1));
        check("put returns true on second insert", table.put(s2));
        check("put returns true on third insert",  table.put(s3));

        check("getCastWords returns correct words for s1",
              table.getCastWords("Abracadabra").equals("Avada Kedavra"));
        check("getCastWords returns correct words for s2",
              table.getCastWords("Expecto").equals("I summon a patronus"));
        check("getCastWords returns correct words for s3",
              table.getCastWords("Lumos").equals("Let there be light"));
    }


    //  2. Size tracking

    private static void testSizeTracking() {
        System.out.println("\n--- Size Tracking ---");
        DoubleHashTable table = new DoubleHashTable(7);

        check("size is 0 on empty table", table.getSize() == 0);
        table.put(new SpellSimple("A", "alpha"));
        check("size is 1 after one insert", table.getSize() == 1);
        table.put(new SpellSimple("B", "beta"));
        check("size is 2 after two inserts", table.getSize() == 2);
        table.put(new SpellSimple("C", "gamma"));
        check("size is 3 after three inserts", table.getSize() == 3);
    }

 
    //  3. Reaching max capacity (table full → put returns false)

    private static void testReachingMaxSize() {
        System.out.println("\n--- Reaching Max Hash Table Size ---");
        DoubleHashTable table = new DoubleHashTable(5);

        // capacity = 5; insert 5 distinct spells
        String[] names = {"S1","S2","S3","S4","S5"};
        for (int i = 0; i < names.length; i++) {
            boolean result = table.put(new SpellSimple(names[i], "words" + i));
            check("insert #" + (i+1) + " succeeds", result);
        }
        check("size equals capacity after filling", table.getSize() == 5);

        // next insert must be rejected
        boolean overflow = table.put(new SpellSimple("S6", "extra"));
        check("put returns false when table is full", !overflow);
        check("size stays at capacity after failed insert", table.getSize() == 5);
    }

    
    //  4. Searching for a spell that does not exist
    private static void testSearchNotFound() {
        System.out.println("\n--- Search for Non-Existent Spell ---");
        DoubleHashTable table = new DoubleHashTable(7);
        table.put(new SpellSimple("Existing", "some words"));

        check("getCastWords returns \"null\" for missing spell",
              table.getCastWords("Ghost").equals("null"));
        check("getCastWords returns \"null\" on completely empty table",
              new DoubleHashTable(7).getCastWords("anything").equals("null"));
    }

    
    //  5. Two spells with the same primary hash (collision)
    //     "ab" and "ba" produce the same hash1 value because hash1 sums
    //     char codes — order doesn't matter.
    
    private static void testCollisionHandling() {
        System.out.println("\n--- Collision Handling (same hash1) ---");
        DoubleHashTable table = new DoubleHashTable(7);

        // "ab" and "ba" have the same character multiset → same hash1
        SpellSimple spell1 = new SpellSimple("ab", "spell ab words");
        SpellSimple spell2 = new SpellSimple("ba", "spell ba words");

        check("first colliding spell inserts",  table.put(spell1));
        check("second colliding spell inserts", table.put(spell2));

        check("first colliding spell retrieves correctly",
              table.getCastWords("ab").equals("spell ab words"));
        check("second colliding spell retrieves correctly",
              table.getCastWords("ba").equals("spell ba words"));
        check("size is 2 after two colliding inserts", table.getSize() == 2);
    }

    //  6. getLastSteps() — steps on first probe must be 0
    
    private static void testStepsTracking() {
        System.out.println("\n--- Last Steps Tracking ---");
        DoubleHashTable table = new DoubleHashTable(7);

        table.put(new SpellSimple("Fireball", "fire words"));
        // inserting into an empty slot: loop runs i=0 → steps should be 0
        check("steps after non-colliding put is 0", table.getLastSteps() == 0);

        // successful retrieval at first probe → steps should be 0
        table.getCastWords("Fireball");
        check("steps after direct-hit getCastWords is 0", table.getLastSteps() == 0);

        // searching for missing spell: steps should be >= 0
        table.getCastWords("Missing");
        check("steps after missing-spell search is non-negative", table.getLastSteps() >= 0);
    }

    
    //  7. Fill table completely then verify every spell is retrievable
    private static void testFullTableRetrieval() {
        System.out.println("\n--- Full Table Retrieval ---");
        DoubleHashTable table = new DoubleHashTable(7);

        String[][] spells = {
            {"Accio",        "summoning charm"},
            {"Alohomora",    "opens locks"},
            {"Expelliarmus", "disarms opponent"},
            {"Immobulus",    "freezes target"},
            {"Nox",          "extinguishes light"},
            {"Obliviate",    "erases memory"},
            {"Reducio",      "shrinks objects"}
        };

        for (String[] sp : spells) {
            table.put(new SpellSimple(sp[0], sp[1]));
        }

        for (String[] sp : spells) {
            check("full-table retrieval of \"" + sp[0] + "\"",
                  table.getCastWords(sp[0]).equals(sp[1]));
        }
    }



    
    //  8. Duplicate spell name — second put of same name should still
    //     succeed as an insertion (no de-dup logic in spec) and the first
    //     occurrence is the one found on lookup.
    //     Note: "Magic" has hash2=4 (non-zero) so double hashing advances
    //     and the second insert lands at a different slot.
    
    private static void testDuplicateName() {
        System.out.println("\n--- Duplicate Spell Name ---");
        DoubleHashTable table = new DoubleHashTable(7);

        boolean first  = table.put(new SpellSimple("Magic", "first version"));
        boolean second = table.put(new SpellSimple("Magic", "second version"));

        check("first insert of duplicate name succeeds",  first);
        check("second insert of duplicate name succeeds", second);
        // The first occurrence occupies the primary slot; lookup finds it first.
        check("getCastWords returns first inserted version for duplicate name",
              table.getCastWords("Magic").equals("first version"));
        check("size is 2 after inserting two spells with the same name",
              table.getSize() == 2);
    }

    
    //  9. SpellSimple constructor & getters
    
    private static void testSpellSimple() {
        System.out.println("\n--- SpellSimple Unit Tests ---");
        SpellSimple s = new SpellSimple("TestSpell", "cast words here");

        check("getName returns correct name",  s.getName().equals("TestSpell"));
        check("getWords returns correct words", s.getWords().equals("cast words here"));
    }

    public static void main(String[] args) {
        testBasicPutAndGet();
        testSizeTracking();
        testReachingMaxSize();
        testSearchNotFound();
        testCollisionHandling();
        testStepsTracking();
        testFullTableRetrieval();
        testMinimumTableSize();
        testDuplicateName();
        testSpellSimple();

        
        System.out.println("Results: " + passed + " passed, " + failed + " failed.");
    }
}
