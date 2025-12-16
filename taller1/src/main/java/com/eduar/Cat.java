package com.eduar;


public class Cat extends Animal{
  


  public Cat (String nombre, String sonido){
     super(nombre, sonido);
  }

@Override
    void makeSound() {
        System.out.println("Meow");
    }

}

