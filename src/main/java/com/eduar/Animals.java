package com.eduar;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Animals> animals = new ArrayList<>();

        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Bird());

        for (Animals animal : animals) {
            animal.makeSound();
        }
    }
}
