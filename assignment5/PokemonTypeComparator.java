package pokemon;

import java.util.Comparator;

public class PokemonTypeComparator implements Comparator<Pokemon> {

    @Override
    public int compare(Pokemon p1, Pokemon p2) { // comparing by type delegating to type class
        return p1.getType().compareTo(p2.getType());
    }
}