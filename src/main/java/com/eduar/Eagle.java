package com.eduar;


public class Eagle extends Bird {
    @Override
    public void fly() {
        super.fly(); // llamada al método padre
        System.out.println("The eagle flies very high");
    }
}