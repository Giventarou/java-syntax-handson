package Task2;
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        double hasilPenjumlahan = angka1 + angka2;
        double hasilPengurangan = angka1 - angka2;
        double hasilPerkalian = angka1 * angka2;
        double hasilPembagian = 0;
        Double hasilModulus = null;

        if (angka2 != 0) {
            hasilPembagian = angka1 / angka2;
            hasilModulus = angka1 % angka2;
        }

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + hasilPenjumlahan);
        System.out.println("Pengurangan : " + hasilPengurangan);
        System.out.println("Perkalian   : " + hasilPerkalian);
        if (angka2 != 0) {
            System.out.println("Pembagian   : " + hasilPembagian);
            System.out.println("Modulus     : " + hasilModulus);
        } else {
            System.out.println("Pembagian   : Tidak bisa (pembagi nol)");
            System.out.println("Modulus     : Tidak bisa (pembagi nol)");
        }

        scanner.close();
    }
}

