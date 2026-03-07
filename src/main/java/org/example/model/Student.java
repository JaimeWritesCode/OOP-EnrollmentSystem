package org.example.model;

public class Student extends Person{

    public Student(){
        this(0, "Uknown");
    }

    public void displayID(){
        System.out.println(super.getID());
    }

    public void displayName(){
        System.out.println(super.getName());
    }

    public Student(int ID, String name){
        super(ID, name);
    }

}
