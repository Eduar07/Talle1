package com.eduar;


public class Dog extends Animal{
  


  public Dog (String nombre, String sonido){
     super(nombre, sonido);
  }

@Override
    void makeSound() {
        System.out.println("Woof");
    }

}

