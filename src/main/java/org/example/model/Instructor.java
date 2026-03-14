package org.example.model;

public class Instructor extends Person{

    @Override
    public void mainTask() {
        System.out.println("Main task: to teach.");
    }

    public Instructor(int ID, String name){
        super(ID, name);
    }

    public Instructor() {

    }

    public void displayID(){
        System.out.println(super.getPersonID());
    }

    public void displayName(){
        System.out.println(super.getName());
    }

    public void displayCourse(){
        System.out.println(super.getCourse());
    }




}
