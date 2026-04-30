import java.util.List;
import java.util.Map;

public class PajakKalkulator {

    public static double hitungPajakMinuman(double harga) {
        if (harga < 50) {
            return 0.0;
        } else if (harga <= 55) {
            return 0.08;
        } else {
            return 0.11;
        }
    }

    public static double hitungPajakMakanan(double harga) {
        if (harga > 50) {
            return 0.08;
        } else {
            return 0.11;
        }
    }

    public static double totalPajakItem(Menu menu, int qty) {
        double tarifPajak;

        if (menu instanceof Minuman) {
            tarifPajak = hitungPajakMinuman(menu.getHarga());
        } else if (menu instanceof Makanan) {
            tarifPajak = hitungPajakMakanan(menu.getHarga());
        } else {
            tarifPajak = 0.0;
        }

        double subtotal = menu.getHarga() * qty;
        return subtotal * tarifPajak;
    }

    public static void tampilDetailPajakItem(Menu menu, int qty) {
        double tarifPajak;
        String kategori;

        if (menu instanceof Minuman) {
            tarifPajak = hitungPajakMinuman(menu.getHarga());
            kategori = "Minuman";
        } else {
            tarifPajak = hitungPajakMakanan(menu.getHarga());
            kategori = "Makanan";
        }

        double subtotal = menu.getHarga() * qty;
        double pajak = subtotal * tarifPajak;
        int persen = (int) (tarifPajak * 100);

        System.out.printf("  [%s] %-35s x%d  Rp%-10.2f  Pajak %2d%%: Rp%.2f%n",
                kategori,
                menu.getNama(),
                qty,
                subtotal,
                persen,
                pajak);
    }

    public static double tampilRingkasanPajak(Pesanan pesanan, List<Menu> daftarMenu, Map<Menu, Integer> jumlahMap) {
        System.out.println("\n========== DETAIL PAJAK ==========");

        double totalPajakMinuman = 0;
        double totalPajakMakanan = 0;
        double totalSubtotalMinuman = 0;
        double totalSubtotalMakanan = 0;

        System.out.println("--- Minuman ---");
        for (Menu m : daftarMenu) {
            if (m instanceof Minuman) {
                int qty = jumlahMap.getOrDefault(m, 0);
                if (qty > 0) {
                    tampilDetailPajakItem(m, qty);
                    totalPajakMinuman += totalPajakItem(m, qty);
                    totalSubtotalMinuman += m.getHarga() * qty;
                }
            }
        }

        System.out.println("--- Makanan ---");
        for (Menu m : daftarMenu) {
            if (m instanceof Makanan) {
                int qty = jumlahMap.getOrDefault(m, 0);
                if (qty > 0) {
                    tampilDetailPajakItem(m, qty);
                    totalPajakMakanan += totalPajakItem(m, qty);
                    totalSubtotalMakanan += m.getHarga() * qty;
                }
            }
        }

        double totalSebelumPajak = totalSubtotalMinuman + totalSubtotalMakanan;
        double totalPajak = totalPajakMinuman + totalPajakMakanan;
        double totalDenganPajak = totalSebelumPajak + totalPajak;

        System.out.println("----------------------------------");
        System.out.printf("Total minuman (sebelum pajak) : Rp%.2f%n", totalSubtotalMinuman);
        System.out.printf("Total pajak minuman           : Rp%.2f%n", totalPajakMinuman);
        System.out.printf("Total makanan (sebelum pajak) : Rp%.2f%n", totalSubtotalMakanan);
        System.out.printf("Total pajak makanan           : Rp%.2f%n", totalPajakMakanan);
        System.out.println("----------------------------------");
        System.out.printf("Total pesanan (tanpa pajak)   : Rp%.2f%n", totalSebelumPajak);
        System.out.printf("Total pajak keseluruhan       : Rp%.2f%n", totalPajak);
        System.out.printf("Total pesanan (dengan pajak)  : Rp%.2f%n", totalDenganPajak);
        System.out.println("==================================");

        return totalDenganPajak;
    }
}