import java.util.ArrayList;
import java.util.List;

public class AVLTree {

    private Node root;
    private int size;
    private String category;
	
	// private Node class for the AVL Tree nodes
    private class Node { 
        private Spell spell;
        private Node left;
        private Node right;
        private int height;

        private Node(Spell spell) {
            this.spell = spell;
            this.left = null;
            this.right = null;
            this.height = 1; // height of a new node is 1
        }

    }

    // Constructor, getters, setters
    public AVLTree(Spell spell) {
        this.root = new Node(spell);
        this.size = 1;
        this.category = spell.getCategory();
    }

    public int getTreeHeight(){
        return this.root.height;
    }

    public int getSize(){

        return this.size;
    }

    public String getCategory() {
        return this.root.spell.getCategory();
    }

    public Spell search(String spellName, int powerLevel) {
        if (spellName.equals(this.root.spell.getName()) && powerLevel == this.root.spell.getPowerLevel()) {
            return this.root.spell;
        }
        return searchHelper(this.root, spellName, powerLevel);
    }

    public void insert(Spell spell) { // AVL INSERTION
        if (!spell.getCategory().equals(this.category)) { // should never be triggered because we check it in the hashavlspelltable. handels edge case of manually adding to wrong caregory to avl
            throw new IllegalArgumentException("Spell category does not match AVL tree category.");
        }
        this.size++;
        this.root = insertHelper(this.root, spell);
    }
    /*
        public List<Spell> getTopK(int k) – Returns a list of top-k spells in the 
        tree (category is given in HashAVLSpellTable class), requires java.util.List 
        and ArrayList. The order must be from the largest powerLevel to the lowest, 
        without creating an additional function that sorts the List. If k > tree_size, return 
        all spells in the tree.
    */
    public List<Spell> getTopK(int k) {
        List<Spell> topKSpells = new ArrayList<>();
        reverseInOrder(this.root,topKSpells, k);
        //return k first spells with slicing
        return topKSpells;
    }

    // from this point on its helper functions i added

    public List<Spell> reverseInOrder(Node node, List<Spell> topKSpells, int k) {
        // run reverse in-order traversal to get spells from largest powerLevel to lowest
        if (node == null || topKSpells.size() == k) {
            return topKSpells;
        }
        reverseInOrder(node.right, topKSpells, k);
        topKSpells.add(node.spell);
        reverseInOrder(node.left, topKSpells, k);
        return topKSpells;
    }


    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private Spell searchHelper(Node node, String spellName, int powerLevel) {
        if (node == null) {
            return null;
        }
        if (spellName.equals(node.spell.getName()) && powerLevel == node.spell.getPowerLevel()) {
            return node.spell;
        }
        if (powerLevel < node.spell.getPowerLevel()) {
            return searchHelper(node.left, spellName, powerLevel);
        }
        return searchHelper(node.right, spellName, powerLevel);
    }

    private int getBalance(Node node) {
        return height(node.left) - height(node.right);
    }

    private Node insertHelper(Node node, Spell spell) {
        // standard BST insert by powerLevel
        if (node == null) {
            return new Node(spell);
        }
        if (spell.getPowerLevel() < node.spell.getPowerLevel()) {
            node.left = insertHelper(node.left, spell);
        } else {
            node.right = insertHelper(node.right, spell);
        }
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // rebalance if needed using the four rotation cases
        int balance = getBalance(node);
        if (balance > 1 && spell.getPowerLevel() < node.left.spell.getPowerLevel()) {
            return rightRotate(node);  // left-left
        }
        if (balance < -1 && spell.getPowerLevel() > node.right.spell.getPowerLevel()) {
            return leftRotate(node);   // right-right
        }
        if (balance > 1 && spell.getPowerLevel() > node.left.spell.getPowerLevel()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);  // left-right
        }
        if (balance < -1 && spell.getPowerLevel() < node.right.spell.getPowerLevel()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);   // right-left
        }
        return node;
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = 1 + Math.max(height(y.left), height(y.right)); 
        x.height = 1 + Math.max(height(x.left), height(x.right));
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));
        return y;
    }
    

}


