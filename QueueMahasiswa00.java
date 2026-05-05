/**
 * QueueMahasiswa00 - implementasi antrian untuk objek Mahasiswa00
 */
public class QueueMahasiswa00 {
    private final int max = 5;
    private Mahasiswa00[] data = new Mahasiswa00[max];
    private int front = 0;
    private int rear = 0;
    private int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void enqueue(Mahasiswa00 item) {
        if (isFull()) {
            System.out.println("Antrian penuh. Tidak dapat menambahkan data.");
            return;
        }
        data[rear] = item;
        rear = (rear + 1) % max;
        size++;
        System.out.println("Menambahkan ke antrian: " + item.nama);
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong. Tidak ada data untuk dilayani.");
            return;
        }
        System.out.print("Melayani mahasiswa: ");
        data[front].tampilInformasi();
        data[front] = null;
        front = (front + 1) % max;
        size--;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        System.out.println("Isi antrian:");
        int idx = front;
        for (int i = 0; i < size; i++) {
            data[idx].tampilInformasi();
            idx = (idx + 1) % max;
        }
    }

    public void peekFront() {
        if (isEmpty()) {
            System.out.println("Antrian kosong. Tidak ada data di depan.");
            return;
        }
        System.out.print("Data di depan: ");
        data[front].tampilInformasi();
    }

    public void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong. Tidak ada data di belakang.");
            return;
        }
        int idx = (rear - 1 + max) % max;
        System.out.print("Data di belakang: ");
        data[idx].tampilInformasi();
    }

    public void getSize() {
        System.out.println("Jumlah antrian: " + size);
    }

    public void clear() {
        while (!isEmpty()) {
            data[front] = null;
            front = (front + 1) % max;
            size--;
        }
        front = rear = 0;
    }
}
