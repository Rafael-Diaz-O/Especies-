
package main;

import especies.Animales.*;
import especies.AnimalesVertebrados;

public class Especies {

    public static void main(String[] args) {
      
        AnimalesVertebrados[] animales = {
        
        new Gato("Negro",4),
        new Perro("Blanco",4),
        new Gallo("Rojo",2),
        new Pato ("Blanco", 2),
        new Tiburon ("Azul",0),
        new Bocachico("Gris",0)
    };
      
        for (AnimalesVertebrados animal:animales){
            
            //muestro del del objecto 
            System.out.println("*******"+animal.getClass().getSimpleName()+"*******");
            System.out.println(animal.toString());
            animal.tienePatas();
            
            System.out.print("Movimiento: ");
            animal.hacerMovimiento();
            
            System.out.print("Sonido: ");
            animal.hacerSonido();
            
            System.out.print("Tiene Dientes: ");
            animal.tieneDientes();
            
            
        }
        
        
        
        
        
        
    }
    
}
