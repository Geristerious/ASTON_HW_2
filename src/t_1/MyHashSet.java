package t_1;

public class MyHashSet<E> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Node<E>[] table;
    private int size;
    @SuppressWarnings("unchecked")
    public MyHashSet() {
        table = (Node<E>[]) new Node[DEFAULT_CAPACITY];
        size = 0;
    }
    private static class Node<E> {
        final E value;
        Node<E> next;

        Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }
    @SuppressWarnings("unchecked")
    public boolean add(E value) {
        if (value == null) {
            System.out.println("Добавьте значение");
        }

        if (size >= table.length * LOAD_FACTOR) {
            Node<E>[] oldTable = table;
            table = (Node<E>[]) new Node[table.length * 2];
            size = 0;

            for (Node<E> node : oldTable) {
                while (node != null) {
                    add(node.value);
                    node = node.next;
                }
            }
        }

        int index = getIndex(value);
        Node<E> current = table[index];


        while (current != null) {
            if (current.value.equals(value)) {
                return false;
            }
            current = current.next;
        }


        table[index] = new Node<>(value, table[index]);
        size++;
        return true;
    }

    public boolean remove(E value) {
        int index = getIndex(value);
        Node<E> current = table[index];
        Node<E> prev = null;

        while (current != null) {
            if (current.value.equals(value)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false;
    }
    private int getIndex(E value) {
        return Math.abs(value.hashCode()) % table.length;
    }
    public int size() {
        return size;
    }

}
