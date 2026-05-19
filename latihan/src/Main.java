public class Main {
    public static void main(String[] args) {
        KartuKredit transaksiKartu = new KartuKredit("Agung santoso", 500000, "1234-5678-9012-3456");
        EWallet transaksiEWallet = new EWallet("Ujang markijang", 250000, "08123456789");
        
        Pembayaran[] daftarTransaksi = new Pembayaran[2];
        daftarTransaksi[0] = transaksiKartu;
        daftarTransaksi[1] = transaksiEWallet;
        
        
        for (int i = 0; i < daftarTransaksi.length; i++) {
            Pembayaran transaksi = daftarTransaksi[i];
            
            System.out.println("Transaksi ke-" + (i + 1));
            transaksi.tampilkanDetail();
            
            if (transaksi instanceof Keamanan) {
                Keamanan keamanan = (Keamanan) transaksi;
                boolean hasilAutentikasi = keamanan.autentikasi();
                
                if (hasilAutentikasi) {
                    transaksi.prosesPembayaran();
                }
            }
            
            System.out.println();
        }
        System.out.println("Transaksi selesai.");
    }
}