package com.rpg.arena;

// Interface AksiBertarung yang mendefinisikan kontrak pertarungan untuk semua karakter
public interface AksiBertarung {
    // Metode serang() mengembalikan nilai damage yang dihasilkan karakter
    int serang();
    // Metode bertahan() untuk mengaktifkan mode pertahanan
    void bertahan();
    // Metode gunakanItem() untuk menggunakan item dalam pertarungan
    void gunakanItem();
}