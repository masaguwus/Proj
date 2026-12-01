package Proj;

/** MK yang belum bisa diambil beserta daftar MK penyebabnya. */
public class Blocked {
    private final Course c;
    private final LinkList<Course> why;

    public Blocked(Course c, LinkList<Course> why) { this.c = c; this.why = why; }

    public Course getC() { return c; }
    public LinkList<Course> getWhy() { return why; }
}
