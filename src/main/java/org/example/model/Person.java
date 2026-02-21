package org.example.model;

public class Person {
    private int PersonID;
    private String name;
    private int age;

    public Person(int PersonID, String name, int age){
        this.PersonID = PersonID;
        this.name = name;
        this.age = age;
    }

    public Person(int PersonID){
        this.PersonID = PersonID;
    }

    public int getPersonID() {
        return PersonID;
    }

    public void setPersonID(int personID) {
        PersonID = personID;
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

