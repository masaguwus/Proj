package Proj;

/** Simpul linked list (singly). */
public class Node<T> {
    private final T val;
    private Node<T> nxt;

    public Node(T val) { this.val = val; }

    public T getVal() { return val; }
    public Node<T> getNxt() { return nxt; }
    public void setNxt(Node<T> nxt) { this.nxt = nxt; }
}
