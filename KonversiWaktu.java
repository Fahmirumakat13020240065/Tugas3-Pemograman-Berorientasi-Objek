/*
Nama : Fahmi Rumakat
Nim : 13020240065
Tgl Dan Waktu : 19, 15.36
*/


import java.util.Scanner;

public class KonversiWaktu {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        long totalDetik;

        System.out.print("Masukkan total detik: ");
        totalDetik = input.nextLong();
        
        long detikSekarang = totalDetik % 60;
        long totalMenit = totalDetik / 60;
        long menitSekarang = totalMenit % 60;
        long totalJam = totalMenit / 60;
        long jamSekarang = totalJam % 24;
        
        System.out.println("\nTotal detik: " + totalDetik);
        System.out.println("====================");
        System.out.printf("Waktu: %02d:%02d:%02d\n", jamSekarang, menitSekarang, detikSekarang);
        System.out.println("====================\n");

        System.out.println("Total Detik    : " + totalDetik);
        System.out.println("detikSaat ini  : " + detikSekarang);
        System.out.println("menitSaat ini  : " + menitSekarang);
        System.out.println("jamSaat ini    : " + jamSekarang);
        
        System.out.println("\n--- Contoh lain ---");
        
        long contoh1 = 3661;
        System.out.println("Input : " + contoh1);
        System.out.printf("Output: %02d:%02d:%02d\n",
                (contoh1 / 3600) % 24,
                (contoh1 / 60) % 60,
                contoh1 % 60);
        
        long contoh2 = 86400;
        System.out.println("\nInput : " + contoh2);
        System.out.printf("Output: %02d:%02d:%02d (tepat 1 hari)\n",
                (contoh2 / 3600) % 24,
                (contoh2 / 60) % 60,
                contoh2 % 60);
    }
}