// File: testFakultas.java

public class testFakultas {
    public static void main(String[] args) {
        
        // --- Membuat 3 Objek Prodi ---
        prodi prodi1 = new prodi();
        prodi1.kodeProdi = "IF";
        prodi1.namaProdi = "Teknik Informatika";
        prodi1.ketuaProdi = "Dr. Budi Santoso";

        prodi prodi2 = new prodi();
        prodi2.kodeProdi = "SI";
        prodi2.namaProdi = "Sistem Informasi";
        prodi2.ketuaProdi = "Prof. Rini Wijaya";

        prodi prodi3 = new prodi();
        prodi3.kodeProdi = "TI";
        prodi3.namaProdi = "Teknologi Informasi";
        prodi3.ketuaProdi = "Dr. Agus Hartono";

        // 1. Buat object Fakultas
        fakultas fastek = new fakultas();

        // 2. Isikan atributnya
        fastek.namaFakultas = "Fakultas Sains dan Teknologi";
        fastek.dekan = "Prof. Dr. Ir. Eko Nugroho";

        // 3. Masukkan 3 objek prodi ke dalam array 'daftarProdi'
        fastek.daftarProdi[0] = prodi1;
        fastek.daftarProdi[1] = prodi2;
        fastek.daftarProdi[2] = prodi3;

        // 4. Tampilkan isi data fakultas dan prodinya
        fastek.tampilkanInfo();
    }
}