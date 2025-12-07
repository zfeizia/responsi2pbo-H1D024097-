public interface KaryawanKontrak {

    // METHOD ABSTRAK (WAJIB)
    double hitungGaji(int jamKerja);
    void perpanjangKontrak(int durasiBulan);

    // DEFAULT METHOD (OPSIONAL DI-OVERRIDE)
    default String getStatusCuti() {
        // Mengembalikan status cuti standar perusahaan
        return "Tersedia 12 hari";
    }

}