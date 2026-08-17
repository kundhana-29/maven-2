package com.example;

public class App {
    public static void main(String[] args) {
        // Create a new Person object
        Person user = new Person("Alex", 25);
        
        // Call the method to display details
        user.introduce();
    }
}

class Person {
    // Private fields (Encapsulation)
    private String name;
    private int age;

    // Constructor to initialize variables
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to perform an action
    public void introduce() {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }
}
