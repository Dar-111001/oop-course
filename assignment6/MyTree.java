package assignment6;

import java.util.ArrayList;
import java.util.List;

public class MyTree<T> {

    private Node<T> root;

    private static class Node<T> {
        T data;
        Node<T> parent;
        List<Node<T>> children = new ArrayList<>();

        Node(T data, Node<T> parent) {
            this.data = data;
            this.parent = parent;
        }
    }

    // Creates a new tree with the given element as the root
    public MyTree(T element) {
        this.root = new Node<>(element, null);
    }

    // Internal constructor that wraps an existing node as a subtree root
    private MyTree(Node<T> node) {
        this.root = node;
    }

    // Recursively searches the subtree rooted at current for a node holding element
    private Node<T> findNode(Node<T> current, T element) {
        if (current == null) return null;
        if (current.data.equals(element)) return current;
        for (Node<T> child : current.children) {
            Node<T> found = findNode(child, element);
            if (found != null) return found;
        }
        return null;
    }

    // Returns the subtree rooted at the node containing element, or null if not found
    public MyTree<T> get(T element) {
        Node<T> node = findNode(root, element);
        return node == null ? null : new MyTree<>(node);
    }

    // Adds element as a child of parentData; returns false if parentData does not exist
    public boolean add(T parentData, T element) {
        Node<T> parentNode = findNode(root, parentData);
        if (parentNode == null) return false;
        parentNode.children.add(new Node<>(element, parentNode));
        return true;
    }

    // Removes element and its entire subtree; throws if element is the root
    public boolean remove(T element) {
        Node<T> node = findNode(root, element);
        if (node == null) return false;
        if (node == root) throw new IllegalArgumentException();
        node.parent.children.remove(node);
        return true;
    }

    // Returns true if element exists anywhere in the tree
    public boolean exists(T element) {
        return findNode(root, element) != null;
    }

    // Returns true if child is a descendant of parent (anywhere below it)
    public boolean isSuccessorOf(T child, T parent) {
        Node<T> childNode = findNode(root, child);
        if (childNode == null) return false;
        // walk up from child to see if we reach parent
        Node<T> cursor = childNode.parent;
        while (cursor != null) {
            if (cursor.data.equals(parent)) return true;
            cursor = cursor.parent;
        }
        return false;
    }

    // Returns true if parent is an ancestor of child (mirror of isSuccessorOf)
    public boolean isPredecessorOf(T parent, T child) {
        return isSuccessorOf(child, parent);
    }

    // Returns the total number of nodes in the tree
    public int size() {
        return countNodes(root);
    }

    // Recursively counts all nodes in the subtree rooted at node
    private int countNodes(Node<T> node) {
        if (node == null) return 0;
        int count = 1;
        for (Node<T> child : node.children) count += countNodes(child);
        return count;
    }

    // Returns the data stored at the root of this tree
    public T getData() {
        return root == null ? null : root.data;
    }
}
