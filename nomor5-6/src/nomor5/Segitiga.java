/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor5;

/**
 *
 * @author SYAHMAN
 */
public class Segitiga {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("Program menghitung luas dan keliling segitiga");
        
        int a = 6;
        int b = 8;
        
        double luasSegitiga = 0.5 * b * a;
        
        int c = (a*a) + (b*b);
        
        int k = a + b + c;
        
        System.out.println("Alas : " + b);
        System.out.println("Tinggi : " + a);
        
        System.out.println("Luas Segitiga : " + luasSegitiga);
        
        System.out.println("Segitiga Phytagoras : " + c);
        
        System.out.println("Keliling Segitiga : " + k);
    }
    
}
