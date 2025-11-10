// File: fakultas.java

public class fakultas {
    // Atribut
    String namaFakultas;
    String dekan;
    
    // Atribut array untuk 3 objek prodi
    prodi[] daftarProdi = new prodi[3];

    // Method untuk menampilkan info fakultas
    public void tampilkanInfo() {
        System.out.println("--- Data Fakultas ---");
        System.out.println("Nama Fakultas: " + this.namaFakultas);
        System.out.println("Dekan: " + this.dekan);
        System.out.println();
        System.out.println("Daftar Program Studi:");

        // Menggunakan for loop untuk mengakses array
        for (int i = 0; i < daftarProdi.length; i++) {
            
            if (daftarProdi[i] != null) {
                // Memanggil method 'tampilkanInfo()' dari objek prodi
                daftarProdi[i].tampilkanInfo();
                System.out.println(); 
            }
        }
    }
}