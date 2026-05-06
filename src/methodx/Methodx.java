/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package methodx;
import java.util.Scanner;
/**
 *
 * @author USERR
 */
public class Methodx {
    //luas lingkaran
    public double luas_lingkaran(int diameter){
        int jari2 = diameter / 2;
        double luas = Math.PI * Math.pow(jari2, 2);
        return luas;
    }
    //volume tabung
     public double volume_tabung(int diameter, int tinggi){
         int jari2 = diameter / 2;
         double volume = Math.PI * Math.pow(jari2, 2)* tinggi;
         return volume;
    }
    //volume kerucut
      public double volume_kerucut(int diameter, int tinggi){
          int jari2 = diameter / 2;
          double volume = (1.0/3.0) * Math.PI * Math.pow(jari2, 2) * tinggi;
          return volume;
      }
    //volume bola
       public double volume_bola(int diameter){
           int jari2 = diameter / 2;
           double volume = (4.0/3.0) * Math.PI * Math.pow(jari2, 3);
           return volume;
       }
       
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Methodx mt = new Methodx();
        
    // input
    System.out.print("Masukkan diameter = ");
    int diameter = input.nextInt();
    //input tinggi untuk tabung dan kerucut
    System.out.print("Masukan tinggi = ");
    int tinggi = input.nextInt();
    
    //output
    System.out.println("Luas lingkaran : " + mt.luas_lingkaran(diameter));
    System.out.println("Volume tabung : " + mt.volume_tabung(diameter,tinggi));
    System.out.println("Volume kerucut : " + mt.volume_kerucut(diameter, tinggi));
    System.out.println("Volume bola : " + mt.volume_bola(diameter));
    
    }
    
    
    
}

