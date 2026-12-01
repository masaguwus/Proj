package Proj;

public class Result {
    private final String sem;
    private final LinkList<Course> ok = new LinkList<>();
    private final LinkList<Blocked> no = new LinkList<>();

    public Result(String sem) { this.sem = sem; }

    public void addOk(Course c) { ok.add(c); }
    public void addNo(Blocked b) { no.add(b); }

    public void print() {
        System.out.println("Semester berikutnya: " + sem);
        System.out.println("Daftar MK yang bisa diambil:");
        int i = 1;
        for (Node<Course> p = ok.head(); p != null; p = p.getNxt(), i++) {
            Course c = p.getVal();
            System.out.println(i + ". " + c.getCd() + " " + c.getNm() + " " + c.getSk() + " SKS");
        }
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        for (Node<Blocked> p = no.head(); p != null; p = p.getNxt()) {
            StringBuilder sb = new StringBuilder(p.getVal().getC().getCd() + ": belum lulus ");
            boolean f = true;
            for (Node<Course> q = p.getVal().getWhy().head(); q != null; q = q.getNxt()) {
                if (!f) sb.append(", ");
                sb.append(q.getVal().getCd());
                f = false;
            }
            System.out.println(sb);
        }
        System.out.println("Persyaratan khusus : Skripsi hanya bisa diambil setelah semua MK wajib diambil");
    }
}
