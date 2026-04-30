import java.util.Scanner;

interface MataUang {
    double convert(double idr);
    String getNama();
}

class USD implements MataUang {
    public double convert(double idr) {
        return idr / 15000.0;
    }
    public String getNama() {
        return "USD";
    }
}

class JPY implements MataUang {
    public double convert(double idr) {
        return idr * 10.0;
    }
    public String getNama() {
        return "JPY";
    }
}

class MYR implements MataUang {
    public double convert(double idr) {
        return idr / 4000.0;
    }
    public String getNama() {
        return "MYR";
    }
}

class EUR implements MataUang {
    public double convert(double idr) {
        return idr / 16000.0;
    }
    public String getNama() {
        return "EUR";
    }
}

class PaymentService {
    @SuppressWarnings("resource")
    public double prosesKonversiValas(double totalIDR) {
        Scanner input = new Scanner(System.in);
        MataUang mataUang = null;

        while (true) {
            System.out.print("\nPilih mata uang (USD/JPY/MYR/EUR): ");
            if (!input.hasNext()) break;
            String pilihan = input.next();

            if (pilihan.equalsIgnoreCase("USD")) {
                mataUang = new USD();
                break;
            } else if (pilihan.equalsIgnoreCase("JPY")) {
                mataUang = new JPY();
                break;
            } else if (pilihan.equalsIgnoreCase("MYR")) {
                mataUang = new MYR();
                break;
            } else if (pilihan.equalsIgnoreCase("EUR")) {
                mataUang = new EUR();
                break;
            } else {
                System.out.println("Input tidak valid, coba lagi.");
            }
        }

        double hasil = mataUang.convert(totalIDR);
        System.out.printf("Konversi ke %s berhasil.%n", mataUang.getNama());
        return hasil;
    }
}

public class MataUangController {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.prosesKonversiValas(15000);
    }
}