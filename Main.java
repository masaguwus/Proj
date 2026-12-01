package Proj;

import java.io.IOException;

/**
 * Proyek 2 ASD - Sistem Rekomendasi Pengambilan MK.
 * Pakai: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        String[] files = {"E:\\Codes\\Java\\ASD\\ASDProject2\\Proj\\Asm\\matakuliah.csv", "E:\\Codes\\Java\\ASD\\ASDProject2\\Proj\\Asm\\prasyarat.csv", "E:\\Codes\\Java\\ASD\\ASDProject2\\Proj\\\\Asm\\\\mhs_03.txt"};
        args = files;
        if (args.length < 3) {
            System.out.println("Pakai: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>");
            return;
        }
        Course[] c = DataLoader.courses(args[0]);
        int n = c.length;
        HashTable<Course> mp = DataLoader.index(c);
        Graph g = DataLoader.graph(args[1], mp, n);
        Student st = DataLoader.student(args[2], mp, n);

        new Recommender(c, g).run(st).print();
    }
}
