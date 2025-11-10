/**
 * Kelas ini ibarat cetakan untuk setiap produk yang ada di toko kita.
 * Jadi, setiap barang punya ID, nama, dan harga sendiri-sendiri.
 */
public class Product {

    // Ini adalah 'penghitung' bersama untuk semua produk. Setiap kali kita buat produk baru,
    // angkanya akan naik satu, jadi nggak akan ada ID yang sama. Keren, kan?
    private static int nextId = 1;

    // Ini adalah data yang dimiliki oleh setiap produk.
    private int id;
    private String name;
    private double price;

    /**
     * Ini adalah cara kita membuat produk baru. Cukup kasih nama dan harga,
     * ID-nya akan otomatis dibuatkan secara berurutan.
     *
     * @param name  Nama barangnya, misalnya "Buku Tulis".
     * @param price Harganya, misalnya 5000.0.
     */
    public Product(String name, double price) {
        this.id = nextId++; // Kasih ID unik, lalu naikin counternya buat produk selanjutnya.
        this.name = name;
        this.price = price;
    }

    // --- Bagian untuk mengambil data (Getter) ---

    /**
     * Fungsi ini berguna untuk mengambil nomor ID unik dari produk.
     * @return Nomor ID produk.
     */
    public int getId() {
        return id;
    }

    /**
     * Kalau butuh namanya aja, panggil fungsi ini.
     * @return Nama dari produk.
     */
    public String getName() {
        return name;
    }

    /**
     * Untuk cek harga produk, bisa pakai ini.
     * @return Harga produknya.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Biar pas di-print hasilnya bagus dan informatif, kita atur formatnya di sini.
     * Jadi nggak cuma tulisan aneh yang keluar.
     * @return Representasi teks dari detail produk, cocok untuk dicetak.
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Nama: \"" + name + "\", Harga: Rp" + String.format("%,.0f", price);
    }
}

