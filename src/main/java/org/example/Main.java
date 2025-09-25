package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        // Customer
        Customer customer1 = new Customer("Oliver Panozo", LocalDate.of(2012, 5, 27));

        // Employee
        Employee employee1 = new Employee("Lily Panozo", LocalDate.of(2019, 10, 9), 32000);
        Employee employee2 = new Employee("Mattheo Panozo", LocalDate.of(2013, 12, 9), 42000);

        // Skapa produkter (om du vill använda kundvagn senare)
        // Product product1 = new Product("Dator");
        // Product product2 = new Product("Mus");

        // Lägg produkter i kundens vagn (om du vill testa checkoutCart)
        // customer1.addProductToCart(product1);
        // customer1.addProductToCart(product2);

        // Skriv ut objekten
        System.out.println(customer1);
        System.out.println(employee1);
        System.out.println(employee2);

        System.out.println("Hello Branch");
    }
}

