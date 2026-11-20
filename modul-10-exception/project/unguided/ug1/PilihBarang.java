package unguided.ug1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PilihBarang {
    public static void main(String[] args) {
        String[] daftarBarang = {"Buku", "Pulpen", "Penghapus"};

        System.out.print("Daftar Barang: ");
        for (int i = 0; i < daftarBarang.length; i++) {
            System.out.print("[" + i + "] " + daftarBarang[i]);
            if (i < daftarBarang.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nomor barang (0-2): ");

        try {
            int indeks = sc.nextInt();
            System.out.println("Barang terpilih: " + daftarBarang[indeks]);
        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa angka bulat.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Nomor barang tidak tersedia (pilih 0-2).");
        }

        System.out.println("Proses pemilihan barang selesai.");
        sc.close();
    }
}
