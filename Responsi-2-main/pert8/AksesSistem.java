public interface AksesSistem {

    // METHOD ABSTRAK (WAJIB)
    void login(String pin);
    void logout();

    // DEFAULT METHOD (OPSIONAL DI-OVERRIDE)
    default String getRoleAkses() {
        // Mengembalikan peran akses standar
        return "Staff Biasa";
    }

}