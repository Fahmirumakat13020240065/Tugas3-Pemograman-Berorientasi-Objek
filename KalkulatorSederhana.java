/*
Nama : Fahmi Rumakat
Nim : 13020240065
Tgl Dan Waktu : 19, 15.30
*/


import java.util.Scanner;

public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double angka1, angka2, hasil;
        char operator, lagi = 'y';

        do {
            System.out.print("Angka 1 : ");
            angka1 = input.nextDouble();

            System.out.print("Angka 2 : ");
            angka2 = input.nextDouble();

            System.out.print("Operator : ");
            operator = input.next().charAt(0);

            hasil = 0;

            switch (operator) {
                case '+':
                    hasil = angka1 + angka2;
                    break;
                case '-':
                    hasil = angka1 - angka2;
                    break;
                case '*':
                    hasil = angka1 * angka2;
                    break;
                case '/':
                    if (angka2 == 0) {
                        System.out.println("Error: pembagian dengan nol!");
                    } else {
                        hasil = angka1 / angka2;
                    }
                    break;
                default:
                    System.out.println("Operator tidak dikenali");
                    break;
            }

            // Format output 2 angka di belakang koma
            System.out.printf("Hasil: %.2f %c %.2f = %.2f\n", angka1, operator, angka2, hasil);

            System.out.print("\nHitung lagi? (y/n): ");
            lagi = input.next().charAt(0);
            System.out.println();

        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("Program selesai.");
        input.close();
    }
}