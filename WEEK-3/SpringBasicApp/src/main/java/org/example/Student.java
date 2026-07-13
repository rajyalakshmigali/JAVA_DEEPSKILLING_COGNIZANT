package org.example;

public class Student {

    private String name;
    private Laptop laptop;

    public Student() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void study() {
        System.out.println(name + " is studying.");
        laptop.compile();
    }
}