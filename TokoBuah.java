/*
Nama : Fahmi Rumakat
Nim : 13020240065
Tgl Dan Waktu : 19, 15.34
*/



import java.util.Scanner;

public class TokoBuah {

    public static void main(String[] args) {

        Buah[] katalog = new Buah[3];
        int pilih;
        int qty;
        double total = 0;

        Scanner input = new Scanner(System.in);

        katalog[0] = new Buah("Apel", 15000, 10);
        katalog[1] = new Buah("Jeruk", 12000, 8);
        katalog[2] = new Buah("Mangga", 20000, 5);
        
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + katalog[i].getInfo());
        }

        while (true) {

            System.out.print("\nPilih (0=stop): ");
            pilih = input.nextInt();

            if (pilih == 0) {
                break;
            }

            System.out.print("Jumlah(kg): ");
            qty = input.nextInt();

            if (katalog[pilih - 1].tersedia(qty)) {
                int subtotal = katalog[pilih - 1].hitungTotal(qty);
                total += subtotal;
                System.out.println("OK +Rp" + subtotal);
            } else {
                System.out.println("Stok tidak cukup!");
            }
        }

        System.out.println("\nTotal: Rp" + (int) total);
    }
}
class Buah {
    String nama;
    int harga;
    int stok;

    public Buah(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getInfo() {
        return nama + "    Rp " + harga + " (stok:" + stok + " kg)";
    }

    public boolean tersedia(int qty) {
        return qty <= stok;
    }

    public int hitungTotal(int qty) {
        return harga * qty;
    }
}