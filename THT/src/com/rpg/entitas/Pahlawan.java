package com.rpg.entitas;

// Mengimpor kelas Karakter dari package com.rpg.arena
import com.rpg.arena.Karakter;

// Kelas Pahlawan yang mewarisi kelas abstrak Karakter
public class Pahlawan extends Karakter {
    // Atribut mana dengan access modifier private untuk terenkapsulasi
    private int mana;
    
    // Atribut level dengan access modifier private untuk terenkapsulasi
    private int level;

    // Konstruktor untuk menginisialisasi semua atribut Pahlawan
    public Pahlawan(String nama, int hp, int baseDamage, int mana, int level) {
        // Memanggil konstruktor superclass untuk menginisialisasi atribut yang diwarisi
        super(nama, hp, baseDamage);
        // Mengisi atribut mana dengan nilai parameter yang diterima
        this.mana = mana;
        // Mengisi atribut level dengan nilai parameter yang diterima
        this.level = level;
    }

    // Getter untuk mengambil nilai atribut mana
    public int getMana() {
        return mana;
    }

    // Setter untuk mengubah nilai atribut mana
    public void setMana(int mana) {
        this.mana = mana;
    }

    // Getter untuk mengambil nilai atribut level
    public int getLevel() {
        return level;
    }

    // Setter untuk mengubah nilai atribut level
    public void setLevel(int level) {
        this.level = level;
    }

    // Override metode serang() dari interface AksiBertarung
    @Override
    public int serang() {
        // Mengembalikan damage sebesar baseDamage dikali level
        return baseDamage * level;
    }

    // Method Overloading: metode serang dengan parameter namaSkill dan manaCost
    public int serang(String namaSkill, int manaCost) {
        // Mengecek apakah mana cukup untuk menggunakan skill
        if (mana >= manaCost) {
            // Jika mana cukup, kurangi mana sebesar manaCost
            mana = mana - manaCost;
            // Mengembalikan damage besar sebesar baseDamage dikali level dikali 2
            return baseDamage * level * 2;
        } else {
            // Jika mana tidak cukup, cetak pesan gagal
            System.out.println("Mana tidak cukup untuk menggunakan " + namaSkill + "!");
            // Mengembalikan nilai 0 karena skill gagal digunakan
            return 0;
        }
    }

    // Override metode bertahan() dari interface AksiBertarung
    @Override
    public void bertahan() {
        // Mengubah status isDefending menjadi true
        isDefending = true;
        // Mencetak pesan bahwa pahlawan bersiaga
        System.out.println(nama + " bersiaga! (Defend aktif)");
    }

    // Override metode gunakanItem() dari interface AksiBertarung
    @Override
    public void gunakanItem() {
        // Menambah HP sebesar 30
        hp = hp + 30;
        // Mencetak pesan bahwa pahlawan menggunakan item
        System.out.println(nama + " menggunakan item! HP +30");
    }

    // Override metode tampilkanStatus() dari kelas abstrak Karakter
    @Override
    public void tampilkanStatus() {
        // Mencetak status HP, Mana, dan Level pahlawan ke layar
        System.out.println("=== Status " + nama + " ===");
        System.out.println("HP: " + hp);
        System.out.println("Mana: " + mana);
        System.out.println("Level: " + level);
    }
}