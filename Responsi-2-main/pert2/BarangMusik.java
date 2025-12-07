class BarangMusik {
    // Deklarasikan variabel/state yang diperlukan di sini
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    // Constructor
    public BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }
    public BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }
    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
    void ubahHarga(double hargaBaru) {
        if (hargaBaru >= 0) {
            this.harga = hargaBaru;
        } else {
            System.out.println("Gagal: Harga tidak boleh negatif.");
        }
    }

    void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        } else {
            System.out.println("Gagal: Jumlah stok harus positif.");
        }
    }

    void tampilInfo() {
        System.out.println("Alat musik " + this.nama +
                " | Kode: " + this.kode +
                " | Harga: Rp " + this.harga +
                " | Stok: " + this.stok + " unit");
    }
}