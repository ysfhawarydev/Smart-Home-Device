/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author DELL
 */
public class Tablet extends Device{
    
    private double dim ;
    
    public Tablet (String model , double price , double dim)
    {
        super(model , price) ;
        
        this.dim = dim ;
        
    }

    public double get_Dim() {
        return dim;
    }
    
    public void display()
    {
        System.out.println("Tablet: " +"MODEL: "+ get_Model() +" PRICE: "+ get_Price() +" DIMENSION: "+ get_Dim() );
    }
    
}