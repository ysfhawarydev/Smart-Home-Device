/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author DELL
 */
public class Smartwatch extends Device {
    
    private String health ;
    public Smartwatch (String model , double price , String health)
    {
        super(model , price) ;
        
        this.health = health ;
    }

    public String get_Health()
    {
        return health;
    }
    
    public void display()
    {
        System.out.println("SMART WATCH: " +"MODEL: "+ get_Model() +" PRICE: "+ get_Price() +" HEALTH: "+ get_Health() );
    }
    
}