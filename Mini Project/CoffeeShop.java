import java.util.Scanner;

public class CoffeeShop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan, jumlah;
        int harga = 0;
        int total;

        String namaMinuman = "";

        System.out.println("=================================");
        System.out.println("       Etika Coffee");
        System.out.println("    SISTEM PEMESANAN MINUMAN");
        System.out.println("=================================");

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        System.out.println("\n========== MENU MINUMAN ==========");
        System.out.println("1. Espresso       - Rp20.000");
        System.out.println("2. Americano      - Rp25.000");
        System.out.println("3. Cappuccino     - Rp28.000");
        System.out.println("4. Cafe Latte     - Rp28.000");
        System.out.println("5. Matcha Latte   - Rp30.000");
        System.out.println("==================================");

        System.out.print("Pilih menu (1-5): ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                namaMinuman = "Espresso";
                harga = 20000;
                break;
            case 2:
                namaMinuman = "Americano";
                harga = 25000;
                break;
            case 3:
                namaMinuman = "Cappuccino";
                harga = 28000;
                break;
            case 4:
                namaMinuman = "Cafe Latte";
                harga = 28000;
                break;
            case 5:
                namaMinuman = "Matcha Latte";
                harga = 30000;
                break;
            default:
                System.out.println("Pilihan menu tidak tersedia!");
                input.close();
                return;
        }

        System.out.print("Masukkan jumlah pesanan: ");
        jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan tidak valid!");
            input.close();
            return;
        }

        total = harga * jumlah;

        System.out.println("\n=================================");
        System.out.println("          STRUK PEMESANAN");
        System.out.println("=================================");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Nama Minuman   : " + namaMinuman);
        System.out.println("Harga Minuman  : Rp" + harga);
        System.out.println("Jumlah Pesanan : " + jumlah);
        System.out.println("---------------------------------");
        System.out.println("Total Bayar    : Rp" + total);
        System.out.println("=================================");
        System.out.println("Terima kasih telah memesan!");
        System.out.println("Silakan datang kembali.");

        input.close();
    }
}