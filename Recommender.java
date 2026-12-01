package Proj;

public class Recommender {
    private static final String SKR = "SKR";

    private final Course[] c;
    private final Graph g;

    public Recommender(Course[] c, Graph g) { this.c = c; this.g = g; }

    public Result run(Student st) {
        int n = c.length;
        Result res = new Result(st.getNx());
        for (int u = 0; u < n; u++) {
            if (st.isPass(u) || !c[u].open(st.getNx())) continue;

            BST<Course> t = new BST<>(); // pengurut alasan: semester lalu urutan berkas
            if (c[u].getCd().equals(SKR)) {
                // semua MK wajib lain harus sudah lulus
                for (int v = 0; v < n; v++)
                    if (v != u && !st.isPass(v)) t.insert(c[v].key(), c[v]);
            } else {
                LinkList<Integer> need = g.need(u, st.getPass());
                for (Node<Integer> p = need.head(); p != null; p = p.getNxt())
                    t.insert(c[p.getVal()].key(), c[p.getVal()]);
            }

            if (t.size() == 0) res.addOk(c[u]);
            else res.addNo(new Blocked(c[u], t.inorder()));
        }
        return res;
    }
}
