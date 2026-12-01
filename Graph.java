package Proj;

/**
 * Directed graph (adjacency list dari LinkList).
 * Sisi u -> v artinya u adalah prasyarat v.
 * adj[u]  = MK yang dibuka oleh u, radj[v] = prasyarat langsung dari v.
 */
public class Graph {
    private final int n;
    private final LinkList<Integer>[] adj, radj;

    @SuppressWarnings("unchecked")
    public Graph(int n) {
        this.n = n;
        adj = (LinkList<Integer>[]) new LinkList[n];
        radj = (LinkList<Integer>[]) new LinkList[n];
        for (int i = 0; i < n; i++) { adj[i] = new LinkList<>(); radj[i] = new LinkList<>(); }
    }

    public void addEdge(int u, int v) { adj[u].add(v); radj[v].add(u); }

    public LinkList<Integer> out(int u) { return adj[u]; }
    public LinkList<Integer> in(int v) { return radj[v]; }

    /**
     * DFS mundur dari s: kumpulkan semua leluhur (langsung/tidak langsung)
     * yang belum lulus. Parent yang sudah lulus tidak ditelusuri lagi.
     */
    public LinkList<Integer> need(int s, boolean[] pass) {
        boolean[] vis = new boolean[n];
        LinkList<Integer> ans = new LinkList<>();
        dfs(s, pass, vis, ans);
        return ans;
    }

    private void dfs(int u, boolean[] pass, boolean[] vis, LinkList<Integer> ans) {
        for (Node<Integer> p = radj[u].head(); p != null; p = p.getNxt()) {
            int v = p.getVal();
            if (vis[v]) continue;
            vis[v] = true;
            if (!pass[v]) { ans.add(v); dfs(v, pass, vis, ans); }
        }
    }
}
