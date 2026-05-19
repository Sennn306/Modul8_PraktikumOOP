package com.rpg.arena;

// Kelas abstrak Karakter yang mengimplementasikan interface AksiBertarung
public abstract class Karakter implements AksiBertarung {
    // Atribut nama dengan access modifier protected agar bisa diakses oleh subclass
    protected String nama;
    
    // Atribut hp dengan access modifier protected agar bisa diakses oleh subclass
    protected int hp;
    
    // Atribut baseDamage dengan access modifier protected agar bisa diakses oleh subclass
    protected int baseDamage;
    
    // Atribut isDefending dengan access modifier protected untuk status pertahanan
    protected boolean isDefending;

    // Konstruktor untuk menginisialisasi nama, hp, dan baseDamage saat objek dibuat
    public Karakter(String nama, int hp, int baseDamage) {
        // Mengisi atribut nama dengan nilai parameter yang diterima
        this.nama = nama;
        // Mengisi atribut hp dengan nilai parameter yang diterima
        this.hp = hp;
        // Mengisi atribut baseDamage dengan nilai parameter yang diterima
        this.baseDamage = baseDamage;
        // Mengatur isDefending secara default menjadi false
        this.isDefending = false;
    }

    // Getter untuk mengambil nilai atribut nama
    public String getNama() {
        return nama;
    }

    // Setter untuk mengubah nilai atribut nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk mengambil nilai atribut hp
    public int getHp() {
        return hp;
    }

    // Setter untuk mengubah nilai atribut hp
    public void setHp(int hp) {
        this.hp = hp;
    }

    // Getter untuk mengambil nilai atribut baseDamage
    public int getBaseDamage() {
        return baseDamage;
    }

    // Setter untuk mengubah nilai atribut baseDamage
    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    // Getter untuk mengambil nilai atribut isDefending
    public boolean isDefending() {
        return isDefending;
    }

    // Setter untuk mengubah nilai atribut isDefending
    public void setDefending(boolean isDefending) {
        this.isDefending = isDefending;
    }

    // Metode terimaDamage untuk menerima serangan dari lawan
    public void terimaDamage(int damage) {
        // Mengecek apakah karakter sedang dalam mode pertahanan
        if (isDefending) {
            // Jika sedang bertahan, damage yang diterima hanya setengahnya
            damage = damage / 2;
            // Mengembalikan status isDefending menjadi false setelah menerima serangan
            isDefending = false;
        }
        
        // Mengurangi HP dengan damage yang diterima
        hp = hp - damage;
        
        // Mengecek apakah HP turun di bawah nol
        if (hp < 0) {
            // Jika HP di bawah nol, pastikan nilainya mentok di angka nol
            hp = 0;
        }
    }

    // Metode abstrak tampilkanStatus() yang harus diimplementasikan oleh subclass
    public abstract void tampilkanStatus();
}