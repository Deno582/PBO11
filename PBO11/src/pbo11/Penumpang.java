/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo11;

/**
 *
 * @author Fatur
 */
public abstract class Penumpang {
    protected String nama;
    protected String tujuan;
    protected int jarak;
    
    public Penumpang(String nama, String tujuan, int jarak) {
        this.nama = nama;
        this.tujuan = tujuan;
        this.jarak = jarak;
    }
    
    // Abstract method - harus di-implement oleh child class
    public abstract int hitungHargaTiket();
    
    // Method overloading - versi 1
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Tujuan: " + tujuan);
        System.out.println("Jarak: " + jarak + " km");
    }
    
    // Method overloading - versi 2
    public void tampilkanData(boolean detail) {
        tampilkanData();
        if (detail) {
            System.out.println("Harga: Rp " + hitungHargaTiket());
        }
    }
    
    
}
