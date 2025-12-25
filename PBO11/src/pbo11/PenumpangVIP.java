    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo11;

/**
 *
 * @author Fatur
 */
public class PenumpangVIP extends Penumpang {
    
    public PenumpangVIP(String nama, String tujuan, int jarak) {
        super(nama, tujuan, jarak);
    }
    
    // Override - hitung harga VIP (1.5x harga reguler)
    @Override
    public int hitungHargaTiket() {
        return (int)(jarak * 5000 * 1.5);
    }


    
}
