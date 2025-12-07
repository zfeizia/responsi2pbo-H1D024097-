public class KapalEksplorasi extends KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT KHUSUS
    // ==========================================================

    private int modulScan;   // kemampuan scan planet (level 1–5)


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public KapalEksplorasi(String namaKendaraan, int kapasitasPenumpang, int modulScan) {
        super(namaKendaraan, kapasitasPenumpang);
        this.modulScan = modulScan;
    }


    // ==========================================================
    // IMPLEMENTASI ABSTRACT METHOD
    // ==========================================================

    @Override
    public void aktifkanMesin() {
        // Jika energi < 15 → "Energi tidak mencukupi untuk memulai ekspedisi!"
        if (this.levelEnergi < 15) {
            System.out.println("Energi tidak mencukupi untuk memulai ekspedisi!");
        }
        // Jika cukup → "Kapal eksplorasi siap berangkat!"
        else {
            System.out.println("Kapal eksplorasi siap berangkat!"); //
        }
    }


    @Override
    public void jelajah(int jarak) {
        // Konsumsi energi: 2% per 1 km.
        int konsumsiEnergi = jarak * 2;

        // Jika cukup → kurangi energi & tampilkan jarak perjalanan.
        if (this.levelEnergi >= konsumsiEnergi) {
            this.levelEnergi -= konsumsiEnergi;
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarak + " km."); //
        } else {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        }
    }

    @Override
    public void isiEnergi(int jumlah) {
        // Tambah energi secara bertahap sampai 100%.
        this.levelEnergi += jumlah;
        if (this.levelEnergi > 100) {
            this.levelEnergi = 100;
        }
        System.out.println("Energi kapal eksplorasi ditingkatkan. Energi saat ini: " + this.levelEnergi + "%.");
    }

    // ==========================================================
    // METHOD KHUSUS
    // ==========================================================

    public void scanPlanet(String namaPlanet) {
        // Tampilkan: "Melakukan scan pada planet [namaPlanet] dengan modul level [modulScan]."
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + this.modulScan + "."); //
    }
}