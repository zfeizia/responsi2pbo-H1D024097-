class Customer {
    // TODO: Buatkan atribut
    protected String namaLengkap;
    protected String nomorID;
    protected int totalBelanja;

    // TODO: Sediakan constructor
    public Customer(String namaLengkap, String nomorID, int totalBelanja) {
        this.namaLengkap = namaLengkap;
        this.nomorID = nomorID;
        this.totalBelanja = totalBelanja;
    }

    void tampilkanInfo() {
        // TODO: tampilkan data customer
        System.out.println("Nama: " + this.namaLengkap +
                " | ID: " + this.nomorID +
                " | Total Belanja: Rp " + this.totalBelanja);
    }
}