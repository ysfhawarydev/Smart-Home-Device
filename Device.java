package main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class Device {
    
   protected String model ;
   protected double price ;
   protected static int count ;
    
    public Device(String model , double price )
    {
        this.model = model ;
        this.price = price ;
        count ++ ;
    }

    public String get_Model() {
        return model;
    }

    public double get_Price() {
        return price;
    }

    public static int get_Count() {
        return count;
    }
      
}