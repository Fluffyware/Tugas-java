package exercise;

public class SwitchCaseExercise {

    // Switch Case 1: Nama hari berdasarkan angka
    public static void cekHari(int angkaHari) {
        System.out.println("=== Cek Nama Hari ===");
        System.out.println("Angka Hari: " + angkaHari);

        String namaHari;
        switch (angkaHari) {
            case 1:
                namaHari = "Senin";
                break;
            case 2:
                namaHari = "Selasa";
                break;
            case 3:
                namaHari = "Rabu";
                break;
            case 4:
                namaHari = "Kamis";
                break;
            case 5:
                namaHari = "Jumat";
                break;
            case 6:
                namaHari = "Sabtu";
                break;
            case 7:
                namaHari = "Minggu";
                break;
            default:
                namaHari = "Tidak valid (masukkan angka 1-7)";
                break;
        }

        System.out.println("Nama Hari: " + namaHari);
        System.out.println();
    }

    // Switch Case 2: HTTP Status Code
    public static void cekStatusHttp(int statusCode) {
        System.out.println("=== Cek HTTP Status Code ===");
        System.out.println("Status Code: " + statusCode);

        String keterangan;
        switch (statusCode) {
            case 200:
                keterangan = "OK - Request berhasil";
                break;
            case 201:
                keterangan = "Created - Data berhasil dibuat";
                break;
            case 400:
                keterangan = "Bad Request - Request tidak valid";
                break;
            case 401:
                keterangan = "Unauthorized - Tidak memiliki akses";
                break;
            case 404:
                keterangan = "Not Found - Data tidak ditemukan";
                break;
            case 500:
                keterangan = "Internal Server Error - Terjadi kesalahan server";
                break;
            default:
                keterangan = "Status code tidak dikenali";
                break;
        }

        System.out.println("Keterangan: " + keterangan);
        System.out.println();
    }

    public static void main(String[] args) {
        // Test switch case hari
        cekHari(1);
        cekHari(5);
        cekHari(7);
        cekHari(9);

        // Test switch case HTTP status
        cekStatusHttp(200);
        cekStatusHttp(404);
        cekStatusHttp(500);
        cekStatusHttp(999);
    }
}
