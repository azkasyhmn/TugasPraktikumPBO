/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor3;

/**
 *
 * @author SYAHMAN
 */
public class PersamaanKuadrat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a = 2;
        int b = 10;
        int c = 5;
        
        int persKuadrat = b*b - 4*a*c;
        
        System.out.println("Nilai a : " + a);
        System.out.println("Nilai b : " + b);
        System.out.println("Nilai c : " + c);
        
        System.out.println("Rumus Persamaan Kuadrat : b*b - 4ac");
        
        System.out.println("Hasil Persamaan Kuadrat : " + persKuadrat);
        
    }
    
}
