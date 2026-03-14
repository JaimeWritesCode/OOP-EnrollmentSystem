package org.example.model;

public class Student extends Person{

    @Override
    public void mainTask() {
        System.out.println("Main task: To go school and learn.");
    }

    public Student(){
        this(0, "Uknown");
    }

    public void displayID(){
        System.out.println(super.getPersonID());
    }

    public void displayName(){
        System.out.println(super.getName());
    }

    public Student(int ID, String name){
        super(ID, name);
    }

}
