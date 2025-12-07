public class PesawatTempur extends KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT KHUSUS
    // ==========================================================

    private int jumlahRudal;


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    public PesawatTempur(String namaKendaraan, int kapasitasPenumpang, int jumlahRudal) {
        super(namaKendaraan, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    // ==========================================================
    // IMPLEMENTASI ABSTRACT METHOD
    // ==========================================================

    @Override
    public void aktifkanMesin() {
        // Jika energi < 20 → tampilkan pesan gagal.
        if (this.levelEnergi < 20) {
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        }
        // Jika cukup → tampilkan "Mesin pesawat tempur diaktifkan."
        else {
            System.out.println("Mesin pesawat tempur diaktifkan."); //
        }
    }


    @Override
    public void jelajah(int jarak) {
        // Konsumsi energi: 3% per 1 km.
        int konsumsiEnergi = jarak * 3;

        if (this.levelEnergi < konsumsiEnergi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        } else {
            this.levelEnergi -= konsumsiEnergi;
            System.out.println("Pesawat tempur menjelajah sejauh " + jarak + " km."); //
        }
    }

    @Override
    public void isiEnergi(int jumlah) {
        // Tambah energi sampai max 100%.
        this.levelEnergi += jumlah;
        if (this.levelEnergi > 100) {
            this.levelEnergi = 100;
        }
        System.out.println("Energi pesawat tempur ditingkatkan. Energi saat ini: " + this.levelEnergi + "%.");
    }

    // ==========================================================
    // METHOD KHUSUS
    // ==========================================================

    public void tembakRudal(int jumlah) {
        // Jika jumlahRudal cukup → kurangi dan tampilkan
        if (this.jumlahRudal >= jumlah) {
            this.jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        }
        // Jika tidak cukup → tampilkan pesan gagal.
        else {
            System.out.println("Gagal menembak. Rudal tidak cukup.");
        }
    }
}