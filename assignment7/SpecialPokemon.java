package pokemon;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class SpecialPokemon extends Pokemon {
    private static final long serialVersionUID = 1L;
    private int specialAttack;

    public SpecialPokemon(String name,Type type,int attack,int defense,int health, int specialAttack) throws PokemonException {
        
        super(name,type,attack,defense, health); //inhertance super from pokemon
        if (specialAttack >=0 ) // check that special attack isnt negative
            this.specialAttack=specialAttack; // value assignment
        else
            throw new PokemonException(specialAttack);
    }
	
    public SpecialPokemon(SpecialPokemon other){
        super(other); //using pokemons copy constructor
        if (other.getSpecialAttack() >=0 )
            this.specialAttack = other.getSpecialAttack();
    }

    public SpecialPokemon(File file) throws PokemonException { // constructor that loads specs from file 
        super("temp", new Type(null), 0, 0, 1); // placeholder — overwritten by scanner below
        try (Scanner sc = new Scanner(file)) { // inputs the file
            setName(sc.nextLine().substring("Name: ".length())); // using setters on all specs
            setType(new Type(sc.nextLine().substring("Type: ".length())));
            setAttack(Integer.parseInt(sc.nextLine().substring("Attack: ".length())));
            setDefense(Integer.parseInt(sc.nextLine().substring("Defense: ".length())));
            setHealth(Integer.parseInt(sc.nextLine().substring("Health: ".length())));
            this.specialAttack = Integer.parseInt(sc.nextLine().substring("Special Attack: ".length()));
        } catch (IOException e) {
            //throw new PokemonException(getName()); // example on how to habdke IO Exception
        }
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
        
    public void saveToFile(File file) throws PokemonException {
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.println("Name: " + getName());
            pw.println("Type: " + getType().getType());
            pw.println("Attack: " + getAttack());
            pw.println("Defense: " + getDefense());
            pw.println("Health: " + getHealth());
            pw.println("Special Attack: " + getSpecialAttack());
        } catch (IOException e) { 
            // throw new PokemonException(getName());
        }
    }
}
