
package Tugas4;

import java.util.Scanner;

public class Menghitung_Gaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String NIK, nama, status;
        int golongan, jumlahAnak;
        double gajiPokok = 0, tunjanganPasangan = 0, tunjanganAnak = 0, gajiBersih;

        System.out.print("Masukkan NIK: ");
        NIK = input.nextLine();
        System.out.print("Masukkan Nama: ");
        nama = input.nextLine();
        System.out.print("Masukkan Kode Golongan (1-4): ");
        golongan = input.nextInt();
        input.nextLine();
        System.out.print("Masukkan Status (Menikah/Belum menikah/Cerai): ");
        status = input.nextLine();
        System.out.print("Masukkan jumlah anak: ");
        jumlahAnak = input.nextInt();

        switch (golongan) {
            case 1: gajiPokok = 1200000; break;
            case 2: gajiPokok = 1500000; break;
            case 3: gajiPokok = 1750000; break;
            case 4: gajiPokok = 2000000; break;
            default: 
                System.out.println("Kode golongan tidak valid!");
                System.exit(0);
        }

        
        if (status.equalsIgnoreCase("Menikah") || status.equalsIgnoreCase("Menikah dan punya anak")) {
            tunjanganPasangan = 0.10 * gajiPokok;
        }

        tunjanganAnak = 0.05 * gajiPokok * jumlahAnak;

        gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;

        System.out.println("\n=========== RINCIAN GAJI ===========");
        System.out.println("NIK              : " + NIK);
        System.out.println("Nama             : " + nama);
        System.out.println("Gaji Pokok       : Rp " + gajiPokok);
        System.out.println("Tunjangan Pasangan : Rp " + tunjanganPasangan);
        System.out.println("Tunjangan Anak   : Rp " + tunjanganAnak);
        System.out.println("Gaji Bersih      : Rp " + gajiBersih);
    }
}