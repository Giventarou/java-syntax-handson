package Task3;
public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!
        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Masih muat di int, tapi rawan kalau lebih besar
        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // Kasus 3: Konversi Mata Uang
        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 15000.75;
        float dollar = (float) (rupiah / 15_000); // Presisi hilang
        System.out.println("Rupiah asli (double): " + rupiah);
        System.out.println("Hasil konversi ke dollar (float): " + dollar);

        // Kasus 4: Pengukuran Jarak GPS
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakAsli = 12345.678912345;
        float jarakFloat = (float) jarakAsli; // Data loss presisi
        System.out.println("Jarak asli (double): " + jarakAsli);
        System.out.println("Jarak setelah casting ke float: " + jarakFloat);

        // Kasus 5: Perhitungan Waktu dengan Milidetik
        System.out.println("\n5. Perhitungan Waktu:");
        long waktuMillis = 3_600_000_000L; // ~1000 jam
        int waktuInt = (int) waktuMillis; // Bisa overflow jika lebih besar
        System.out.println("Waktu asli (long): " + waktuMillis);
        System.out.println("Waktu setelah casting ke int: " + waktuInt);
    }
}

