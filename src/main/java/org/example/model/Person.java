package org.example.model;

public class Person {
    private int ID;
    private String name;
    private String course;


    public Person(int ID, String name){

    }

    public Person(String course){

    }

    public Person() {

    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getCourse(){
        return course;
    }

    public void setCourse(String course){
        this.course = course;
    }

}

