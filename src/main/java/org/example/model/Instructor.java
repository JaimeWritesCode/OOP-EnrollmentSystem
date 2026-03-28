package org.example.model;
import org.example.Course;


import java.util.List;

public class Instructor extends Person{

    //Composition
    private List<Course> courseList;
   private List<Student> students;

    @Override
    public void mainTask() {
        System.out.println("Main task: to teach.");
    }

    public Instructor(int ID, String name, List<Course> courseList, List<Student> students) {
        super(ID, name);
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

    public void displayCourse(){
        System.out.println(super.getCourse());
    }
}
