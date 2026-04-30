public class AppController {

    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.kumpulkanPesanan();

        double setelahPajak = 15000.0;

        PembayaranService payment = new PembayaranService();
        payment.prosesPembayaran(setelahPajak);

        PaymentService muService = new PaymentService();
        double hasilFinal = muService.prosesKonversiValas(setelahPajak);

        System.out.println("\n====================");
        System.out.println("TOTAL AKHIR VALUTA ASING: " + hasilFinal);
        System.out.println("====================");
    }
}