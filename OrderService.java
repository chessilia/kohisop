import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

abstract class Menu {
    private String kode;
    private String nama;
    private double harga;

    public Menu(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public abstract void tampil();
}

class Makanan extends Menu {
    public Makanan(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public void tampil() {
        System.out.println("[Makanan] " + getKode() + " - " + getNama() + " : Rp" + getHarga());
    }
}

class Minuman extends Menu {
    public Minuman(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public void tampil() {
        System.out.println("[Minuman] " + getKode() + " - " + getNama() + " : Rp" + getHarga());
    }
}

class Pesanan {
    private List<Menu> daftarMenu;
    private Map<Menu, Integer> jumlah;

    public Pesanan() {
        this.daftarMenu = new ArrayList<>();
        this.jumlah = new HashMap<>();
    }

    public void tambahMenu(Menu menu, int qty) {
        if (!daftarMenu.contains(menu)) {
            daftarMenu.add(menu);
            jumlah.put(menu, qty);
        } else {
            jumlah.put(menu, jumlah.get(menu) + qty);
        }
    }

    public double getTotal() {
        double total = 0;
        for (Menu menu : daftarMenu) {
            total += menu.getHarga() * jumlah.get(menu);
        }
        return total;
    }

    public void tampilPesanan() {
        System.out.println("Detail Pesanan:");
        for (Menu menu : daftarMenu) {
            int qty = getJumlah(menu);
            double subtotal = menu.getHarga() * qty;
            System.out.println("- " + menu.getNama() + " (x" + qty + ") : Rp" + subtotal);
        }
        System.out.println("-------------------------");
        System.out.println("Total Bayar : Rp" + getTotal());
    }

    public int getJumlah(Menu menu) {
        return jumlah.getOrDefault(menu, 0);
    }
}

public class OrderService {
    private List<Menu> listMenuTersedia;
    private Pesanan pesananAktif;
    private Scanner scanner;

    public OrderService() {
        listMenuTersedia = new ArrayList<>();
        pesananAktif = new Pesanan();
        scanner = new Scanner(System.in);

        listMenuTersedia.add(new Makanan("M01", "Nasi Goreng", 15000));
        listMenuTersedia.add(new Makanan("M02", "Bakmi", 12000));
        listMenuTersedia.add(new Minuman("D01", "Es Teh", 5000));
        listMenuTersedia.add(new Minuman("D02", "Kopi", 8000));
    }

    public void kumpulkanPesanan() {
        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\nDaftar Menu Tersedia:");
            for (Menu menu : listMenuTersedia) {
                menu.tampil();
            }

            Menu menuDipilih = inputKode();
            if (menuDipilih != null) {
                int qty = inputJumlah(menuDipilih);
                if (validasiJumlah(menuDipilih, qty)) {
                    pesananAktif.tambahMenu(menuDipilih, qty);
                    System.out.println("Berhasil ditambahkan ke pesanan.");
                }
            }

            System.out.print("\nApakah ada pesanan tambahan? (y/n): ");
            String konfirmasi = scanner.nextLine();
            if (konfirmasi.equalsIgnoreCase("n")) {
                lanjut = false;
            }
        }
        prosesPesanan();
    }

    public Menu inputKode() {
        System.out.print("\nMasukkan kode menu: ");
        String kode = scanner.nextLine();
        
        if (validasiKode(kode)) {
            for (Menu menu : listMenuTersedia) {
                if (menu.getKode().equalsIgnoreCase(kode)) {
                    return menu;
                }
            }
        }
        System.out.println("Kode menu tidak valid!");
        return null;
    }

    public int inputJumlah(Menu menu) {
        System.out.print("Masukkan jumlah pesanan untuk " + menu.getNama() + ": ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public boolean validasiKode(String kode) {
        for (Menu menu : listMenuTersedia) {
            if (menu.getKode().equalsIgnoreCase(kode)) {
                return true;
            }
        }
        return false;
    }

    public boolean validasiJumlah(Menu menu, int qty) {
        if (qty > 0) {
            return true;
        }
        System.out.println("Jumlah harus lebih dari 0!");
        return false;
    }

    public void prosesPesanan() {
        System.out.println("\nproses pesanan...");
        pesananAktif.tampilPesanan();
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.kumpulkanPesanan();
    }
}