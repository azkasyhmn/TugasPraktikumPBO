/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor8;

/**
 *
 * @author SYAHMAN
 */
public class Nomor8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double jarakBumiKeBulan = 384400;
        double jarakBumiKeMatahari = 152100000;
        double kecepatanCahaya = 300000;
        
        double waktuCahayaKeBulan = jarakBumiKeBulan / kecepatanCahaya;
        
        double waktuCahayaKeMatahari = jarakBumiKeMatahari / kecepatanCahaya;
        
        System.out.println("Waktu tempuh cahaya dari bumi ke bulan : " + waktuCahayaKeBulan + " detik");
        System.out.println("Waktu tempuh cahaya dari bumi ke matahari : " + waktuCahayaKeMatahari + " detik");
    }
    
}
