package pokemon;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;

public class Pokedex implements Iterable<Pokemon>, Serializable {
    private static final long serialVersionUID = 1L;
    private HashMap<String, Pokemon> list; // maps pokemon name to pokemon object

    public Pokedex() {
        this.list = new HashMap<String, Pokemon>(); // initialize empty map
    }

    public Pokedex(Pokedex other) {
        this.list = new HashMap<String, Pokemon>();
        for (String name : other.list.keySet())
            this.list.put(name, other.list.get(name).clone()); // deep copy each pokemon
    }

    public Pokemon getByName(String name) throws PokemonException {
        if (name == null)
            throw new PokemonException("Empty"); //  null name
        Pokemon p = this.list.get(name);
        if (p == null)
            throw new PokemonException(name); // not found
        return p; // return the orig not copy
    }

    public void addPokemon(Pokemon toAdd) throws PokemonException {
        if (toAdd == null)
            throw new PokemonException("Empty"); // skip null pokemon
        if (this.list.containsKey(toAdd.getName()))
            throw new PokemonException(toAdd.getName()); // skip duplicate, name is the unique id
        this.list.put(toAdd.getName(), toAdd.clone()); // store a copy to protect encapsulation
    }
    @Override
    public Iterator<Pokemon> iterator() {
        return this.list.values().iterator();
    }


 
}
// throw new UnsupportedOperationException("Not supported yet."); 
