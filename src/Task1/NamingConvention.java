package Task1;
public class NamingConvention {
    public static void main(String[] args) {
        // Variabel dengan camelCase
        String namaLengkapMahasiswa = "Given Asser Sianturi";
        String nomorIndukMahasiswa = "2481012";
        double ipkSemesterLalu = 3.7;
        boolean statusAktifKuliah = true;
        String alamatRumah = "Karyawangi";
        int jumlahSksDiambil = 22;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("Nama Lengkap      : " + namaLengkapMahasiswa);
        System.out.println("Nomor Induk       : " + nomorIndukMahasiswa);
        System.out.println("IPK Semester Lalu : " + ipkSemesterLalu);
        System.out.println("Status Aktif      : " + statusAktifKuliah);
        System.out.println("Alamat Rumah      : " + alamatRumah);
        System.out.println("Jumlah SKS        : " + jumlahSksDiambil);
    }
}