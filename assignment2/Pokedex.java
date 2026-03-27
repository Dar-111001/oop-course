package pokemon;

import java.util.ArrayList;

public class Pokedex {
    private ArrayList<Pokemon> list; 
        public Pokedex(){ // empty array list init
            this.list = new ArrayList<Pokemon>(); // initialize empty list
        }

        public Pokedex(Pokedex other) {//copy constructor
            this.list = new ArrayList<Pokemon>();
            for (int i = 0; i < other.list.size(); i++)
                this.list.add(new Pokemon(other.list.get(i))); // deep copy each pokemon
        }

        public Pokemon getByName(String name) {
            if (name == null)
                return null; // skip null name
            for (int i = 0; i < this.list.size(); i++)
                if (this.list.get(i).getName().equals(name))
                    return new Pokemon(this.list.get(i)); // return a copy to protect encapsulation
            return null; // not found
        }

        public void addPokemon(Pokemon toAdd){
            if (toAdd == null)// skip null pokemon
                return; 
            if (getByName(toAdd.getName()) != null)// skip duplicate (same name already in list)
                return; 
            this.list.add(new Pokemon(toAdd)); // deep copy before adding
        }
    }



// working with array list docs 

// ArrayList<String> cars = new ArrayList<String>(); // Create an ArrayList object
//cars.get(0);  // Get the first element

/*
    cars.add("Ford");

    cars.add(0, "Mazda"); // Insert element at the beginning of the list (0)

*/