public abstract class KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT/STATE (semua private/protected)
    // ==========================================================

    protected String namaKendaraan;
    protected int levelEnergi;         // (0–100)
    protected int kapasitasPenumpang;


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100; // levelEnergi default = 100.
    }


    // ==========================================================
    // GETTER
    // ==========================================================

    public String getNamaKendaraan() { return namaKendaraan; }
    public int getLevelEnergi() { return levelEnergi; }
    public int getKapasitasPenumpang() { return kapasitasPenumpang; }


    // ==========================================================
    // METHOD BIASA
    // ==========================================================

    // Method final tampilStatus()
    public final void tampilStatus() {
        System.out.println(this.namaKendaraan + " | Energi: " + this.levelEnergi + "% | Kapasitas: " + this.kapasitasPenumpang + " orang"); //
    }


    // ==========================================================
    // ABSTRACT METHOD (WAJIB DIIMPLEMENTASI SUBCLASS)
    // ==========================================================

    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi(int jumlah);
}