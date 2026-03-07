package org.example.model;

public class Person {
    private int ID;
    private String name;
    private int age;

    public Person(int PersonID, String name, int age){
        this.ID = PersonID;
        this.name = name;
        this.age = age;
    }

    public Person(int PersonID){
        this.ID = PersonID;
    }

    public int getPersonID() {
        return ID;
    }

    public void setPersonID(int personID) {
        ID = personID;
    }

    public String getName(){
        return name;
    }

    public String setName(String name){
        this.name = name;
        return name;
    }

    public int getAge(){
        return age;
    }

    public int setAge(int age){
        this.age = age;
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

