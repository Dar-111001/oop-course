package pokemon;
import java.io.Serializable;

public class Pokemon implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name; 
    private Type type;
    private int attack; 
    private int  defense;
    private int health;

    public Pokemon() throws PokemonException {
        this("Magikarp", new Type(null), 10, 55, 20);
    }

    public Pokemon(String name, Type type, int attack, int defense, int health) throws PokemonException {
        this.setAttack(attack);
        this.setDefense(defense); // use setters and check bad types in there
        this.setHealth(health);
        if (name == null)
            throw new PokemonException("Empty"); // skip null pokemon
        this.setName(name);
        if (type == null)
            type = new Type(null); // using polymorphisem the water defined in the type builder
        this.setType(type);//assigning type
    }
    public Pokemon(Pokemon other){ // copy constructor
        this.name = other.name;
        this.setType(other.type);// we need to use setter to avoid shallow copy
        this.attack = other.attack;
        this.defense = other.defense;
        this.health = other.health;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) throws PokemonException {
        if (name == null)
            throw new PokemonException("Empty"); // skip null pokemon
        this.name = name;
    }

    public Type getType() {
        return this.type;
    }

    public void setType(Type type) {
        if (type == null)
            type = new Type(null); // using polymorphisem the water defined in the type builder
        this.type = new Type(type.getType()); // deep copy to protect encapsulation
    }

    public int getAttack() {
        return this.attack;
    }

    public void setAttack(int attack) throws PokemonException {
        if (attack >= 0) // ignore negative values
            this.attack = attack;
        else
            throw new PokemonException(attack);
    }

    public int getDefense() {
        return this.defense;
    }

    public void setDefense(int defense) throws PokemonException {
        if (defense >= 0) // ignore negative values
            this.defense = defense;
        else
            throw new PokemonException(defense);
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) throws PokemonException {
        if (health >= 1) // health must be at least 1
            this.health = health;
        else
            throw new PokemonException(health);
    }
    public int calcAttack(){
        return this.attack;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == this.getClass()) {
            Pokemon other = (Pokemon) obj;
            return this.getName().equals(other.getName()) && this.getType().getType().equals(other.getType().getType()) && this.getAttack() == other.getAttack() && this.getDefense() == other.getDefense() && this.getHealth() == other.getHealth();
        }
        else
            return false;
    }
    @Override
    public Pokemon clone() {
        return new Pokemon(this);
    }
}