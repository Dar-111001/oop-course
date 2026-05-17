package pokemon;

import java.util.Comparator;

public class PokemonCalcAttackComparator implements Comparator<Pokemon> {

    @Override
    public int compare(Pokemon p1, Pokemon p2) {
        return Integer.compare(p1.calcAttack(), p2.calcAttack());
    }
}
