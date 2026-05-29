import java.util.ArrayList;

public class GoDriveRentalSystem {

    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        daftarKendaraan = new ArrayList<>();
        seedData();
    }

    private void seedData() {
        daftarKendaraan.add(new Mobil("MBL01", "Pajero Sport",  500_000, 7));
        daftarKendaraan.add(new Mobil("MBL02", "Alphard", 1_000_000, 7));
        daftarKendaraan.add(new Mobil("MBL03", "Brio",     300_000, 5));
        daftarKendaraan.add(new Motor("MTR01", "Scoopy",     100_000, "Matic"));
        daftarKendaraan.add(new Motor("MTR02", "Beat",    80_000, "Matic"));
        daftarKendaraan.add(new Motor("MTR03", "Kawasaki Ninja",    90_000, "Manual"));
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: "
                + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("  (Belum ada kendaraan terdaftar)");
            return;
        }
        int no = 1;
        for (Kendaraan k : daftarKendaraan) {
            System.out.printf("%-3d", no++);
            k.tampilInfo();
        }
    }

    private Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }

    /**
      @param kode      
      @param lamaSewa 
      @param isVIP 
      @throws KendaraanTidakTersediaException 
     */
    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP)
            throws KendaraanTidakTersediaException {

            Kendaraan k = cariKendaraan(kode);

        if (k == null || !k.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                    "Kendaraan dengan kode " + kode
                    + " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        double biayaDasar       = lamaSewa * k.getHargaSewaPerHari();
        double biayaTambahan    = 0;
        String labelTambahan    = "";

        if (k instanceof Mobil mobil) {
            biayaTambahan = mobil.getBiayaTambahanKursi();
            if (biayaTambahan > 0) {
                labelTambahan = String.format("Tambahan Kursi (>5): Rp %,.0f", biayaTambahan);
            }
        } else if (k instanceof Motor motor) {
            biayaTambahan = motor.getBiayaAsuransi(lamaSewa);
            if (biayaTambahan > 0) {
                labelTambahan = String.format("Asuransi Matic (%d hari): Rp %,.0f", lamaSewa, biayaTambahan);
            }
        }

        double subtotal    = biayaDasar + biayaTambahan;
        double diskonVIP   = 0;
        double diskonLama  = 0;

        // Diskon Member VIP 10%
        if (isVIP) {
            diskonVIP = subtotal * 0.10;
        }

        // Diskon sewa > 7 hari (5%)
        if (lamaSewa > 7) {
            diskonLama = subtotal * 0.05;
        }

        double totalBiaya = subtotal - diskonVIP - diskonLama;

        // Ubah status kendaraan
        k.setTersedia(false);

        // Detail transaksi
        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("%-22s : %s (%s)%n", "Unit", k.getNamaKendaraan(), k.getKodeKendaraan());
        System.out.printf("%-22s : %d hari%n", "Lama Sewa", lamaSewa);
        System.out.printf("%-22s : Rp %,.0f%n", "Biaya Dasar Harian", biayaDasar);

        if (!labelTambahan.isEmpty()) {
            System.out.println(labelTambahan);
        }

        if (diskonVIP > 0) {
            System.out.printf("Diskon Member VIP (10%%): -Rp %,.0f%n", diskonVIP);
        }
        if (diskonLama > 0) {
            System.out.printf("Diskon Sewa >7 Hari (5%%): -Rp %,.0f%n", diskonLama);
        }

        System.out.println("------------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f%n", totalBiaya);
    }

    /**
     @param kode
     */
    public void kembalikanKendaraan(String kode) {
        Kendaraan k = cariKendaraan(kode);

        if (k == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        if (k.isTersedia()) {
            System.out.println("[ERROR] Kendaraan " + k.getNamaKendaraan()
                    + " (" + kode + ") tidak sedang dalam status disewa.");
            return;
        }

        k.setTersedia(true);
        System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan()
                + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
    }
}