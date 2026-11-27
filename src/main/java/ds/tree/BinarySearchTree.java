package ds.tree;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree<T extends Comparable<? super T>> {
    private Node<T> root;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Tree values cannot be null");
        }
        root = insert(root, value);
    }

    public boolean contains(T value) {
        Node<T> current = root;
        while (current != null) {
            int comparison = value.compareTo(current.value);
            if (comparison == 0) {
                return true;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return false;
    }

    public List<T> inOrder() {
        List<T> values = new ArrayList<>(size);
        inOrder(root, values);
        return values;
    }

    private Node<T> insert(Node<T> node, T value) {
        if (node == null) {
            size++;
            return new Node<>(value);
        }

        int comparison = value.compareTo(node.value);
        if (comparison < 0) {
            node.left = insert(node.left, value);
        } else if (comparison > 0) {
            node.right = insert(node.right, value);
        }
        return node;
    }

    private void inOrder(Node<T> node, List<T> values) {
        if (node == null) {
            return;
        }
        inOrder(node.left, values);
        values.add(node.value);
        inOrder(node.right, values);
    }

    private static final class Node<T> {
        private final T value;
        private Node<T> left;
        private Node<T> right;

        private Node(T value) {
            this.value = value;
        }
    }
}