public class DoubleHashTable {
    private SpellSimple[] table;
    private int capacity;
    private int size;
    private int steps=0;

    public DoubleHashTable(int capacity) {
        if (capacity < 3) {
            throw new IllegalArgumentException("Table capacity must be at least 3.");
        }
        this.capacity = capacity;
        this.table = new SpellSimple[capacity];
        this.size = 0;
        this.steps = 0;
    }

    public boolean put(SpellSimple spell) {
        
        if (this.size == this.capacity) {
            return false;
        }// check that we have a place in our spellbook, if not return false
        int h1 = hash1(spell.getName());
        int h2 = hash2(spell.getName());
        // calculate hash values for the spell name
        int index =0; // index to insert the spell, calculated using double hashing
        for (int i=0; i<this.capacity; i++) {
            index = (h1 + i*h2) % this.capacity;
            if (this.table[index]== null){
                this.table[index] = spell;
                this.size++;
                this.steps =i; 
                return true;
            }
        }
        
        return false;
    }

    public String getCastWords(String name) {
        int h1 = hash1(name);
        int h2 = hash2(name);
        // calculate hash values for the spell name
        int index =0;
        for (int i=0; i<this.capacity; i++){
            index = (h1 + i*h2)% this.capacity;
            if (this.table[index] == null) {
                this.steps = i;
                return "null";
            }
            if(this.table[index].getName().equals(name)){
                this.steps = i;
                return this.table[index].getWords();
            }

        }
        this.steps = this.capacity;
        return "null";
    }

    public int getSize() {return this.size;}

    public int getLastSteps() {return this.steps;}

    private int hash1(String name) {
        int hash_val = 0;
        for (int ch=0; ch<name.length(); ch++) {
            hash_val += name.charAt(ch)*31;
        }
        return hash_val % capacity;
    }

    private int hash2(String name) {
        int hash_val = 0;
        for (int ch=0; ch<name.length(); ch++) {
            hash_val+= name.charAt(ch)*13;
        }
        return 1 + (hash_val % (capacity-2));
    }
}