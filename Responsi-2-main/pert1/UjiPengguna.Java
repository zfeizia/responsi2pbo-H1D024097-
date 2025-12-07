class UjiPengguna {
    public static void main(String[] args) {
        // Buat objek pengguna dan isi datanya sesuai data uji coba
        Pengguna p = new Pengguna(25, 60.0, 170.0);

        // Panggil method tampilInfo
        p.tampilInfo();

        // Tampilkan demonstrasi tentang konstanta final
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + p.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi");

        System.out.println("\nJika kita mencoba menulis:");
        System.out.println("p.FAKTOR_AKTIVITAS = 1.5;");
        System.out.println("\nMaka compiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable FAKTOR_AKTIVITAS'");
        // Baris berikut akan menyebabkan error kompilasi: p.FAKTOR_AKTIVITAS = 1.5;
    }
}