// ========================================================
// LANGKAH 2A: KELAS INDUK (BANK) & METHOD OVERLOADING
// ========================================================
class Bank {
    
    // Variasi 1: Transfer sesama bank (2 parameter)
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " (Sesama Bank) BERHASIL.");
    }

    // Variasi 2: Transfer beda bank (3 parameter)
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ") BERHASIL.");
    }

    // Variasi 3: Transfer dengan berita (4 parameter)
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ") dengan berita: '" + berita + "' BERHASIL.");
    }

    // Suku bunga standar awal
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }
}

// ========================================================
// LANGKAH 2B: KELAS TURUNAN & METHOD OVERRIDING (SOAL 2)
// ========================================================

// Subclass BankBNI
class BankBNI extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah : 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Bonus Challenge: Cek apakah bank tujuan berbeda untuk menentukan biaya admin
        int biayaTransfer = bankTujuan.equalsIgnoreCase("BNI") ? 0 : 6500;
        int totalTagihan = jumlah + biayaTransfer;
        
        System.out.println("[BNI] Mengirim ke " + bankTujuan + " (" + rekeningTujuan + ") Sejumlah: Rp" + jumlah);
        if (biayaTransfer > 0) {
            System.out.println("--> Dikenakan biaya admin antar bank: Rp" + biayaTransfer);
            System.out.println("--> Total saldo terpotong: Rp" + totalTagihan);
        }
        System.out.println("Status: BERHASIL\n");
    }
}

// Subclass BankBCA
class BankBCA extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah : 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Bonus Challenge: Menggunakan tarif BI-Fast Rp2.500 jika beda bank
        int biayaTransfer = bankTujuan.equalsIgnoreCase("BCA") ? 0 : 2500;
        int totalTagihan = jumlah + biayaTransfer;

        System.out.println("[BCA] Mengirim ke " + bankTujuan + " (" + rekeningTujuan + ") Sejumlah: Rp" + jumlah);
        if (biayaTransfer > 0) {
            System.out.println("--> Dikenakan biaya admin BI-Fast: Rp" + biayaTransfer);
            System.out.println("--> Total saldo terpotong: Rp" + totalTagihan);
        }
        System.out.println("Status: BERHASIL\n");
    }
}

// ========================================================
// LANGKAH 2C: KELAS UTAMA UNTUK PENGUJIAN (MAIN CLASS)
// ========================================================
public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== 1. PENGUJIAN METHOD OVERLOADING ===");
        Bank bankUmum = new Bank();
        bankUmum.transferUang(500000, "123456789"); // Panggil variasi 1
        bankUmum.transferUang(1000000, "987654321", "Mandiri"); // Panggil variasi 2
        bankUmum.transferUang(250000, "555666777", "BRI", "Uang Kas"); // Panggil variasi 3
        bankUmum.sukuBunga();
        
        System.out.println("\n=== 2. PENGUJIAN METHOD OVERRIDING & BONUS ===");
        
        // Tes Bank BNI
        BankBNI bni = new BankBNI();
        bni.sukuBunga();
        bni.transferUang(300000, "112233", "BNI"); // Sesama BNI (Admin 0)
        bni.transferUang(300000, "445566", "BCA"); // Beda Bank (Admin 6500)
        
        // Tes Bank BCA
        BankBCA bca = new BankBCA();
        bca.sukuBunga();
        bca.transferUang(200000, "778899", "BCA"); // Sesama BCA (Admin 0)
        bca.transferUang(200000, "332211", "BNI"); // Beda Bank (Admin 2500)
    }
}