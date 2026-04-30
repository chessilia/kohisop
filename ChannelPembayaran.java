import java.util.Scanner;

// ── Interface channel pembayaran 
interface PaymentChannel {
    String getNama();
    double getDiskon();
    double getAdminFee();

    default double applyTo(double totalIDR) {
        return totalIDR * (1 - getDiskon()) + getAdminFee();
    }
}

// ── Implementasi: Tunai 
class Tunai implements PaymentChannel {
    public String getNama()     { return "Tunai"; }
    public double getDiskon()   { return 0.00; }
    public double getAdminFee() { return 0.00; }
}

// ── Implementasi: QRIS 
class QRIS implements PaymentChannel {
    public String getNama()     { return "QRIS"; }
    public double getDiskon()   { return 0.05; }
    public double getAdminFee() { return 0.00; }
}

// ── Implementasi: eMoney 
class EMoney implements PaymentChannel {
    public String getNama()     { return "eMoney"; }
    public double getDiskon()   { return 0.07; }
    public double getAdminFee() { return 20.00; }
}

// ── Service class — semua method bagian 3 
class PembayaranService {

    Scanner sc = new Scanner(System.in);

    public void prosesPembayaran(double totalDenganPajak) {

        // 1. Pilih channel
        PaymentChannel channel = pilihChannel();
        if (channel == null) {
            System.out.println("Pesanan dibatalkan.");
            return;
        }

        // 2. Hitung grand total
        double grandTotal = hitungGrandTotal(channel, totalDenganPajak);

        // 3. Input saldo (khusus non-tunai)
        double saldo = 0;
        if (!(channel instanceof Tunai)) {
            Double inputSaldo = inputSaldo(channel, grandTotal);
            if (inputSaldo == null) {
                System.out.println("Pesanan dibatalkan.");
                return;
            }
            saldo = inputSaldo;
        }

        // 4. Tampil kuitansi bagian channel
        tampilKuitansiChannel(channel, totalDenganPajak, grandTotal, saldo);
    }

    // ── pilihChannel 
    public PaymentChannel pilihChannel() {
        System.out.println("\nPilih Channel Pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. QRIS (diskon 5%)");
        System.out.println("3. eMoney (diskon 7%, admin Rp 20)");

        while (true) {
            System.out.print("Pilihan (1/2/3, CC=batal): ");
            String input = sc.nextLine();

            if (input.equals("CC")) return null;
            if (input.equals("1"))  return new Tunai();
            if (input.equals("2"))  return new QRIS();
            if (input.equals("3"))  return new EMoney();

            System.out.println("Input tidak valid.");
        }
    }

    // ── hitungGrandTotal 
    public double hitungGrandTotal(PaymentChannel channel, double totalIDR) {
        return channel.applyTo(totalIDR);
        // = totalIDR * (1 - diskon) + adminFee
    }

    // ── inputSaldo 
    public Double inputSaldo(PaymentChannel channel, double grandTotal) {
        System.out.println("\nTotal yang harus dibayar: Rp" + grandTotal);

        while (true) {
            System.out.print("Masukkan saldo " + channel.getNama() + " (CC=batal): ");
            String input = sc.nextLine();

            if (input.equals("CC")) return null;

            try {
                double saldo = Double.parseDouble(input);

                if (saldo < 0) {
                    System.out.println("Saldo tidak boleh negatif.");
                } else if (saldo < grandTotal) {
                    System.out.println("Saldo tidak cukup. Butuh: Rp" + grandTotal);
                } else {
                    return saldo;
                }

            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid, masukkan angka.");
            }
        }
    }

    // ── tampilKuitansiChannel
    public void tampilKuitansiChannel(PaymentChannel channel, double totalSebelum,
                                       double grandTotal, double saldo) {
        double diskonAmt = totalSebelum * channel.getDiskon();
        double adminFee  = channel.getAdminFee();

        System.out.println("\n__ KUITANSI PEMBAYARAN __");
        System.out.println("Channel Pembayaran : " + channel.getNama());
        System.out.printf("Total + pajak      : Rp%.2f%n", totalSebelum);
        System.out.printf("Diskon (%.0f%%)       : Rp%.2f%n", channel.getDiskon() * 100, diskonAmt);
        if (adminFee > 0)
            System.out.printf("Biaya admin        : Rp%.2f%n", adminFee);
        System.out.printf("Grand Total        : Rp%.2f%n", grandTotal);

        if (!(channel instanceof Tunai)) {
            System.out.printf("Saldo anda         : Rp%.2f%n", saldo);
            System.out.printf("Sisa saldo         : Rp%.2f%n", saldo - grandTotal);
        }
    }
}
