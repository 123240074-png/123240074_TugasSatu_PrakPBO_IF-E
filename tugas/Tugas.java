package tugas;

import java.util.Scanner;

public class Tugas {

    private static boolean kodeSudahAda(Tiket[] daftarTiket, int jumlahTiket, String kode) {
        for (int i = 0; i < jumlahTiket; i++) {
            if (daftarTiket[i].getKodeTiket().equals(kode)) {
                return true;
            }
        }
        return false;
    }

    private static boolean waktuValid(String waktu) {
        if (!waktu.matches("\\d{2}:\\d{2}")) return false;
        int jam = Integer.parseInt(waktu.substring(0, 2));
        int menit = Integer.parseInt(waktu.substring(3, 5));
        return jam >= 0 && jam <= 23 && menit >= 0 && menit <= 59;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Tiket[] daftarTiket = new Tiket[100];
            int jumlahTiket = 0;
            int inputKe = 1;
            
            System.out.println("=== TERMINAL LOKET OOP TIX ===");
            
            while (true) {
                System.out.println("\n--- Input Tiket Ke-" + inputKe + " ---");
                
                try {
                    System.out.print("Kode Booking (Awali 'TIX') : ");
                    String kode = sc.nextLine().trim();
                    
                    if (kodeSudahAda(daftarTiket, jumlahTiket, kode)) {
                        System.out.println("[DITOLAK] Kode booking '" + kode + "' sudah digunakan.");
                        System.out.print("\nCetak tiket lain? (y/n): ");
                        if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
                        continue;
                    }
                    
                    System.out.print("Tanggal (DD/MM/YYYY)       : ");
                    String tanggal = sc.nextLine().trim();
                    
                    System.out.print("Waktu Keberangkatan (HH:MM): ");
                    String waktu = sc.nextLine().trim();
                    
                    if (!waktuValid(waktu)) {
                        System.out.println("[DITOLAK] Format waktu tidak valid. Gunakan HH:MM (contoh: 08:30).");
                        System.out.print("\nCetak tiket lain? (y/n): ");
                        if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
                        continue;
                    }
                    
                    System.out.print("Stasiun Tujuan             : ");
                    String stasiun = sc.nextLine().trim();
                    
                    System.out.print("Harga Dasar (Rp)           : ");
                    String hargaStr = sc.nextLine().trim();
                    double harga = Double.parseDouble(hargaStr);
                    
                    System.out.print("Kelas (1=Eko, 2=Eks, 3=Lux): ");
                    String kelasStr = sc.nextLine().trim();
                    int kelas = Integer.parseInt(kelasStr);
                    
                    Jadwal jadwal = new Jadwal(tanggal, waktu, stasiun);
                    Tiket tiket = null;
                    
                    switch (kelas) {
                        case 1 -> tiket = new TiketEko(kode, jadwal, harga);
                        case 2 -> tiket = new TiketEks(kode, jadwal, harga);
                        case 3 -> tiket = new TiketLux(kode, jadwal, harga);
                        default -> {
                            System.out.println("[ERROR SISTEM] Kelas tidak valid! Pilih 1, 2, atau 3.");
                            System.out.print("\nCetak tiket lain? (y/n): ");
                            if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
                            continue;
                        }
                    }
                    
                    if (jumlahTiket < 100) {
                        daftarTiket[jumlahTiket] = tiket;
                        jumlahTiket++;
                        System.out.println("[INFO] Tiket berhasil diterbitkan.");
                        inputKe++;
                    } else {
                        System.out.println("[INFO] Kapasitas antrian penuh (100 tiket).");
                    }
                    
                } catch (DataTiketInvalidException e) {
                    System.out.println("[DITOLAK] " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR SISTEM] Input harga/kelas harus berupa angka!");
                } catch (Exception e) {
                    System.out.println("[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
                }
                
                System.out.print("\nCetak tiket lain? (y/n): ");
                String lanjut = sc.nextLine().trim();
                if (!lanjut.equalsIgnoreCase("y")) {
                    break;
                }
            }
            
            System.out.println("\n========================================");
            System.out.println("           REKAPITULASI TIKET");
            System.out.println("========================================");
            
            if (jumlahTiket == 0) {
                System.out.println("Belum ada tiket yang diterbitkan.");
            } else {
                for (int i = 0; i < jumlahTiket; i++) {
                    Tiket t = daftarTiket[i];
                    System.out.println("Kode Booking : " + t.getKodeTiket());
                    System.out.println("Jadwal       : " + t.getJadwal().getInfoJadwal());
                    System.out.println("Total Harga  : Rp " + t.hitungHarga());
                    if (t instanceof LayananEksklusif layananEksklusif) {
                        System.out.println("Fasilitas    : " + layananEksklusif.getFasilitasTambahan());
                    }
                    System.out.println("----------------------------------------");
                }
            }
            
            System.out.println("Sesi loket diakhiri.");
            System.out.println("=== TERIMA KASIH TELAH MENGGUNAKAN OOP TIX ===");
        }
    }
}