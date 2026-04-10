package org.example.model;


import java.util.List;

public class Instructor extends Person{

    //Composition
    private List<Course> courseList;
   private List<Student> students;

    @Override
    public void mainTask() {
        System.out.println("Main task: to teach.");
    }

    public Instructor(String ID, String name, List<Course> courseList, List<Student> students, int age) {
        super(ID, name,age);
        this.courseList = courseList;
        this.students = students;
    }

    public List<Course> displayCourseList(){
        return courseList.stream().toList();
    }

    public List<Student> displayStudentList(){
        return students.stream().toList();
    }

    public Instructor() {

    }

    public void displayID(){
        System.out.println(super.getPersonID());
    }

    public void displayName(){
        System.out.println(super.getName());
    }

    public String getName(String name){
        return name;
    }

    public void displayCourse(){
        System.out.println(super.getCourse());
    }
}
