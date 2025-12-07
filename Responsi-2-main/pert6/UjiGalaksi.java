public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===");

        // ==========================================================
        // PEMBUATAN OBJEK
        // ==========================================================

        // Buat objek PesawatTempur
        PesawatTempur astraFury = new PesawatTempur("Astra-Fury", 2, 8);

        // Buat objek KapalEksplorasi
        KapalEksplorasi voyagerX = new KapalEksplorasi("Voyager X", 10, 4);


        // ==========================================================
        // PENGUJIAN PERILAKU
        // ==========================================================

        System.out.println("\n--- PESAWAT TEMPUR ---");
        // Aktifkan mesin pesawat (Energi 100%)
        astraFury.aktifkanMesin();
        // Pesawat menjelajah 10 km (Konsumsi 30% -> Energi sisa 70%)
        astraFury.jelajah(10);
        // Pesawat menjelajah 30 km (Konsumsi 90% -> Energi tidak cukup)
        astraFury.jelajah(30);
        // Pesawat menembak 3 rudal
        astraFury.tembakRudal(3);
        // Tampilkan status pesawat
        astraFury.tampilStatus();


        System.out.println("\n--- KAPAL EKSPLORASI ---");
        // Aktifkan mesin kapal eksplorasi (Energi 100%)
        voyagerX.aktifkanMesin();
        // Kapal menjelajah 15 km (Konsumsi 30% -> Energi sisa 70%)
        voyagerX.jelajah(15);
        // Kapal melakukan scanPlanet("Kepler-442b")
        voyagerX.scanPlanet("Kepler-442b");
        // Tampilkan status kapal
        voyagerX.tampilStatus();


    }
}