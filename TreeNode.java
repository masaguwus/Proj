package Proj;

public class TreeNode<T> {
    private final int key;
    private final T val;
    private TreeNode<T> l, r;

    public TreeNode(int key, T val) { this.key = key; this.val = val; }

    public int getKey() { return key; }
    public T getVal() { return val; }
    public TreeNode<T> getL() { return l; }
    public TreeNode<T> getR() { return r; }
    public void setL(TreeNode<T> l) { this.l = l; }
    public void setR(TreeNode<T> r) { this.r = r; }
}
