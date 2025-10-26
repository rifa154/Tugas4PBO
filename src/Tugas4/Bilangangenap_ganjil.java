
package Tugas4;

import java.util.Scanner;

public class Bilangangenap_ganjil {
   public static void main (String[] Args) {
       Scanner input = new Scanner(System.in);
       
       System.out.print("Masukkan sebuah angka: ");
       int angka = input.nextInt();
       
       if(angka % 2 == 0) {
           System.out.println(angka + " adalah bilangan Genap");
       } else {
           System.out.println(angka + " adalah bilangan Ganjil");
       }
   }
}