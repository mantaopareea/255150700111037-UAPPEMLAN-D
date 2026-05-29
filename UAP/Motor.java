public class Motor extends Kendaraan {

    private String jenisTransmisi;

    public Motor(String kode, String nama, double harga, String jenisTransmisi) {
        super(kode, nama, harga);
        this.jenisTransmisi = jenisTransmisi;
    }

    public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    public void setJenisTransmisi(String jenis) {
        this.jenisTransmisi = jenis;
    }

    @Override
    public void tampilInfo() {
        String status = isTersedia ? "Tersedia" : "Disewa";
        System.out.printf("[MOTOR] Kode: %-5s | Nama: %-16s | Transmisi: %-6s | Tarif: Rp%,.0f/hari | Status: %s%n",
                kodeKendaraan, namaKendaraan, jenisTransmisi, hargaSewaPerHari, status);
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa) {
        double biayaDasar = lamaSewa * hargaSewaPerHari;
        if (jenisTransmisi.equalsIgnoreCase("Matic")) {
            biayaDasar += 10_000 * lamaSewa;
        }
        return biayaDasar;
    }

    public double getBiayaAsuransi(int lamaSewa) {
        return jenisTransmisi.equalsIgnoreCase("Matic") ? 10_000 * lamaSewa : 0;
    }
}