package Proj;

/** Singly linked list dengan pointer head & tail, add() O(1). */
public class LinkList<T> {
    private Node<T> head, tail;
    private int sz;

    public void add(T x) {
        Node<T> nd = new Node<>(x);
        if (head == null) head = tail = nd;
        else { tail.setNxt(nd); tail = nd; }
        sz++;
    }

    public Node<T> head() { return head; }
    public int size() { return sz; }
    public boolean isEmpty() { return sz == 0; }
}
