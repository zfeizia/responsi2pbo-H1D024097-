// CLASS ProgrammerMagang harus MENGIMPLEMENTASIKAN (implements) KaryawanKontrak dan AksesSistem
public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    // ATRIBUT/STATE
    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin;


    // CONSTRUCTOR
    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false; // Nilai default 'false'
    }


    // IMPLEMENTASI METHOD DARI KaryawanKontrak

    @Override
    public double hitungGaji(int jamKerja) {
        double totalGaji = jamKerja * this.gajiPerJam;
        System.out.println("Gaji " + this.nama + " (" + jamKerja + " jam) adalah: Rp " + totalGaji); //
        return totalGaji;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        System.out.println("Kontrak diperpanjang " + durasiBulan + " bulan."); //
    }

    @Override // Override Default Method
    public String getStatusCuti() {
        return "Tersedia 5 hari"; // Sesuai kebijakan magang
    }

    // IMPLEMENTASI METHOD DARI AksesSistem

    @Override
    public void login(String pin) {
        // Cek apakah pin yang diterima sama dengan pinRahasia.
        if (pin.equals(this.pinRahasia)) {
            this.sedangLogin = true;
            System.out.println("Login Berhasil. Selamat datang, " + this.nama + "!"); //
        } else {
            System.out.println("Login Gagal: PIN salah."); //
        }
    }

    @Override
    public void logout() {
        this.sedangLogin = false;
        System.out.println(this.nama + " berhasil logout."); //
    }

    @Override // Override Default Method
    public String getRoleAkses() {
        return "Magang IT"; // Spesifik untuk magang
    }
}