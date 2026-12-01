package Proj;

/** Binary search tree; inorder() menghasilkan elemen terurut menurut key. */
public class BST<T> {
    private TreeNode<T> rt;
    private int sz;

    public void insert(int k, T v) { rt = ins(rt, k, v); }

    private TreeNode<T> ins(TreeNode<T> u, int k, T v) {
        if (u == null) { sz++; return new TreeNode<>(k, v); }
        if (k < u.getKey()) u.setL(ins(u.getL(), k, v));
        else u.setR(ins(u.getR(), k, v));
        return u;
    }

    public LinkList<T> inorder() {
        LinkList<T> ans = new LinkList<>();
        walk(rt, ans);
        return ans;
    }

    private void walk(TreeNode<T> u, LinkList<T> ans) {
        if (u == null) return;
        walk(u.getL(), ans);
        ans.add(u.getVal());
        walk(u.getR(), ans);
    }

    public int size() { return sz; }
}
