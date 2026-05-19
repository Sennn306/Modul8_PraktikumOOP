package com.rpg.main;

// Mengimpor kelas Scanner untuk input/output
import java.util.Scanner;
// Mengimpor kelas Pahlawan dari package com.rpg.entitas
import com.rpg.entitas.Pahlawan;
// Mengimpor kelas Monster dari package com.rpg.entitas
import com.rpg.entitas.Monster;

// Kelas GameEngine sebagai program utama untuk mensimulasikan pertarungan
public class GameEngine {
    // Metode main sebagai titik masuk program
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari pemain
        Scanner scanner = new Scanner(System.in);

        // Meminta pemain memasukkan nama Pahlawan
        System.out.print("Masukkan nama Pahlawan: ");
        // Membaca input nama dari pemain
        String namaPahlawan = scanner.nextLine();

        // Membuat objek Pahlawan dengan nama dari input pemain, HP 100, baseDamage 10, Mana 50, Level 1
        Pahlawan pahlawan = new Pahlawan(namaPahlawan, 100, 10, 50, 1);

        // Membuat Array yang berisi 3 buah objek Monster yang berbeda-beda
        Monster[] daftarMonster = new Monster[3];
        // Monster pertama: Goblin dengan HP 30, baseDamage 5, jenis Normal
        daftarMonster[0] = new Monster("Goblin", 30, 5, "Normal");
        // Monster kedua: Orc dengan HP 50, baseDamage 8, jenis Elite
        daftarMonster[1] = new Monster("Orc", 50, 8, "Elite");
        // Monster ketiga: Dragon dengan HP 80, baseDamage 12, jenis Boss
        daftarMonster[2] = new Monster("Dragon", 80, 12, "Boss");

        // Variabel untuk menandai apakah pahlawan berhasil mengalahkan semua monster
        boolean menang = true;

        // Perulangan for untuk memanggil monster dari dalam Array satu per satu secara berurutan
        for (int i = 0; i < daftarMonster.length; i++) {
            // Mengambil monster saat ini dari array
            Monster monsterSaatIni = daftarMonster[i];
            // Mencetak pesan bahwa pahlawan bertemu dengan monster baru
            System.out.println("\n>>> " + pahlawan.getNama() + " bertemu dengan " + monsterSaatIni.getNama() + " <<<");

            // Perulangan while sebagai Battle Loop yang berjalan selama HP Pahlawan > 0 dan HP Monster saat ini > 0
            while (pahlawan.getHp() > 0 && monsterSaatIni.getHp() > 0) {
                // Menampilkan status pahlawan dan monster sebelum setiap giliran
                pahlawan.tampilkanStatus();
                monsterSaatIni.tampilkanStatus();

                // Menampilkan opsi switch-case untuk pemain
                System.out.println("\nPilih aksi:");
                System.out.println("1. Serang");
                System.out.println("2. Skill");
                System.out.println("3. Bertahan/Heal");
                // Membaca pilihan aksi dari pemain
                int pilihan = scanner.nextInt();

                // Variabel untuk menyimpan damage yang dihasilkan
                int damage;

                // Switch-case untuk menangani pilihan pemain
                switch (pilihan) {
                    case 1:
                        // Memanggil metode serang() tanpa parameter (serangan biasa)
                        damage = pahlawan.serang();
                        // Memberikan damage ke monster
                        monsterSaatIni.terimaDamage(damage);
                        // Mencetak pesan serangan
                        System.out.println(pahlawan.getNama() + " menyerang " + monsterSaatIni.getNama() + " sebesar " + damage + " damage!");
                        break;
                    case 2:
                        // Memanggil metode serang() dengan parameter skill (serangan skill)
                        damage = pahlawan.serang("Fireball", 10);
                        // Memberikan damage ke monster jika skill berhasil
                        monsterSaatIni.terimaDamage(damage);
                        // Mencetak pesan serangan skill
                        if (damage > 0) {
                            System.out.println(pahlawan.getNama() + " menggunakan Fireball! Damage " + damage + "!");
                        }
                        break;
                    case 3:
                        // Memanggil metode bertahan() untuk mengaktifkan mode pertahanan
                        pahlawan.bertahan();
                        // Memanggil metode gunakanItem() untuk menambah HP
                        pahlawan.gunakanItem();
                        break;
                    default:
                        // Jika pilihan tidak valid, mencetak pesan error
                        System.out.println("Pilihan tidak valid!");
                        continue;
                }

                // Mengecek apakah monster masih hidup setelah diserang oleh pahlawan
                if (monsterSaatIni.getHp() > 0) {
                    // Monster melawan balik jika masih hidup
                    // Mengambil damage dari serangan monster
                    int damageMonster = monsterSaatIni.serang();
                    // Memberikan damage ke pahlawan
                    pahlawan.terimaDamage(damageMonster);
                    // Mencetak pesan serangan balasan monster
                    System.out.println(monsterSaatIni.getNama() + " menyerang balik sebesar " + damageMonster + " damage!");
                } else {
                    // Jika monster kalah, mencetak pesan kemenangan
                    System.out.println(monsterSaatIni.getNama() + " telah dikalahkan!");
                }
            }

            // Mengecek apakah HP pahlawan sudah habis setelah pertarungan
            if (pahlawan.getHp() <= 0) {
                // Jika HP pahlawan habis, menandai bahwa pahlawan kalah
                menang = false;
                // Keluar dari perulangan for karena pahlawan sudah kalah
                break;
            }
        }

        // Setelah keluar dari looping utama, menentukan kondisi akhir menggunakan if-else
        if (menang && pahlawan.getHp() > 0) {
            // Jika pahlawan berhasil mengalahkan ketiga monster dan HP-nya masih bersisa
            System.out.println("\n*** Selamat! " + pahlawan.getNama() + " berhasil menamatkan Dungeon! ***");
        } else {
            // Jika pahlawan kalah, mencetak pesan Game Over
            System.out.println("\n*** GAME OVER ***");
        }

        // Menutup scanner untuk mencegah memory leak
        scanner.close();
    }
}