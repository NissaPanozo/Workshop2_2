package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Customer extends Person {


    // statisk räknare för auto-ID
    private static int nextCustomerId = 0;

    private int customerId;

    // 3️kundvagn med produkter
    private ArrayList<Product> checkoutCart = new ArrayList<>();

    // Konstruktor
    public Customer(String name, LocalDate dateOfBirth) {
        super(name, dateOfBirth); // anropa Person
        this.customerId = ++nextCustomerId; // öka ID automatiskt (startar från 1)
        this.secret = 42; // fungerar bara om 'secret' är protected i Person
    }

    // Getter
    public int getCustomerId() {
        return customerId;
    }

    public ArrayList<Product> getCheckoutCart() {
        return checkoutCart;
    }

    public void addProductToCart(Product product) {
        checkoutCart.add(product);
    }

    // toString (inuti klassen!)
    @Override
    public String toString() {
        return "Customer{id=" + customerId +
                ", name='" + getName() +
                "', dob=" + getDateOfBirth() +
                ", itemsInCart=" + checkoutCart.size() + "}";
    }
}