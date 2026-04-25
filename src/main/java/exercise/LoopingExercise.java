package exercise;

public class LoopingExercise {

    // For Loop: Menampilkan angka 1 sampai 10
    public static void forLoopAngka() {
        System.out.println("=== For Loop: Angka 1 sampai 10 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i);
            if (i < 10) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();
    }

    // For Loop: Menampilkan angka genap antara 1-20
    public static void forLoopGenap() {
        System.out.println("=== For Loop: Angka Genap 1 sampai 20 ===");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i);
            if (i < 20) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();
    }

    // While Loop: Countdown dari 10 ke 0
    public static void whileLoopCountdown() {
        System.out.println("=== While Loop: Countdown 10 sampai 0 ===");
        int count = 10;
        while (count >= 0) {
            if (count == 0) {
                System.out.println(count + " - LAUNCH! 🚀");
            } else {
                System.out.println(count + "...");
            }
            count--;
        }
        System.out.println();
    }

    // While Loop: Akumulasi jumlah hingga batas tertentu
    public static void whileLoopAkumulasi() {
        System.out.println("=== While Loop: Akumulasi Angka ===");
        int total = 0;
        int angka = 1;
        while (total < 50) {
            total += angka;
            System.out.println("Tambah " + angka + " -> Total: " + total);
            angka++;
        }
        System.out.println("Total akhir melebihi 50: " + total);
        System.out.println();
    }

    public static void main(String[] args) {
        forLoopAngka();
        forLoopGenap();
        whileLoopCountdown();
        whileLoopAkumulasi();
    }
}
