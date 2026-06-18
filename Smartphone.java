/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author DELL
 */
public class Smartphone extends Device {
    
    private String os ;
    
    public Smartphone (String model , double price , String os)
    {
      super(model , price) ;
      this.os = os ;
        
    }

    public String get_Os() {
        return os;
    }
    
    public void display()
    {
        System.out.println("PHONE: " +"MODEL: "+ get_Model() +" PRICE: "+ get_Price() +" OS: "+ get_Os() );
    }
    
    
    
}