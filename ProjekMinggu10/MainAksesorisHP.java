import java.util.Scanner;

public class MainAksesorisHP {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== TOKO AKSESORIS HP ===");
            System.out.print("Nama Pembeli: ");
            String nama = input.nextLine();

            System.out.println("\nPilih Produk:");
            System.out.println("1. Casing HP  - Rp 50.000");
            System.out.println("2. Charger HP - Rp 100.000");
            System.out.println("3. Headset    - Rp 75.000");
            System.out.print("Pilihan: ");

            if (!input.hasNextInt()) {
                System.out.println("Pilihan harus berupa angka!");
                return;
            }

            int pilihan = input.nextInt();
            AksesorisHP data;

            switch (pilihan) {
                case 1 -> data = new AksesorisCasing();
                case 2 -> data = new AksesorisCharger();
                case 3 -> data = new AksesorisHeadset();
                default -> {
                    System.out.println("Pilihan tidak valid!");
                    return;
                }
            }

            // Pemanggilan Polymorphism
            data.tampilkanLayanan();

            System.out.print("Jumlah pembelian: ");

                if (!input.hasNextInt()) {
                System.out.println("Jumlah harus berupa angka!");
                return;
            }

            int jumlah = input.nextInt();

            try {
                data.setData(nama, jumlah);
                data.cetakStruk();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
