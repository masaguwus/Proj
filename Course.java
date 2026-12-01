package Proj;

/** Data sebuah mata kuliah (sekaligus label vertex di graf). */
public class Course {
    private final int id;
    private final String cd, nm, tp; // kode, nama, tipe (Ganjil/Genap)
    private final int sk, sm;        // sks, semester

    public Course(int id, String cd, String nm, int sk, int sm, String tp) {
        this.id = id; this.cd = cd; this.nm = nm;
        this.sk = sk; this.sm = sm; this.tp = tp;
    }

    public int getId() { return id; }
    public String getCd() { return cd; }
    public String getNm() { return nm; }
    public int getSk() { return sk; }
    public int getSm() { return sm; }

    /** Apakah MK ditawarkan pada semester x ("ganjil"/"genap"). */
    public boolean open(String x) {
        return tp.equalsIgnoreCase(x);
    }

    /** Key urutan: semester dulu, lalu urutan di berkas. */
    public int key() { return sm * 1000 + id; }
}
