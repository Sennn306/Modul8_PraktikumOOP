package com.rpg.entitas;

// Mengimpor kelas Karakter dari package com.rpg.arena
import com.rpg.arena.Karakter;

// Kelas Monster yang mewarisi kelas abstrak Karakter
public class Monster extends Karakter {
    // Atribut jenisMonster dengan access modifier private
    private String jenisMonster;

    // Konstruktor untuk menginisialisasi semua atribut Monster
    public Monster(String nama, int hp, int baseDamage, String jenisMonster) {
        // Memanggil konstruktor superclass untuk menginisialisasi atribut yang diwarisi
        super(nama, hp, baseDamage);
        // Mengisi atribut jenisMonster dengan nilai parameter yang diterima
        this.jenisMonster = jenisMonster;
    }

    // Getter untuk mengambil nilai atribut jenisMonster
    public String getJenisMonster() {
        return jenisMonster;
    }

    // Setter untuk mengubah nilai atribut jenisMonster
    public void setJenisMonster(String jenisMonster) {
        this.jenisMonster = jenisMonster;
    }

    // Override metode serang() dari interface AksiBertarung
    @Override
    public int serang() {
        // Monster cukup mengembalikan nilai baseDamage saja
        return baseDamage;
    }

    // Override metode bertahan() dari interface AksiBertarung
    @Override
    public void bertahan() {
        // Monster memulihkan sedikit HP alih-alih mengurangi damage
        hp = hp + 5;
        // Mencetak pesan bahwa monster memulihkan HP
        System.out.println(nama + " memulihkan diri! HP +5");
    }

    // Override metode gunakanItem() dari interface AksiBertarung
    @Override
    public void gunakanItem() {
        // Monster tidak menggunakan item, mencetak pesan bahwa monster tidak bisa menggunakan item
        System.out.println(nama + " tidak bisa menggunakan item!");
    }

    // Override metode tampilkanStatus() dari kelas abstrak Karakter
    @Override
    public void tampilkanStatus() {
        // Mencetak status HP dan jenis monster ke layar
        System.out.println("=== Status " + nama + " (" + jenisMonster + ") ===");
        System.out.println("HP: " + hp);
    }
}