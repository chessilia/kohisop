import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

abstract class Menu {
    private String kode;
    private String nama;
    private double harga;

    public Menu(String k, String n, double h) {
        kode = k;
        nama = n;
        harga = h;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public abstract void tampil();
}

class Minuman extends Menu {
    public Minuman(String k, String n, double h) {
        super(k, n, h);
    }
    
    public void tampil() {
        System.out.println(getKode() + " \t " + getNama() + " \t Rp" + getHarga());
    }
}

class Makanan extends Menu {
    public Makanan(String k, String n, double h) {
        super(k, n, h);
    }
    
    public void tampil() {
        System.out.println(getKode() + " \t " + getNama() + " \t Rp" + getHarga());
    }
}

class Pesanan {
    public List<Menu> daftarMenu = new ArrayList<Menu>();
    public Map<Menu, Integer> jumlah = new HashMap<Menu, Integer>();

    public void tambahMenu(Menu menu, int qty) {
        boolean ada = false;
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).getKode().equals(menu.getKode())) {
                ada = true;
            }
        }

        if (ada == false) {
            daftarMenu.add(menu);
            jumlah.put(menu, qty);
        } else {
            int stokLama = jumlah.get(menu);
            jumlah.put(menu, stokLama + qty);
        }
    }

    public double getTotal() {
        double total = 0.0;
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            total = total + (m.getHarga() * getJumlah(m));
        }
        return total;
    }

    public int getJumlah(Menu menu) {
        if (jumlah.get(menu) != null) {
            return jumlah.get(menu);
        }
        return 0; 
    }

    public void tampilPesanan() {
        System.out.println("---------------------------------------------");
        System.out.println("Kode \t Menu \t\t\t Kuantitas");
        System.out.println("---------------------------------------------");
        
        System.out.println("[Minuman]");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Minuman) {
                Menu m = daftarMenu.get(i);
                System.out.println(m.getKode() + " \t " + m.getNama() + " \t\t " + getJumlah(m));
            }
        }
        
        System.out.println("\n[Makanan]");
        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i) instanceof Makanan) {
                Menu m = daftarMenu.get(i);
                System.out.println(m.getKode() + " \t " + m.getNama() + " \t\t " + getJumlah(m));
            }
        }
        System.out.println("---------------------------------------------");
    }
}

public class OrderService { 
    Scanner sc = new Scanner(System.in);
    List<Menu> listMenu = new ArrayList<Menu>();
    Pesanan pesanan = new Pesanan();
    
    int countMinuman = 0;
    int countMakanan = 0;
    boolean batal = false;

    public void kumpulkanPesanan() {
        // Minuman
        listMenu.add(new Minuman("A1", "Caffe Latte", 46));
        listMenu.add(new Minuman("A2", "Cappucino", 46));
        listMenu.add(new Minuman("E1", "Caffe Americano", 37));
        listMenu.add(new Minuman("E2", "Caffe Mocha", 55));
        listMenu.add(new Minuman("E3", "Caramel Macchiato", 59));
        listMenu.add(new Minuman("E4", "Asian Dolce Latte", 55));
        listMenu.add(new Minuman("E5", "Double Shots Iced Shaken Espresso", 59));
        
        // Makanan
        listMenu.add(new Makanan("M1", "Petemania Pizza", 112));
        listMenu.add(new Makanan("M2", "Mie Rebus Super Mario", 35));
        listMenu.add(new Makanan("M3", "Ayam bakar Goreng Rebus Spesial", 72));
        listMenu.add(new Makanan("M4", "Soto Kambing Iga Guling", 124));
        listMenu.add(new Makanan("S1", "Singkong Bakar A La Carte", 37));
        listMenu.add(new Makanan("S2", "Ubi Cilembu Bakar Arang", 58));
        listMenu.add(new Makanan("S3", "Tempe Mendoan", 18));
        listMenu.add(new Makanan("S4", "Tahu Bakso Extra Telur", 28));

        System.out.println("__ DAFTAR MENU __");
        System.out.println("Kategori Minuman:");
        for(int i = 0; i < listMenu.size(); i++) {
            if(listMenu.get(i) instanceof Minuman) listMenu.get(i).tampil();
        }
        System.out.println("\nKategori Makanan:");
        for(int i = 0; i < listMenu.size(); i++) {
            if(listMenu.get(i) instanceof Makanan) listMenu.get(i).tampil();
        }

        boolean selesaiPilih = false;
        while (selesaiPilih == false) {
            Menu menuPilih = inputKode();
            
            if (batal == true) {
                System.out.println("Pesanan dibatalkan.");
                return;
            }
            
            if (menuPilih != null) {
                boolean sudahPesan = false;
                for(int i = 0; i < pesanan.daftarMenu.size(); i++) {
                    if(pesanan.daftarMenu.get(i).getKode().equals(menuPilih.getKode())) {
                        sudahPesan = true;
                    }
                }

                if(sudahPesan == true) {
                    System.out.println("Menu udah dipilih, masukin yg lain.");
                    continue; 
                }

                if (menuPilih instanceof Minuman) {
                    if (countMinuman >= 5) {
                        System.out.println("Error: Maksimal 5 jenis minuman!");
                        continue;
                    }
                    countMinuman++;
                } else if (menuPilih instanceof Makanan) {
                    if (countMakanan >= 5) {
                        System.out.println("Error: Maksimal 5 jenis makanan!");
                        continue;
                    }
                    countMakanan++;
                }
                
                pesanan.tambahMenu(menuPilih, 0); 
                System.out.println("Oke masuk! (Ketik 'DONE' kalau udah selesai)");
            } else {
                selesaiPilih = true;
            }
        }

        if (pesanan.daftarMenu.size() == 0) {
            System.out.println("Gak pesen apa-apa.");
            return;
        }

        System.out.println("\n__ INPUT JUMLAH PORSI __");
        // Iterate backwards to safely remove items during iteration
        for (int i = pesanan.daftarMenu.size() - 1; i >= 0; i--) {
            Menu m = pesanan.daftarMenu.get(i);
            
            boolean ok = false;
            while (ok == false) {
                pesanan.tampilPesanan();
                
                int qty = inputJumlah(m);
                
                if (batal == true) {
                    System.out.println("Pesanan dibatalkan.");
                    return;
                }
                
                if (validasiJumlah(m, qty) == true) {
                    // Jika qty = 0, hapus menu dari pesanan
                    if (qty == 0) {
                        pesanan.daftarMenu.remove(i);
                        pesanan.jumlah.remove(m);
                        // Kurangi counter sesuai tipe
                        if (m instanceof Minuman) {
                            countMinuman--;
                        } else if (m instanceof Makanan) {
                            countMakanan--;
                        }
                    } else {
                        pesanan.jumlah.put(m, qty);
                    }
                    ok = true; 
                }
            }
        }

        prosesPesanan();
    }

