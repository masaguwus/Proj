package Proj;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/** Pembaca berkas matakuliah.csv, prasyarat.csv, dan mhs_xx.txt. */
public class DataLoader {
    public static Course[] courses(String path) throws IOException {
        LinkList<Course> l = new LinkList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine(); // header
            String s;
            int id = 0;
            while ((s = br.readLine()) != null) {
                if (s.trim().isEmpty()) continue;
                String[] a = s.trim().split(";");
                l.add(new Course(id++, a[0].trim(), a[1].trim(),
                        Integer.parseInt(a[2].trim()), Integer.parseInt(a[3].trim()), a[4].trim()));
            }
        }
        Course[] ans = new Course[l.size()];
        int i = 0;
        for (Node<Course> p = l.head(); p != null; p = p.getNxt()) ans[i++] = p.getVal();
        return ans;
    }

    public static HashTable<Course> index(Course[] c) {
        HashTable<Course> mp = new HashTable<>(101);
        for (int i = 0; i < c.length; i++) mp.put(c[i].getCd(), c[i]);
        return mp;
    }

    /** Format baris: prasyarat;matakuliah  => sisi prasyarat -> matakuliah. */
    public static Graph graph(String path, HashTable<Course> mp, int n) throws IOException {
        Graph g = new Graph(n);
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine(); // header
            String s;
            while ((s = br.readLine()) != null) {
                if (s.trim().isEmpty()) continue;
                String[] a = s.trim().split(";");
                Course u = mp.get(a[0].trim()), v = mp.get(a[1].trim());
                if (u != null && v != null) g.addEdge(u.getId(), v.getId());
            }
        }
        return g;
    }

    public static Student student(String path, HashTable<Course> mp, int n) throws IOException {
        String nx = "";
        String[] lulus = new String[0];
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String s;
            while ((s = br.readLine()) != null) {
                s = s.trim();
                if (s.startsWith("semester_berikutnya=")) nx = s.substring(s.indexOf('=') + 1).trim();
                else if (s.startsWith("lulus=")) {
                    String t = s.substring(s.indexOf('=') + 1).trim();
                    if (!t.isEmpty()) lulus = t.split(",");
                }
            }
        }
        Student st = new Student(nx, n);
        for (int i = 0; i < lulus.length; i++) {
            Course c = mp.get(lulus[i].trim());
            if (c != null) st.setPass(c.getId());
        }
        return st;
    }
}
