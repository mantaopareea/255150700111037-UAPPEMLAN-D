import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GoDriveRentalSystem system = new GoDriveRentalSystem();

    public static void main(String[] args) {

        tampilkanHeader();

        boolean running = true;

        while (running) {

            tampilkanMenu();
            int pilihan = bacaPilihan();

            switch (pilihan) {

                case 1 -> menuTambahKendaraan();

                case 2 -> {
                    System.out.println("\n========== DAFTAR ARMADA ==========");
                    system.tampilkanDaftarKendaraan();
                }

                case 3 -> menuSewa();

                case 4 -> menuKembalikan();

                case 5 -> {
                    System.out.println("\n========================================");
                    System.out.println(" Terima kasih telah menggunakan");
                    System.out.println("     GoDrive Rental System");
                    System.out.println("========================================");
                    running = false;
                }

                default -> tampilkanError("Pilihan hanya 1 - 5");
            }
        }

        scanner.close();
    }

    // HEADER
    private static void tampilkanHeader() {

        System.out.println("========================================");
        System.out.println("       GO DRIVE RENTAL SYSTEM           ");
        System.out.println("    Rental Mobil & Motor Terpercaya     ");
        System.out.println("========================================");
    }

    // MENU
    private static void tampilkanMenu() {

        System.out.println("\n=============== MENU ===============");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
        System.out.println("====================================");
        System.out.print("Pilih menu >> ");
    }


    // MENU TAMBAH
    private static void menuTambahKendaraan() {

        System.out.println("\n========== TAMBAH KENDARAAN ==========");

        System.out.print("Jenis Kendaraan [mobil/motor] : ");
        String jenis = scanner.nextLine().trim().toLowerCase();

        System.out.print("Kode Kendaraan               : ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Nama Kendaraan               : ");
        String nama = scanner.nextLine().trim();

        double harga;

        try {

            System.out.print("Harga Sewa / Hari            : ");
            harga = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            tampilkanError("Harga tidak valid");
            return;
        }

        switch (jenis) {
            case "mobil" -> {
                try {

                    System.out.print("Jumlah Kursi                 : ");
                    int kursi = Integer.parseInt(scanner.nextLine().trim());
                    system.tambahKendaraan(
                            new Mobil(kode, nama, harga, kursi)
                    );
                    tampilkanSukses("Mobil berhasil ditambahkan");
                } catch (NumberFormatException e) {
                    tampilkanError("Jumlah kursi tidak valid");
                }
            }

            case "motor" -> {

                System.out.print("Jenis Transmisi              : ");
                String transmisi = scanner.nextLine().trim();

                system.tambahKendaraan(
                        new Motor(kode, nama, harga, transmisi)
                );
                tampilkanSukses("Motor berhasil ditambahkan");
            }

            default -> tampilkanError(
                    "Gunakan jenis 'mobil' atau 'motor'"
            );
        }
    }

    // MENU SEWA
    private static void menuSewa() {
        System.out.println("\n============= SEWA KENDARAAN =============");
        System.out.print("Kode Kendaraan : ");
        String kode = scanner.nextLine().trim().toUpperCase();

        int durasi;

        try {
            System.out.print("Durasi Sewa    : ");
            durasi = Integer.parseInt(scanner.nextLine().trim());

            if (durasi <= 0) {
                tampilkanError("Durasi harus lebih dari 0");
                return;
            }

        } catch (NumberFormatException e) {
            tampilkanError("Durasi tidak valid");
            return;
        }

        System.out.print("Member VIP? [y/n] : ");
        String vipInput = scanner.nextLine().trim().toLowerCase();

        boolean isVIP = vipInput.equals("y");

        try {
            system.sewaKendaraan(kode, durasi, isVIP);
            tampilkanSukses("Penyewaan berhasil");
        } catch (KendaraanTidakTersediaException e) {
            tampilkanError(e.getMessage());
        }
    }

    // MENU KEMBALIKAN
     private static void menuKembalikan() {

        System.out.println("\n========== KEMBALIKAN KENDARAAN ==========");
        System.out.print("Kode Kendaraan : ");
        String kode = scanner.nextLine().trim().toUpperCase();
        system.kembalikanKendaraan(kode);
        tampilkanSukses("Kendaraan berhasil dikembalikan");
    }

    // HELPER
    private static int bacaPilihan() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void tampilkanError(String pesan) {
        System.out.println("\n[ ERROR ] " + pesan);
    }

    private static void tampilkanSukses(String pesan) {
        System.out.println("\n[ SUCCESS ] " + pesan);
    }
}