/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author DELL
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Smartphone phone = new Smartphone("Honor 400", 25000, "Android");
        Tablet tablet = new Tablet("iPad", 30000, 8);
        Smartwatch Smart_watch = new Smartwatch("Oriamo Watch", 4000, "have a health sensor");
        SmartTV Smart_TV = new SmartTV("Samsung", 15000, "8K");
        
        
        phone.display();
        tablet.display();
        Smart_watch.display();
        Smart_TV.display();
        
        System.out.println(" No. of Devices :" + Device.get_Count());

    }
    
}