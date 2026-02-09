import java.util.Scanner;

public class DataMahasiswaArray {
    static int MAX = 10;
    static String[] nim = new String[MAX];
    static String[] nama = new String[MAX];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static void insertBeginning() {
        if (count == MAX) {
            System.out.println("Array penuh!");
            return;
        }
        for (int i = count; i > 0; i--) {
            nim[i] = nim[i - 1];
            nama[i] = nama[i - 1];
        }
        System.out.print("Masukkan NIM: ");
        nim[0] = sc.next();
        sc.nextLine();
        System.out.print("Masukkan Nama: ");
        nama[0] = sc.nextLine();
        count++;
    }

    static void insertAtPosition() {
        if (count == MAX) {
            System.out.println("Array penuh!");
            return;
        }
        System.out.print("Posisi (0 - " + count + "): ");
        int pos = sc.nextInt();

        if (pos < 0 || pos > count) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        for (int i = count; i > pos; i--) {
            nim[i] = nim[i - 1];
            nama[i] = nama[i - 1];
        }

        System.out.print("Masukkan NIM: ");
        nim[pos] = sc.next();
        sc.nextLine();
        System.out.print("Masukkan Nama: ");
        nama[pos] = sc.nextLine();
        count++;
    }

    static void insertEnd() {
        if (count == MAX) {
            System.out.println("Array penuh!");
            return;
        }
        System.out.print("Masukkan NIM: ");
        nim[count] = sc.next();
        sc.nextLine();
        System.out.print("Masukkan Nama: ");
        nama[count] = sc.nextLine();
        count++;
    }

    static void deleteBeginning() {
        if (count == 0) {
            System.out.println("Data kosong!");
            return;
        }
        for (int i = 0; i < count - 1; i++) {
            nim[i] = nim[i + 1];
            nama[i] = nama[i + 1];
        }
        count--;
    }

    static void deleteAtPosition() {
        if (count == 0) {
            System.out.println("Data kosong!");
            return;
        }
        System.out.print("Posisi (0 - " + (count - 1) + "): ");
        int pos = sc.nextInt();

        if (pos < 0 || pos >= count) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            nim[i] = nim[i + 1];
            nama[i] = nama[i + 1];
        }
        count--;
    }

    static void deleteEnd() {
        if (count == 0) {
            System.out.println("Data kosong!");
            return;
        }
        count--;
    }

    static void deleteFirstOccurrence() {
        if (count == 0) {
            System.out.println("Data kosong!");
            return;
        }
        System.out.print("Masukkan NIM yang dihapus: ");
        String key = sc.next();

        int pos = -1;
        for (int i = 0; i < count; i++) {
            if (nim[i].equals(key)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Data tidak ditemukan!");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            nim[i] = nim[i + 1];
            nama[i] = nama[i + 1];
        }
        count--;
    }

    static void showData() {
        if (count == 0) {
            System.out.println("Data kosong!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(i + ". " + nim[i] + " - " + nama[i]);
        }
    }

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\nMENU");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at given position");
            System.out.println("3. Insert at end");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete given position");
            System.out.println("6. Delete from end");
            System.out.println("7. Delete first occurrence");
            System.out.println("8. Show data");
            System.out.println("9. Exit");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1 -> insertBeginning();
                case 2 -> insertAtPosition();
                case 3 -> insertEnd();
                case 4 -> deleteBeginning();
                case 5 -> deleteAtPosition();
                case 6 -> deleteEnd();
                case 7 -> deleteFirstOccurrence();
                case 8 -> showData();
            }
        } while (pilihan != 9);
    }
}
