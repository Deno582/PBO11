/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo11;

/**
 *
 * @author Fatur
 */
public class PenumpangReguler extends Penumpang {
    
    public PenumpangReguler(String nama, String tujuan, int jarak) {
        super(nama, tujuan, jarak);
    }
    
    // Override - hitung harga reguler
    @Override
    public int hitungHargaTiket() {
        return jarak * 5000;
    }
    
    
    
    
}
