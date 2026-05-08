package pokemon;

public class SpecialPokemon extends Pokemon {
    private int specialAttack;

    public SpecialPokemon(String name,Type type,int attack,int defense,int health, int specialAttack) {
        
        super(name,type,attack,defense, health); //inhertance super from pokemon
        if (specialAttack >=0 ) // check that special attack isnt negative
            this.specialAttack=specialAttack; // value assignment
    }
	
    public SpecialPokemon(SpecialPokemon other){
        super(other); //using pokemons copy constructor
        if (other.getSpecialAttack() >=0 )
            this.specialAttack = other.getSpecialAttack();
    }

    public int getSpecialAttack() { // getter
        return this.specialAttack;

    }
    @Override // there is a calc attack on pokemon so we add the override
    public int calcAttack(){
        return this.getAttack() * this.specialAttack;
    }
    @Override
    public boolean equals(Object obj) { // manual comparison
        if (obj instanceof SpecialPokemon) {
            SpecialPokemon other = (SpecialPokemon) obj;
            return this.getName().equals(other.getName()) && this.getType().getType().equals(other.getType().getType()) && this.getAttack() == other.getAttack() && this.getDefense() == other.getDefense() && this.getHealth() == other.getHealth() && this.specialAttack == other.getSpecialAttack();
        }
        else
            return false;
    }
    @Override
    public SpecialPokemon clone() { 
        return new SpecialPokemon(this);
    }
}
