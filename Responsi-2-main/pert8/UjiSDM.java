public class UjiSDM {
    public static void main(String[] args) {

        System.out.println("=== PENGUJIAN PROGRAMMER MAGANG ===");

        // 1. BUAT OBJEK ProgrammerMagang
        ProgrammerMagang andi = new ProgrammerMagang("Andi", 50000.0, "1234");

        // 2. PENGUJIAN METODE BERURUTAN

        // Menghitung gaji Andi untuk 160 jam kerja.
        andi.hitungGaji(160);

        // Mengecek status cuti Andi.
        System.out.println("Status Cuti: " + andi.getStatusCuti());

        // Mencoba login menggunakan PIN yang salah ("9999").
        andi.login("9999");

        // Mencoba login menggunakan PIN yang benar ("1234").
        andi.login("1234");

        // Mengecek peran akses (role) yang dimiliki Andi.
        System.out.println("Role Akses: " + andi.getRoleAkses());

        // Memperpanjang masa kontrak Andi selama 6 bulan.
        andi.perpanjangKontrak(6);

        // Coba logout
        andi.logout();
    }
}