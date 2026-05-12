public class Programmer extends Karyawan {
    double gajiPokok;

    public Programmer(String nama, double gajiPokok) {
        this.gajiPokok = gajiPokok;
        super(nama);
    }

    @Override
    public double hitungGaji() {
        return gajiPokok;
    }

}
