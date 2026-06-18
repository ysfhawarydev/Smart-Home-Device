/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author DELL
 */
public class SmartTV extends Device {
    
    private String res ;
    
    public SmartTV (String model , double price , String res)
    {
        super(model , price) ;    
        this.res = res ;
    }

    public String get_Res() {
        return res;
    }
    public void display()
    {
        System.out.println("SMARTTV: " +"MODEL: "+ get_Model() +" PRICE: "+ get_Price() +" RESOUTION: "+ get_Res() );
    }
    
}
