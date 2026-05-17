package pokemon;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;

public class Pokedex implements Iterable<Pokemon>, Serializable {
    private static final long serialVersionUID = 1L;
    private HashMap<String, Pokemon> list;
    private MyForest<String> evolutionForest;

    public Pokedex() {
        this.list = new HashMap<>();
        this.evolutionForest = new MyForest<>();
    }

    public Pokedex(Pokedex other) {
        this.list = new HashMap<>();
        for (String name : other.list.keySet())
            this.list.put(name, other.list.get(name).clone());
        this.evolutionForest = new MyForest<>(other.evolutionForest);
    }

    public Pokemon getByName(String name) throws PokemonException {
        if (name == null)
            throw new PokemonException("Empty");
        Pokemon p = this.list.get(name);
        if (p == null)
            throw new PokemonException(name);
        return p;
    }

    // Adds pokemon with no evolution parent (root of a new evolution tree)
    public void addPokemon(Pokemon toAdd) throws PokemonException {
        addPokemon(toAdd, null);
    }

    // Adds pokemon under the given parent name; null parentName creates a new tree
    public void addPokemon(Pokemon toAdd, String parentName) throws PokemonException {
        if (toAdd == null)
            throw new PokemonException("Empty");
        if (this.list.containsKey(toAdd.getName()))
            throw new PokemonException(toAdd.getName());
        this.list.put(toAdd.getName(), toAdd.clone());
        if (parentName == null)
            evolutionForest.add(toAdd.getName());
        else
            evolutionForest.add(parentName, toAdd.getName());
    }

    // Returns the full evolution tree (from root) that contains the given pokemon name
    public MyTree<String> getEvolutionTreeByName(String name) {
        return evolutionForest.getTree(name);
    }

    @Override
    public Iterator<Pokemon> iterator() {
        return this.list.values().iterator();
    }
}
