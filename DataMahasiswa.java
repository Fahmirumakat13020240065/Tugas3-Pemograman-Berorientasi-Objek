/*
Nama : Fahmi Rumakat
Nim : 13020240065
Tgl Dan Waktu : 19, 15.32
*/


import java.util.Scanner;

class Mahasiswa {
    String nama;
    String nim;
    int jumlahMK;
    double[] nilai;
    
    Mahasiswa(String nama, String nim, int jumlahMK) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahMK = jumlahMK;
        this.nilai = new double[jumlahMK];
    }
    
    void inputNilai(Scanner sc) {
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nilai MK ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextDouble();
        }
    }
    
    double hitungRataRata() {
        double total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += nilai[i];
        }
        return total / jumlahMK;
    }
    
    char tentukanGrade(double rata) {
        if (rata >= 85) return 'A';
        else if (rata >= 75) return 'B';
        else if (rata >= 60) return 'C';
        else return 'D';
    }
    
    String statusLulus(double rata) {
        return (rata >= 60) ? "LULUS" : "TIDAK LULUS";
    }
    
    void tampilRaport() {
        double rata = hitungRataRata();
        char grade = tentukanGrade(rata);
        String status = statusLulus(rata);

        System.out.println("\n=== LAPORAN MAHASISWA ===");
        System.out.println("Nama   : " + nama);
        System.out.println("NIM    : " + nim);
        System.out.println("Rata   : " + rata);
        System.out.println("Grade  : " + grade);
        System.out.println("Status : " + status);
    }
}

public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nama     : ");
        String nama = sc.nextLine();

        System.out.print("NIM      : ");
        String nim = sc.nextLine();

        System.out.print("Jml MK: ");
        int jumlahMK = sc.nextInt();
        
        Mahasiswa mhs = new Mahasiswa(nama, nim, jumlahMK);
        
        mhs.inputNilai(sc);
        
        mhs.tampilRaport();

        sc.close();
    }
}