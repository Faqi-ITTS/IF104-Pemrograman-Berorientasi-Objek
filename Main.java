public class Main

    public static void main(String[] args) {
        System.out.println(">>> Memulai Sistem Pendataan Produk Toko <<<");
        System.out.println("Coba kita tambahkan beberapa barang baru ke inventaris ya...\n");

        // Membuat beberapa produk sebagai contoh.
        // Setiap kali kita panggil 'new Product', ID-nya otomatis nambah satu.
        Product produkSatu = new Product("Buku Tulis Keren", 5000);
        Product produkDua = new Product("Pensil Ajaib 2B", 2500);
        Product produkTiga = new Product("Penghapus Super Bersih", 1500);

        // Sekarang, kita tampilkan detail dari produk yang sudah dibuat.
        // Perhatikan deh, ID-nya otomatis berurutan.
        System.out.println("Produk baru berhasil ditambahkan:");
        System.out.println("1. " + produkSatu);
        System.out.println("2. " + produkDua);
        System.out.println("3. " + produkTiga);

        System.out.println("\n----------------------------------------------------");
        System.out.println("Sip, semua produk sudah terdata dengan ID-nya masing-masing. Sistem berjalan lancar!");
    }
}

