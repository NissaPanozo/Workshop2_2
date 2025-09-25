package org.example;

import java.time.LocalDate;

public class Employee extends Person{

    // PRivat statiskt attribut för löpnummer (senaste)
    private static int nextEmployeeId = 0;

    private int employeeId;
    private double salary;

    public Employee(String name, LocalDate dateOfBirth, double salary){
        super(name, dateOfBirth);
        this.employeeId = ++nextEmployeeId;  //först öka, sedan använd
        this.salary = salary;

        this.secret = 7;    // fungerar när Secret är protected
    }

    // Setter och Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + employeeId + ", name=" + getName() + ", dob=" + getDateOfBirth() + ", salary=" + salary + "}";    }


}
