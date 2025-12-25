/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pbo11;
import java.util.Scanner;

/**
 *
 * @author Fatur
 */
public class PBO11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== SISTEM TIKET PENUMPANG ===\n");
        
        // Input tipe penumpang
        System.out.print("Tipe penumpang (1=Reguler, 2=VIP): ");
        int tipe = sc.nextInt();
        sc.nextLine(); // clear buffer
        
        // Input data penumpang
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        
        System.out.print("Tujuan: ");
        String tujuan = sc.nextLine();
        
        System.out.print("Jarak (km): ");
        int jarak = sc.nextInt();
        
        // Buat objek sesuai tipe (Polimorfisme)
        Penumpang penumpang;
        
        if (tipe == 1) {
            penumpang = new PenumpangReguler(nama, tujuan, jarak);
            System.out.println("\n=== DATA PENUMPANG REGULER ===");
        } else {
            penumpang = new PenumpangVIP(nama, tujuan, jarak);
            System.out.println("\n=== DATA PENUMPANG VIP ===");
        }
        
        // Tampilkan data - demonstrasi overloading
        System.out.println("\n1. Tanpa detail:");
        penumpang.tampilkanData();
        
        System.out.println("\n2. Dengan detail:");
        penumpang.tampilkanData(true);
        
        sc.close();

        
        
    }
    
}
