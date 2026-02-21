package org.example;
import org.example.model.Person;
import org.example.model.Student;
import service.Instructor;
import service.PersonEnrollment;
import service.StudentEnrollment;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        PersonEnrollment personEnrollment = new PersonEnrollment(); //calls the array list in service package
      ArrayList<Instructor> instructors = new ArrayList();
        StudentEnrollment enrollment = new StudentEnrollment();

        //Newly added more efficient than cramming everything on main

      //Create
      personEnrollment.addPerson(new Person(1,"John Doe", 64));
      personEnrollment.addPerson(new Person(2, "Bob", 64));
      personEnrollment.addPerson(new Person(3, "Charlie", 64
      ));

//        enrollment.addStudent(new Student("2024KL5", "Name", "IT2C"));
//        enrollment.addStudent(new Student("2024PH9", "Alex", "IT2B"));
//        enrollment.addStudent(new Student("2024KL5", "Alice", "IT2C"));

      //Read
      personEnrollment.displayAll();

        //Update

        personEnrollment.updatePerson(new Person(1, "David", 56)); //Step 1
        personEnrollment.displayAll();

//        enrollment.updateStudent(new Student("2024Jaime", "Alice", "IT2C"));
//
//        enrollment.displayall();

        //Delete
        personEnrollment.delete(new Person(1));
        personEnrollment.displayAll();



//     //Inefficient code below
//      System.out.println("----------------------------");
//      //create
//     Instructor pf1 = new Instructor("Miguel", 45);
//     Instructor pf2 = new Instructor("Mike", 50);
//
//     instructors.add(pf1);
//     instructors.add(pf2);
//     instructors.add(new Instructor("Charlie", 55));
//
//     //Read
//
//      System.out.println("Instructor name: " + instructors.get(0).getInstructorName());
//      System.out.println("Instructor age: " + instructors.get(0).getInstructorAge());
//
//        System.out.println("Instructor name: " + instructors.get(1).getInstructorName());
//        System.out.println("Instructor age: " + instructors.get(1).getInstructorAge());
//
//        instructors.remove(1);
//
//        System.out.println("Instructor name: " + instructors.get(1).getInstructorName());
//        System.out.println("Instructor age: " + instructors.get(1).getInstructorAge());

//      Student student = new Student();
//      Course course = new Course();
//
//      student.setstudentID("2024KLpq1");
//      student.setstudentName("John Wick");
//      student.setprogram("Information Technology");
//
////        System.out.println("Student ID: " + student.getstudentID());
////        System.out.println("Student Name: " + student.getstudentName());
////        System.out.println("Student Program: " + student.getprogram());
////        System.out.println();
//
//
//
//        course.setcourseID("1101");
//        course.setcourseName("Inteprog");
//        course.setprogram("Information Technology");
//
//        System.out.println("Course ID: " + course.getcourseID());
//        System.out.println("Course Name: " + course.getcourseName());
//        System.out.println("Program: " + course.getprogram());
//        System.out.println();
//
//        student.setstudentID("2024EZpq2");
//        student.setstudentName("John Doe");
//        student.setprogram("Information Technology");
//
////        System.out.println("Student ID: " + student.getstudentID());
////        System.out.println("Student Name: " + student.getstudentName());
////        System.out.println("Student Program: " + student.getprogram());
////        System.out.println();
//
//        course.setcourseID("1202");
//        course.setcourseName("Inteprog");
//        course.setprogram("Information Technology");
//
//        System.out.println("Course ID: " + course.getcourseID());
//        System.out.println("Course Name: " + course.getcourseName());
//        System.out.println("Program: " + course.getprogram());
//        System.out.println();
//
//        Student student2 = new Student();
//        student2.setstudentID("2025AK47");
//        student2.setstudentName("Kairi");
//        student2.setprogram("Psychology");
//
//      student.display();
//      student2.display();


    }
}