public class Mobil extends Kendaraan {

    private int jumlahKursi;

    public Mobil(String kode, String nama, double harga, int jumlahKursi) {
        super(kode, nama, harga);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi() {
        return jumlahKursi;
    }

    public void setJumlahKursi(int jumlah) {
        this.jumlahKursi = jumlah;
    }

    @Override
    public void tampilInfo() {
        String status = isTersedia ? "Tersedia" : "Disewa";
        System.out.printf("[MOBIL] Kode: %-5s | Nama: %-16s | Kursi: %d | Tarif: Rp%,.0f/hari | Status: %s%n",
                kodeKendaraan, namaKendaraan, jumlahKursi, hargaSewaPerHari, status);
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa) {
        double biayaDasar = lamaSewa * hargaSewaPerHari;
        if (jumlahKursi > 5) {
            biayaDasar += 50_000;
        }
        return biayaDasar;
    }

    public double getBiayaTambahanKursi() {
        return jumlahKursi > 5 ? 50_000 : 0;
    }
}