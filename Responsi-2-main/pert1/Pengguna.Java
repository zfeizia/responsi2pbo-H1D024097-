class Pengguna {
    // Tuliskan state (variabel) yang diperlukan di sini
    private int umur; // dalam tahun
    private double berat; // dalam kilogram
    private double tinggi; // dalam centimeter
    // Jangan lupa tambahkan konstanta faktorAktivitas
    public final double FAKTOR_AKTIVITAS = 1.2;

    // Constructor untuk inisialisasi
    public Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    double hitungBMI() {
        // Lengkapi method ini
        // Rumus: BMI = berat / (tinggiMeter × tinggiMeter), tinggiMeter = tinggi / 100
        double tinggiMeter = this.tinggi / 100.0;
        return this.berat / (tinggiMeter * tinggiMeter);
    }

    void tampilKategori() {
        // Lengkapi method ini
        double bmi = hitungBMI();
        String kategori;
        if (bmi < 18.5) {
            kategori = "Kurus";
        } else if (bmi < 25) {
            kategori = "Normal";
        } else { // BMI ≥ 25
            kategori = "Obesitas";
        }
        System.out.println("Kategori: " + kategori);
    }

    double hitungKalori() {
        // Lengkapi method ini
        // Rumus: kalori = berat × faktorAktivitas × 10
        return this.berat * FAKTOR_AKTIVITAS * 10;
    }

    void tampilInfo() {
        // Lengkapi method ini
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Berat: " + this.berat + " kg");
        System.out.println("Tinggi: " + this.tinggi + " cm");
        System.out.printf("BMI: %.2f%n", hitungBMI());
        tampilKategori();
        System.out.printf("Kebutuhan Kalori: %.0f kal/hari%n", hitungKalori());
        System.out.println("====================================");
    }
}