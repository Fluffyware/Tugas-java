package exercise;

public class IfElseExercise {

    // Kondisi 1: Cek nilai lulus atau tidak
    public static void cekNilai(int nilai) {
        System.out.println("=== Cek Nilai Kelulusan ===");
        System.out.println("Nilai: " + nilai);

        if (nilai >= 75) {
            System.out.println("Status: LULUS");
        } else {
            System.out.println("Status: TIDAK LULUS");
        }
        System.out.println();
    }

    // Kondisi 2: Cek kategori umur
    public static void cekUmur(int umur) {
        System.out.println("=== Cek Kategori Umur ===");
        System.out.println("Umur: " + umur + " tahun");

        if (umur < 13) {
            System.out.println("Kategori: ANAK-ANAK");
        } else if (umur < 18) {
            // Nested If: cek apakah remaja awal atau akhir
            System.out.println("Kategori: REMAJA");
            if (umur < 15) {
                System.out.println("Sub-kategori: Remaja Awal");
            } else {
                System.out.println("Sub-kategori: Remaja Akhir");
            }
        } else if (umur < 60) {
            System.out.println("Kategori: DEWASA");
        } else {
            System.out.println("Kategori: LANSIA");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Test kondisi 1: Cek nilai
        cekNilai(85);
        cekNilai(60);

        // Test kondisi 2: Cek umur
        cekUmur(10);
        cekUmur(14);
        cekUmur(17);
        cekUmur(25);
        cekUmur(65);
    }
}
