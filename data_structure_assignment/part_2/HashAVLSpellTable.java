import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HashAVLSpellTable {
    private LinkedList<AVLTree> buckets[];
    private int tableSize;
    private int numSpells;

    public HashAVLSpellTable(int size) { 
        this.tableSize = size;
        this.numSpells = 0;
        this.buckets = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            this.buckets[i] = new LinkedList<AVLTree>();//creating buckets for each table size
        }
    }

    private int hash(String category) { // hash function
        int hash_val = 0;
        for (int ch=0; ch<category.length(); ch++) {
            hash_val+= category.charAt(ch);
        }
        return hash_val % this.tableSize;
    }

    public void addSpell(Spell s) { 
        int index = hash(s.getCategory());
        if (buckets[index].isEmpty()) {
            AVLTree newTree = new AVLTree(s);
            buckets[index].add(newTree);
            this.numSpells++;
        } else {
            for (AVLTree tree : buckets[index]) { // look for existing avl tree by hash value + category
                if (tree.getCategory().equals(s.getCategory())) {
                    tree.insert(s);
                    this.numSpells++;
                    return;
                }
            }
            AVLTree newTree = new AVLTree(s); // in case no tree was found for the category create new 
            buckets[index].add(newTree);//using avl insertion from avl class
            this.numSpells++;
        }

    }

    public Spell searchSpell(String category, String spellName, int powerLevel) {
        int index = hash(category);
        for (AVLTree tree : buckets[index]) {
            if (tree.getCategory().equals(category)) {
                return tree.search(spellName, powerLevel);
            }
        }
        return null;
    }

    public int getNumberOfSpells(){
        return this.numSpells;
    }

    public int getNumberOfSpells(String category){
        int index = hash(category);
        for (AVLTree tree : buckets[index]) {
            if (tree.getCategory().equals(category)) {
                return tree.getSize();
            }
        }
        return 0;
    }

    public List<Spell> getTopK(String category, int k) { // finding relevent avl and using avl gert top k 
                 int index = hash(category);
        for (AVLTree tree : buckets[index]) {
            if (tree.getCategory().equals(category)) {
                return tree.getTopK(k);
            }
        }
        return new ArrayList<>();
    }
}
