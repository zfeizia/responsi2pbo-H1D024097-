// Gunakan keyword untuk mewarisi class Karyawan
class Manajer extends Karyawan {
    // Deklarasikan variabel tambahan khusus Manajer (tunjangan)
    private double tunjangan;


    // Constructor
    // Tips: Gunakan 'super' untuk memanggil constructor parent
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok); // Panggil constructor Karyawan
        this.tunjangan = tunjangan;
    }

    // Method Override tampilInfo
    @Override
    void tampilInfo() {
        // Tampilkan info yang di-override sesuai output yang diharapkan
        double totalGaji = this.gajiPokok + this.tunjangan;
        System.out.println("Nama: " + this.nama + " | Gaji Pokok: Rp " + this.gajiPokok + " | Tunjangan: Rp " + this.tunjangan);
        System.out.println("Total Pendapatan: Rp " + totalGaji);
    }
}