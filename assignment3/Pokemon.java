package pokemon;

public class Pokemon {
    private String name; 
    private Type type;
    private int attack; 
    private int  defense;
    private int health;

    public Pokemon() {
        this("Magikarp", new Type(null), 10, 55, 20);
    }

    public Pokemon(String name, Type type, int attack, int defense, int health) {
        if (attack >=0 )
            this.setAttack(attack);// ignore negative attack
        if (defense >=0)
            this.setDefense( defense); // ignore negative defense
        if (health >=1)
            this.setHealth(health);// health must be at least 1
        if (name == null)
            name = "Pikachu"; // default name fallback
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

    public void setName(String name) {
        if (name == null)
            name = "Pikachu"; // default name fallback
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

    public void setAttack(int attack) {
        if (attack >= 0) // ignore negative values
            this.attack = attack;
    }

    public int getDefense() {
        return this.defense;
    }

    public void setDefense(int defense) {
        if (defense >= 0) // ignore negative values
            this.defense = defense;
    }

    public int getHealth() {
        return this.health;
    }

    public void setHealth(int health) {
        if (health >= 1) // health must be at least 1
            this.health = health;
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
/*
        this.name = obj.name;
        this.type = other.type;
        this.attack = other.attack;
        this.defense = other.defense;
        this.health = other.health;
public boolean equals(Point other){
 if (other !=null) {
return x==other.x && y==other.y;
 }
 return false;
}

public boolean equals(Object other) {
 return this == other;
}

if (other instanceof Point) {
return x==((Point)other).x && y==((Point)other).y;
}

*/