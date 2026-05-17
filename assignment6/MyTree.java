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

    public MyTree(T element) {
        this.root = new Node<>(element, null);
    }

    private MyTree(Node<T> node) {
        this.root = node;
    }

    private Node<T> findNode(Node<T> current, T element) {
        if (current == null) return null;
        if (current.data.equals(element)) return current;
        for (Node<T> child : current.children) {
            Node<T> found = findNode(child, element);
            if (found != null) return found;
        }
        return null;
    }

    public MyTree<T> get(T element) {
        Node<T> node = findNode(root, element);
        return node == null ? null : new MyTree<>(node);
    }

    public boolean add(T parentData, T element) {
        Node<T> parentNode = findNode(root, parentData);
        if (parentNode == null) return false;
        parentNode.children.add(new Node<>(element, parentNode));
        return true;
    }

    public boolean remove(T element) {
        Node<T> node = findNode(root, element);
        if (node == null) return false;
        if (node == root) throw new IllegalArgumentException();
        node.parent.children.remove(node);
        return true;
    }

    public boolean exists(T element) {
        return findNode(root, element) != null;
    }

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

    public boolean isPredecessorOf(T parent, T child) {
        return isSuccessorOf(child, parent);
    }

    public int size() {
        return countNodes(root);
    }

    private int countNodes(Node<T> node) {
        if (node == null) return 0;
        int count = 1;
        for (Node<T> child : node.children) count += countNodes(child);
        return count;
    }

    public T getData() {
        return root == null ? null : root.data;
    }
}
