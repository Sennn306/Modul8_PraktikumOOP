public class Main {
    public static void main(String[] args) throws Exception {
        Programmer programmer1 = new Programmer("Arya", 10000000.0);
        
        System.out.println(programmer1.nama);
        System.out.println(programmer1.gajiPokok);
        programmer1.hitungGaji();

    }
}
