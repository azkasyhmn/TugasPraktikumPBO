/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor4;

/**
 *
 * @author SYAHMAN
 */
public class OperasiMatematika {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("Program Operasi Matematika Sederhana");
        
        int x = 22;
        int y = 33;
        int tambah, kurang, kali;
        double bagi;
        
        tambah = x + y;
        kurang = x - y;
        kali = x * y;
        bagi = x / y;
        
        System.out.println("Angka 1 : " + x);
        System.out.println("Angka 2 : " + y);
        
        System.out.println("Penjumlahan : " + x + " + " + y + " = " + tambah);
        System.out.println("Pengurangan : " + x + " - " + y + " = " + kurang);
        System.out.println("Perkalian : " + x + " * " + y + " = " + kali);
        System.out.println("Pembagian : " + x + " / " + y + " = " + bagi);
        
    }
    
}
