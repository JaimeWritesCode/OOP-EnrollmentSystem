package org.example;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
      ArrayList<Person> persons = new ArrayList();
      ArrayList<Instructor> instructors = new ArrayList();

      //Create
      Person p1 = new Person("John Doe", 64);
      Person p2 = new Person("Bob", 88);

      persons.add(p1);
      persons.add(p2);
      persons.add(new Person("Charlie", 90));

      //Read
      System.out.println(persons.get(0).getName());
      System.out.println(persons.get(0).getAge());
      System.out.println(persons.get(1).getName());
      System.out.println(persons.get(1).getAge());

      //Update
      persons.get(0).setAge(45);

      System.out.println(persons.get(0).getAge());

      //Remove or delete
      persons.remove(0);

      System.out.println(persons.get(0).getName());

      //Create
      persons.add(new Person("Template", 75));

      //Read
      System.out.println(persons.get(2).getName());
      System.out.println(persons.get(2).getAge());

      //Update
      persons.get(2).setAge(21);

      System.out.println(persons.get(2).getName());
      System.out.println(persons.get(2).getAge());


      System.out.println("----------------------------");
      //create
     Instructor pf1 = new Instructor("Miguel", 45);

     instructors.add(pf1);
     //instructors.add(new Instructor(""));

     //Read

      System.out.println("Instructor name: " + instructors.get(0).getInstructorName());
      System.out.println("Instructor age: " + instructors.get(0).getInstructorAge());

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