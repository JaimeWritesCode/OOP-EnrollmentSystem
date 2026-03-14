package org.example;
import org.example.model.*;
import service.StudentEnrollment;
import service.TuitionFeePayment;
//import service.Instructor;
//import service.PersonEnrollment;
//import service.StudentEnrollment;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
      Course course = new Course();
      StudentEnrollment studentEnrollment = new StudentEnrollment();
      TuitionFeePayment tuitionFeePayment = new TuitionFeePayment();

      System.out.println("Total tuition price: " + tuitionFeePayment.calculateTuitionFee(3, 0.10));
      tuitionFeePayment.makePayment(2700);
      System.out.println("Remaining balance: " + tuitionFeePayment.getRemainingBalance());
      System.out.println("Transaction status: " + tuitionFeePayment.isFullyPaid());

      Student student1 = new Student();
      System.out.println("-------Students-------");
      student1.setID(2024373521);
      student1.setName("Jaime Palacio");
      student1.setCourse("BSIT");
      System.out.print("Student ID: " + student1.getID());
      System.out.print("\nStudent Name: " + student1.getName());
      System.out.print("\nStudent Program: " + student1.getCourse());

      System.out.println("\n");
      Student student2 = new Student();
      student2.setID(2024373521);
      student2.setName("Carl Maverick");
      student2.setCourse("Nursing");
      System.out.print("Student ID: " + student2.getID());
      System.out.print("\nStudent Name: " + student2.getName());
      System.out.print("\nStudent Program: " + student2.getCourse());

      System.out.println("\n");
      Student student3 = new Student();
      student3.setID(2024373521);
      student3.setName("Dan Middleton");
      student3.setCourse("Accountancy");
      System.out.print("Student ID: " + student3.getID());
      System.out.print("\nStudent Name: " + student3.getName());
      System.out.print("\nStudent Program: " + student3.getCourse() +"\n");

      //Instructors

      Instructor instructor1 = new Instructor();
      System.out.println("\n-------Instructors-------");
      instructor1.setID(2024515521);
      instructor1.setName("Miguel Mercado");
      instructor1.setCourse("Nursing");
      System.out.print("Instructor ID: " + instructor1.getID());
      System.out.print("\nInstructor Name: " + instructor1.getName());
      System.out.print("\nInstructor Program: " + instructor1.getCourse());

      System.out.println("\n");
      Instructor instructor2 = new Instructor();
      instructor2.setID(2023123456);
      instructor2.setName("John Legend");
      instructor2.setCourse("Nursing");
      System.out.print("Instructor ID: " + instructor2.getID());
      System.out.print("\nInstructor Name: " + instructor2.getName());
      System.out.print("\nInstructor Program: " + instructor2.getCourse());


      System.out.println("\n");
      Instructor instructor3 = new Instructor();
      instructor3.setID(2022245098);
      instructor3.setName("Pristine Lebanon");
      instructor3.setCourse("Accountancy");
      System.out.print("Instructor ID: " + instructor3.getID());
      System.out.print("\nInstructor Name: " + instructor3.getName());
      System.out.print("\nInstructor Program: " + instructor3.getCourse());
    }
}