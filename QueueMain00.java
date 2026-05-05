/**
 * QueueMain00 - class utama untuk demo antrian
 */
public class QueueMain00 {
    public static void main(String[] args) {

        QueueMahasiswa00 antrian = new QueueMahasiswa00();

        // Cek antrian kosong
        System.out.println("Antrian kosong? " + antrian.isEmpty());
        System.out.println();

        // Data mahasiswa
        Mahasiswa00 m1 = new Mahasiswa00("24212201", "Andi",   "2A", 3.7);
        Mahasiswa00 m2 = new Mahasiswa00("24212202", "Budi",   "2A", 3.5);
        Mahasiswa00 m3 = new Mahasiswa00("24212203", "Citra",  "2B", 3.9);
        Mahasiswa00 m4 = new Mahasiswa00("24212204", "Dewi",   "2B", 3.6);
        Mahasiswa00 m5 = new Mahasiswa00("24212205", "Eko",    "2C", 3.4);

        antrian.enqueue(m1);
        antrian.enqueue(m2);
        antrian.enqueue(m3);
        antrian.enqueue(m4);
        antrian.enqueue(m5);
        System.out.println();

        // Tampilkan antrian
        antrian.displayQueue();
        System.out.println();

        // Cek penuh
        System.out.println("Antrian penuh? " + antrian.isFull());
        System.out.println();

        // Lihat depan & belakang
        antrian.peekFront();
        antrian.peekRear();
        System.out.println();

        // Jumlah antrian
        antrian.getSize();
        System.out.println();

        // Layani antrian
        antrian.dequeue();
        antrian.dequeue();
        System.out.println();

        // Setelah dequeue
        antrian.displayQueue();
        antrian.getSize();
        System.out.println();

        // Kosongkan
        antrian.clear();
        System.out.println("Antrian kosong setelah clear? " + antrian.isEmpty());
    }
}