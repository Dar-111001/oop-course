package pokemon;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MyForest<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<MyTree<T>> trees;

    public MyForest() {
        this.trees = new ArrayList<>();
    }

    // Copy constructor — deep copies every tree in the forest
    public MyForest(MyForest<T> other) {
        this.trees = new ArrayList<>();
        for (MyTree<T> tree : other.trees)
            this.trees.add(new MyTree<>(tree));
    }

    // Adds element as the root of a new tree; returns false if element already exists
    public boolean add(T element) {
        if (exists(element)) return false;
        trees.add(new MyTree<>(element));
        return true;
    }

    // Adds element as a child of parent; returns false if duplicate or parent not found
    public boolean add(T parent, T element) {
        if (exists(element)) return false;
        for (MyTree<T> tree : trees)
            if (tree.add(parent, element)) return true;
        return false;
    }

    // Removes element and its entire subtree; removes the whole tree if element is a root
    public boolean remove(T element) {
        for (int i = 0; i < trees.size(); i++) {
            if (trees.get(i).getData().equals(element)) {
                trees.remove(i);
                return true;
            }
        }
        for (MyTree<T> tree : trees) {
            if (tree.exists(element))
                return tree.remove(element);
        }
        return false;
    }

    // Returns true if one element is the direct parent of the other
    public boolean areRelated(T element1, T element2) {
        for (MyTree<T> tree : trees)
            if (tree.areRelated(element1, element2)) return true;
        return false;
    }

    // Returns true if the element exists anywhere in the forest
    public boolean exists(T element) {
        for (MyTree<T> tree : trees)
            if (tree.exists(element)) return true;
        return false;
    }

    // Returns the root tree (not a subtree) containing the element, or null if not found
    public MyTree<T> getTree(T element) {
        for (MyTree<T> tree : trees)
            if (tree.exists(element)) return tree;
        return null;
    }
}
