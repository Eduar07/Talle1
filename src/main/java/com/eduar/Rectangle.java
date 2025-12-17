package com.eduar;

public class Rectangle extends Shape {

    double base;
    double height;

    public Rectangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return 0; // implementar
    }
}

//“Una clase abstracta define un contrato que las subclases concretas deben implementar, obligándolas únicamente a desarrollar los métodos abstractos.”