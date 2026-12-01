package Proj;

/** Data mahasiswa: semester berikutnya + status lulus tiap MK (indeks = id MK). */
public class Student {
    private final String nx;
    private final boolean[] pass;

    public Student(String nx, int n) { this.nx = nx; this.pass = new boolean[n]; }

    public String getNx() { return nx; }
    public boolean[] getPass() { return pass; }
    public void setPass(int id) { pass[id] = true; }
    public boolean isPass(int id) { return pass[id]; }
}
