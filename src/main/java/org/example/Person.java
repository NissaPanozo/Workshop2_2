package org.example;

import java.time.LocalDate;

public abstract class Person {

    private String name;
    private LocalDate dateOfBirth;

    protected int secret;


    // Konstruktor
    public Person(String name, LocalDate dateOfBirth){
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.secret = 0; // Standardvärde
    }


    // Get/Set

    public String getName() {
        return name; }

    public void setName(String name) {
        this.name = name; }

    public LocalDate getDateOfBirth() {
        return dateOfBirth; }

    public void setDateOfBirth(LocalDate dob) {
        this.dateOfBirth = dob; }

}
