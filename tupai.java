public class tupai {
    // Atribut
    String nama;
    int umur;

    // Method untuk menampilkan informasi tupai
    public void tampilkanInfo() {
        // 'this.nama' merujuk ke atribut 'nama' milik object ini
        System.out.println("Nama Tupai: " + this.nama);
        System.out.println("Umur Tupai: " + this.umur + " tahun");
    }
}