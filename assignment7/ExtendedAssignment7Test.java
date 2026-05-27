package pokemon;

import org.junit.Assert;
import org.junit.Test;

import java.io.*;

import static org.junit.Assert.*;

public class ExtendedAssignment7Test {

    // -------------------------------------------------------------------------
    // MyForest — add
    // -------------------------------------------------------------------------

    @Test
    public void add_duplicateRoot_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        assertTrue(forest.add("Pikachu"));
        assertFalse("Adding the same root twice must return false", forest.add("Pikachu"));
    }

    @Test
    public void add_duplicateChild_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Pikachu");
        forest.add("Pikachu", "Raichu");
        assertFalse("Adding an already-existing element as child must return false",
                forest.add("Pikachu", "Raichu"));
    }

    @Test
    public void add_duplicateAcrossTrees_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Bulbasaur");
        forest.add("Charmander");
        assertFalse("Same value cannot exist in two different trees",
                forest.add("Bulbasaur", "Charmander"));
    }

    @Test
    public void add_parentNotFound_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Pikachu");
        assertFalse("Adding child whose parent doesn't exist must return false",
                forest.add("Ghost", "Raichu"));
    }

    @Test
    public void add_childGoesToCorrectTree() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Bulbasaur");
        forest.add("Charmander");
        assertTrue(forest.add("Charmander", "Charmeleon"));
        assertTrue("Charmeleon should be findable after add", forest.exists("Charmeleon"));
        assertEquals("Charmeleon's tree root should be Charmander",
                "Charmander", forest.getTree("Charmeleon").getData());
    }

    // -------------------------------------------------------------------------
    // MyForest — remove
    // -------------------------------------------------------------------------

    @Test
    public void remove_root_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Bulbasaur");
        assertTrue("Removing an existing root must return true", forest.remove("Bulbasaur"));
    }

    @Test
    public void remove_nonExistent_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        assertFalse("Removing a non-existent element must return false", forest.remove("Ghost"));
    }

    @Test
    public void remove_root_treeDisappears() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Bulbasaur");
        forest.add("Bulbasaur", "Ivysaur");
        forest.remove("Bulbasaur");
        assertFalse(forest.exists("Bulbasaur"));
        assertFalse("Children of a removed root are also gone", forest.exists("Ivysaur"));
    }

    @Test
    public void remove_midNode_subtreeAlsoGone() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Charmander");
        forest.add("Charmander", "Charmeleon");
        forest.add("Charmeleon", "Charizard");
        assertTrue(forest.remove("Charmeleon"));
        assertTrue("Root should still exist", forest.exists("Charmander"));
        assertFalse("Removed node should be gone", forest.exists("Charmeleon"));
        assertFalse("Grandchild under removed node should also be gone", forest.exists("Charizard"));
    }

    @Test
    public void remove_leaf_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Squirtle");
        forest.add("Squirtle", "Wartortle");
        assertTrue(forest.remove("Wartortle"));
        assertTrue("Parent should still exist after removing leaf", forest.exists("Squirtle"));
        assertFalse("Removed leaf should be gone", forest.exists("Wartortle"));
    }

    // -------------------------------------------------------------------------
    // MyForest — exists
    // -------------------------------------------------------------------------

    @Test
    public void exists_presentElement_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Eevee");
        assertTrue(forest.exists("Eevee"));
    }

    @Test
    public void exists_missingElement_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Eevee");
        assertFalse(forest.exists("Vaporeon"));
    }

    @Test
    public void exists_childElement_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Eevee");
        forest.add("Eevee", "Vaporeon");
        assertTrue(forest.exists("Vaporeon"));
    }

    // -------------------------------------------------------------------------
    // MyForest — areRelated
    // -------------------------------------------------------------------------

    @Test
    public void areRelated_directParentChild_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Charmander");
        forest.add("Charmander", "Charmeleon");
        assertTrue("Direct parent-child should be related",
                forest.areRelated("Charmander", "Charmeleon"));
    }

    @Test
    public void areRelated_reversed_returnsTrue() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Charmander");
        forest.add("Charmander", "Charmeleon");
        assertTrue("areRelated must work both ways",
                forest.areRelated("Charmeleon", "Charmander"));
    }

    @Test
    public void areRelated_grandparentGrandchild_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Charmander");
        forest.add("Charmander", "Charmeleon");
        forest.add("Charmeleon", "Charizard");
        assertFalse("Grandparent and grandchild are NOT direct relatives",
                forest.areRelated("Charmander", "Charizard"));
    }

    @Test
    public void areRelated_differentTrees_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Pikachu");
        forest.add("Bulbasaur");
        assertFalse("Elements in different trees are not related",
                forest.areRelated("Pikachu", "Bulbasaur"));
    }

    @Test
    public void areRelated_nonExistentElement_returnsFalse() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Pikachu");
        assertFalse(forest.areRelated("Pikachu", "Ghost"));
    }

    // -------------------------------------------------------------------------
    // MyForest — getTree
    // -------------------------------------------------------------------------

    @Test
    public void getTree_forRoot_returnsTreeWithCorrectRoot() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Eevee");
        MyTree<String> tree = forest.getTree("Eevee");
        assertNotNull(tree);
        assertEquals("Eevee", tree.getData());
    }

    @Test
    public void getTree_forChild_returnsRootTree() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Charmander");
        forest.add("Charmander", "Charmeleon");
        forest.add("Charmeleon", "Charizard");
        MyTree<String> tree = forest.getTree("Charizard");
        assertNotNull(tree);
        assertEquals("getTree for a grandchild must return the root tree",
                "Charmander", tree.getData());
    }

    @Test
    public void getTree_nonExistent_returnsNull() {
        MyForest<String> forest = new MyForest<>();
        forest.add("Eevee");
        assertNull("getTree for missing element must return null", forest.getTree("Ghost"));
    }

    // -------------------------------------------------------------------------
    // MyForest — copy constructor (deep copy)
    // -------------------------------------------------------------------------

    @Test
    public void copyConstructor_modifyingCopyDoesNotAffectOriginal() {
        MyForest<String> original = new MyForest<>();
        original.add("Pikachu");
        original.add("Pikachu", "Raichu");

        MyForest<String> copy = new MyForest<>(original);
        copy.add("Raichu", "Raichu-Alola");

        assertFalse("Original must not be affected by changes to copy",
                original.exists("Raichu-Alola"));
        assertTrue("Copy must contain the newly added element",
                copy.exists("Raichu-Alola"));
    }

    @Test
    public void copyConstructor_removingFromCopyDoesNotAffectOriginal() {
        MyForest<String> original = new MyForest<>();
        original.add("Pikachu");

        MyForest<String> copy = new MyForest<>(original);
        copy.remove("Pikachu");

        assertTrue("Original must still contain Pikachu after it was removed from the copy",
                original.exists("Pikachu"));
        assertFalse("Copy must not contain Pikachu after removal", copy.exists("Pikachu"));
    }

    // -------------------------------------------------------------------------
    // Pokedex — addPokemon with parent (evolution chain)
    // -------------------------------------------------------------------------

    @Test
    public void pokedex_addPokemonWithParent_treeRootedAtParent() throws PokemonException {
        Pokedex pokedex = new Pokedex();
        pokedex.addPokemon(new SpecialPokemon("Charmander", new Type("Fire"), 10, 10, 10, 1));
        pokedex.addPokemon(new SpecialPokemon("Charmeleon", new Type("Fire"), 20, 20, 20, 2), "Charmander");
        pokedex.addPokemon(new SpecialPokemon("Charizard", new Type("Fire"), 30, 30, 30, 3), "Charmeleon");

        MyTree<String> tree = pokedex.getEvolutionTreeByName("Charizard");
        assertNotNull(tree);
        assertEquals("Evolution tree for Charizard should be rooted at Charmander",
                "Charmander", tree.getData());
    }

    @Test
    public void pokedex_addPokemonNoParent_ownRoot() throws PokemonException {
        Pokedex pokedex = new Pokedex();
        pokedex.addPokemon(new SpecialPokemon("Mewtwo", new Type("Water"), 10, 10, 10, 1));

        MyTree<String> tree = pokedex.getEvolutionTreeByName("Mewtwo");
        assertNotNull(tree);
        assertEquals("Standalone Pokémon should be root of its own tree",
                "Mewtwo", tree.getData());
    }

    @Test
    public void pokedex_getEvolutionTreeByName_nonExistent_returnsNull() {
        Pokedex pokedex = new Pokedex();
        assertNull("getEvolutionTreeByName for an unknown name must return null",
                pokedex.getEvolutionTreeByName("MissingNo"));
    }

    // -------------------------------------------------------------------------
    // Pokedex — copy constructor preserves evolution forest
    // -------------------------------------------------------------------------

    @Test
    public void pokedex_copyConstructor_evolutionForestDeepCopied() throws PokemonException {
        Pokedex original = new Pokedex();
        original.addPokemon(new SpecialPokemon("Bulbasaur", new Type("Grass"), 10, 10, 10, 1));

        Pokedex copy = new Pokedex(original);
        assertNotNull("Copy must have the same evolution tree", copy.getEvolutionTreeByName("Bulbasaur"));
    }

    // -------------------------------------------------------------------------
    // Serialization — round-trip: write then read back
    // -------------------------------------------------------------------------

    @Test
    public void pokedex_serializeDeserialize_pokemonSurvives() throws PokemonException {
        Pokedex original = new Pokedex();
        original.addPokemon(new SpecialPokemon("Mew", new Type("Water"), 10, 10, 10, 1));

        Pokedex restored = null;
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            new ObjectOutputStream(bos).writeObject(original);
            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()));
            restored = (Pokedex) ois.readObject();
        } catch (Exception e) {
            Assert.fail("Serialization round-trip failed: " + e.getMessage());
        }

        assertNotNull(restored);
        assertNotNull("Evolution tree must survive serialization",
                restored.getEvolutionTreeByName("Mew"));
        assertEquals("Mew", restored.getEvolutionTreeByName("Mew").getData());
    }

    @Test
    public void forest_serializeDeserialize_structureSurvives() {
        MyForest<String> original = new MyForest<>();
        original.add("Charmander");
        original.add("Charmander", "Charmeleon");
        original.add("Charmeleon", "Charizard");

        MyForest<String> restored = null;
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            new ObjectOutputStream(bos).writeObject(original);
            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()));
            restored = (MyForest<String>) ois.readObject();
        } catch (Exception e) {
            Assert.fail("Forest serialization failed: " + e.getMessage());
        }

        assertNotNull(restored);
        assertTrue(restored.exists("Charizard"));
        assertEquals("Charmander", restored.getTree("Charizard").getData());
    }
}
