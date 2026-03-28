package org.example.model;

public class Student extends Person {

    private int age;

    @Override
    public void mainTask() {
        System.out.println("Main task: To go school and learn.");
    }

    public Student() {
        this(0, "Unknown", 0);
    }

    public Student(int ID, String name, int age) {
        super(ID, name);
        this.age = age;
    }

    // Getters and setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display methods
    public void displayID() {
        System.out.println(super.getPersonID());
    }

    public void displayName() {
        System.out.println(super.getName());
    }

    // Override toString
    @Override
    public String toString() {
        return "Student [ID=" + super.getPersonID() + ", Name=" + super.getName() + ", Age=" + age + "]";
    }
}