class Member extends Customer {
    // TODO: Tambahkan atribut tambahan
    private int poinReward;
    private String levelKeanggotaan;

    // TODO: Buat constructor dengan super
    public Member(String namaLengkap, String nomorID, int totalBelanja, int poinReward, String levelKeanggotaan) {
        super(namaLengkap, nomorID, totalBelanja); // Memanggil constructor parent
        this.poinReward = poinReward;
        this.levelKeanggotaan = levelKeanggotaan;
    }

    @Override
    void tampilkanInfo() {
        // TODO: panggil super, lalu tampilkan data tambahan
        super.tampilkanInfo(); // Menampilkan Nama, ID, Total Belanja

        // Menampilkan data tambahan Member
        System.out.println("Poin Reward: " + this.poinReward +
                " | Level: " + this.levelKeanggotaan);
    }
}