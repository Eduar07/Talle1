package com.eduar;

public class Manager extends Employee{
    String department;

    public Employee(String name, int salary, String department){
        super(name, salary);
        this.department = department;
    }
    
}