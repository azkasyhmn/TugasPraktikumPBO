/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor9;

/**
 *
 * @author SYAHMAN
 */
public class KonversiSuhu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double celcius = 10;
        double fahrenheit = 15;
        double reamur = 5;
        
        double celciusKeFahrenheit = celcius * 9.0/5.0 + 32;
        double fahrenheitKeCelcius = (fahrenheit - 32) * 5.0/9.0;
        
        double celciusKeReamur = celcius * 4.0/5.0;
        double reamurKeCelcius = reamur * 5.0/4.0;
        
        double fahrenheitKeReamur = (fahrenheit - 32) * 4.0/9.0;
        double reamurKeFahrenheit = reamur * 9.0/4.0 + 32;
        
        System.out.println("Celcius ke Fahrenheit : " + celciusKeFahrenheit + " F");
        System.out.println("Fahrenheit ke Celcius : " + fahrenheitKeCelcius + " C");
        
        System.out.println("Celcius ke Reamur : " + celciusKeReamur + " R");
        System.out.println("Reamur ke Celcius : " + reamurKeCelcius + " C");
        
        System.out.println("Fahrenheit ke Reamur : " + fahrenheitKeReamur + " R");
        System.out.println("Reamur ke Fahrenheit : " + reamurKeFahrenheit + " F");
        
        
        
    }
    
}
