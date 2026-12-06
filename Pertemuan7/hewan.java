/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan7;

/**
 *
 * @author hi
 */
public class hewan {
    void suara(){}
}
class kucing extends hewan{
    @Override
    void suara(){
        System.out.println("Meong!!");
    }
}
class anjing extends hewan{
    @Override
    void suara(){
        System.out.println("Guk!!");
    }
}
class Sapi extends hewan{
    @Override
    void suara(){
        System.out.println("Moo!!");
    }
}

class main{
    public static void main(String[] args) {
    hewan h1 = new kucing();
    hewan h2 = new anjing();
    hewan h3 = new Sapi();
    
    h1.suara();
    h2.suara();
    h3.suara();
    }
}