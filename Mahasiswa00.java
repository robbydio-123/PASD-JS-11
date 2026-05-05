/**
 * Class Mahasiswa00 menyimpan data mahasiswa.
 */
public class Mahasiswa00 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    // Konstruktor default
    public Mahasiswa00() {}

    // Konstruktor berparameter
    public Mahasiswa00(String nm, String name, String kls, double ip) {
        this.nim   = nm;
        this.nama  = name;
        this.kelas = kls;
        this.ipk   = ip;
    }

    // Menampilkan informasi mahasiswa
    public void tampilInformasi() {
        System.out.printf("%-10s %-12s %-5s %.1f%n", nama, nim, kelas, ipk);
    }
}