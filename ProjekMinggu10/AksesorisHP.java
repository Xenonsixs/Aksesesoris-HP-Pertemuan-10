public class AksesorisHP {
    private String namaProduk;
    private final String jenis;
    private int jumlah;
    private final double harga;

    public AksesorisHP(String jenis, double harga) {
        this.jenis = jenis;
        this.harga = harga;
    }

    public void setData(String namaProduk, int jumlah) {
        if (namaProduk == null || namaProduk.trim().isEmpty()
                || jumlah <= 0) {
            throw new IllegalArgumentException("Data tidak valid!");
        }

        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
    }

    // Method untuk Polymorphism
    public void tampilkanLayanan() {
        System.out.println("Layanan aksesoris HP.");
    }

    public void cetakStruk() {
        double subtotal = harga * jumlah;
        double diskon = subtotal >= 200000 ? subtotal * 0.10 : 0;
        double total = subtotal - diskon;

        System.out.println("\n===== STRUK AKSESORIS HP =====");
        System.out.println("Nama Pembeli : " + namaProduk);
        System.out.println("Jenis Produk : " + jenis);
        System.out.println("Jumlah       : " + jumlah);
        System.out.printf("Harga        : Rp %,.0f%n", harga);
        System.out.printf("Subtotal     : Rp %,.0f%n", subtotal);
        System.out.printf("Diskon       : Rp %,.0f%n", diskon);
        System.out.printf("Total        : Rp %,.0f%n", total);
        System.out.println("==============================");
    }
}
