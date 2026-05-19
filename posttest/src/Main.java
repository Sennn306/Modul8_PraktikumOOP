public class Main {
    public static void main(String[] args) {
        PengirimanDarat darat = new PengirimanDarat("DRT-001", 50, 100, "Tronton");
        darat.updateStatus("Sedang di jalan tol Cipali");

        PengirimanUdara udara = new PengirimanUdara("UDR-999", 10, 800, "GA-123", 5000000);
        udara.updateStatus("Transit di Bandara Soekarno-Hatta");

        LayananPengiriman[] daftar = new LayananPengiriman[2];
        daftar[0] = darat;
        daftar[1] = udara;

        for (int i = 0; i < daftar.length; i++) {
            daftar[i].cetakResi();

            LacakKargo lacak = (LacakKargo) daftar[i];
            System.out.println("Lokasi Terakhir: " + lacak.cekLokasiTerakhir());

            double ongkosDasar = daftar[i].hitungOngkosKirim();
            double totalTagihan = ongkosDasar;

            if (daftar[i] instanceof Asuransi) {
                Asuransi asuransi = (Asuransi) daftar[i];
                asuransi.cetakPolis();
                double premi = asuransi.hitungPremi(((PengirimanUdara) daftar[i]).getNilaiBarang());
                totalTagihan += premi;
            }

            System.out.println("Total Tagihan: Rp " + totalTagihan);
            System.out.println("----------------------------------------");
        }
    }
}