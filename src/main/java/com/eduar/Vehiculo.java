//// 1. Crea una clase Vehicle con un método move(). 
// Luego crea una subclase Car que herede de Vehicle y agrega el método 
// honk().

package com.eduar;

public class Vehiculo {

    String marca;
    int modelo;
     String observaciones;

     public Vehiculo(String marca, int modelo, String observaciones){
        this.marca = marca;
        this.modelo = modelo;
        this.observaciones = observaciones;
     }
     
     @Override
     public String toString() {
        return "Vehiculo [marca=" + marca + ", modelo=" + modelo + " observaciones =" + observaciones + "]";

       
}
 void move(){
            System.out.println("El vehículo se está moviendo");
        }


     
}


 