    public Menu inputKode() {
        System.out.print("\nMasukin kode menu (ketik 'DONE' kalo udah, 'CC' batal): ");
        String teks = sc.nextLine();
        teks = teks.trim();
        
        if (teks.equalsIgnoreCase("CC")) {
            batal = true;
            return null;
        }
        if (teks.equalsIgnoreCase("DONE")) {
            return null;
        }

        if (validasiKode(teks) == true) {
            for (int i = 0; i < listMenu.size(); i++) {
                if (listMenu.get(i).getKode().equalsIgnoreCase(teks)) {
                    return listMenu.get(i);
                }
            }
        } else {
            System.out.println("Error: Kode ga ada bang.");
        }
        
        return inputKode(); 
    }

    public int inputJumlah(Menu menu) {
        System.out.print("\nBerapa porsi " + menu.getNama() + "? (S/0 = skip, CC = batal, Enter = 1 porsi): ");
        String input = sc.nextLine();
        
        if (input.equalsIgnoreCase("CC")) {
            batal = true;
            return 0;
        }
        if (input.equalsIgnoreCase("S") || input.equals("0")) {
            System.out.println("Oke di skip.");
            return 0; 
        }
        if (input.equals("")) {
            return 1; 
        }

        int angka = -1;
        try {
            angka = Integer.parseInt(input);
        } catch (Exception e) { 
             System.out.println("Error: Masukin angka aja ya!");
             return -1; // Return -1 to indicate invalid input
        }
        return angka;
    }

    public boolean validasiKode(String kode) {
        boolean betul = false;
        for (int i = 0; i < listMenu.size(); i++) {
            if (listMenu.get(i).getKode().equalsIgnoreCase(kode)) {
                betul = true;
            }
        }
        return betul;
    }

    public boolean validasiJumlah(Menu menu, int qty) {
        if (qty < 0) {
            System.out.println("Error: Gak boleh minus pesennya!");
            return false;
        }
        
        if (menu instanceof Minuman && qty > 3) {
            System.out.println("Error: Minuman mentok 3 porsi doang.");
            return false;
        }
        if (menu instanceof Makanan && qty > 2) {
            System.out.println("Error: Makanan mentok 2 porsi doang.");
            return false;
        }
        return true;
    }

    public void prosesPesanan() {
        System.out.println("\n__ PESANAN FINAL __");
        pesanan.tampilPesanan();
        System.out.println("Total semuanya : Rp" + pesanan.getTotal());
        System.out.println("makasih ya");
    }

    public static void main(String[] args) {
        OrderService os = new OrderService();
        os.kumpulkanPesanan();
    }
}