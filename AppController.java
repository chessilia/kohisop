public class AppController {

    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.kumpulkanPesanan();

        double setelahPajak = PajakKalkulator.tampilRingkasanPajak(
            orderService.pesanan, 
            orderService.pesanan.daftarMenu, 
            orderService.pesanan.jumlah
        );

        if (setelahPajak <= 0) {
            System.out.println("Tidak ada transaksi untuk diproses.");
            return;
        }

        PembayaranService payment = new PembayaranService();
        payment.prosesPembayaran(setelahPajak);

        PaymentService muService = new PaymentService();
        double hasilFinal = muService.prosesKonversiValas(setelahPajak);

        System.out.println("\n====================");
        System.out.println("TOTAL AKHIR VALUTA ASING: " + hasilFinal);
        System.out.println("====================");
    }
}