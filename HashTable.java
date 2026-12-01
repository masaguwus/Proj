package Proj;

/** Hash table (separate chaining) berbasis array of LinkList. Key: String. */
public class HashTable<V> {
    private static class Entry<V> {
        final String k;
        V v;
        Entry(String k, V v) { this.k = k; this.v = v; }
    }

    private final LinkList<Entry<V>>[] b;

    @SuppressWarnings("unchecked")
    public HashTable(int m) {
        b = (LinkList<Entry<V>>[]) new LinkList[m];
        for (int i = 0; i < m; i++) b[i] = new LinkList<>();
    }

    private int h(String s) {
        int r = 0;
        for (int i = 0; i < s.length(); i++) r = r * 31 + s.charAt(i);
        return (r & 0x7fffffff) % b.length;
    }

    public void put(String k, V v) {
        int i = h(k);
        for (Node<Entry<V>> p = b[i].head(); p != null; p = p.getNxt())
            if (p.getVal().k.equals(k)) { p.getVal().v = v; return; }
        b[i].add(new Entry<>(k, v));
    }

    public V get(String k) {
        for (Node<Entry<V>> p = b[h(k)].head(); p != null; p = p.getNxt())
            if (p.getVal().k.equals(k)) return p.getVal().v;
        return null;
    }

    public boolean has(String k) { return get(k) != null; }
}
