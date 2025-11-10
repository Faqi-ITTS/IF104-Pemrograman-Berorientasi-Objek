public class testTupai {
    public static void main(String[] args) {
        
        // Soal 1. Buat object tupai1 dan isikan atributnya
        tupai tupai1 = new tupai();
        tupai1.nama = "Sandy";
        tupai1.umur = 2;

        // Soal 2. Buat object tupai2 dan isikan atributnya
        tupai tupai2 = new tupai();
        tupai2.nama = "Rocky";
        tupai2.umur = 3;

        // Soal 3. Buat object tupai3, copykan isi tupai2 ke tupai3
        // Ini adalah "reference copy", tupai3 akan menunjuk ke
        // object yang SAMA dengan tupai2[cite: 166, 170].
        tupai tupai3 = tupai2;

        // Soal 4. Tampilkan isi dari 3 object tupai
        System.out.println("--- DATA AWAL ---");
        System.out.println("--- Tupai 1 ---");
        tupai1.tampilkanInfo();
        System.out.println(); // Kasih spasi

        System.out.println("--- Tupai 2 ---");
        tupai2.tampilkanInfo();
        System.out.println();

        System.out.println("--- Tupai 3 (Copy dari Tupai 2) ---");
        tupai3.tampilkanInfo();
        System.out.println("----------------------------------");
        System.out.println();

        // Soal 4.
        // --- Bagian Tambahan Untuk Pembuktian ---
        // Mari kita buktikan bahwa tupai2 dan tupai3 adalah referensi
        // ke object yang sama. Jika kita ubah nama di tupai2,
        // nama di tupai3 juga akan ikut berubah.

        System.out.println("...Mengubah nama tupai2 menjadi 'Rocker si Juara'...");
        tupai2.nama = "Rocker si Juara";
        System.out.println();

        System.out.println("--- DATA SETELAH PERUBAHAN ---");
        System.out.println("--- Tupai 2 (Nama diubah) ---");
        tupai2.tampilkanInfo();
        System.out.println();

        System.out.println("--- Tupai 3 (Ikut Berubah) ---");
        tupai3.tampilkanInfo();
        System.out.println();
    }
}