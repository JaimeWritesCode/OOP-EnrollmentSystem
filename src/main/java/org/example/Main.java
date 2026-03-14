package org.example;
import org.example.model.*;
import service.StudentEnrollment;
import service.TuitionFeePayment;
//import service.Instructor;
//import service.PersonEnrollment;
//import service.StudentEnrollment;


public class Main {
    public static void main(String[] args) {
      Course course = new Course();
      StudentEnrollment studentEnrollment = new StudentEnrollment();
      TuitionFeePayment tuitionFeePayment = new TuitionFeePayment();

      System.out.println("Tuition Fee Payment Output:");
      System.out.println("Total tuition price: " + tuitionFeePayment.calculateTuitionFee(3, 0.10));
      tuitionFeePayment.makePayment(2700);
      System.out.println("Remaining balance: " + tuitionFeePayment.getRemainingBalance());
      System.out.println("Transaction status: " + tuitionFeePayment.isFullyPaid());
      System.out.println("");

      Student student1 = new Student();
      System.out.println("-------Students-------");
      student1.mainTask();
      student1.setPersonID("2024373521");
      student1.setPersonName("Jaime Palacio");
      student1.setCourse("BSIT");

      studentEnrollment.addStudent(student1);

      System.out.print("Student ID: " + student1.getPersonID());
      System.out.print("\nStudent Name: " + student1.getName());
      System.out.print("\nStudent Program: " + student1.getCourse());

      System.out.println("\n");
      Student student2 = new Student();
      student2.setPersonID("2024373521");
      student2.setPersonName("Carl Maverick");
      student2.setCourse("Nursing");
      System.out.print("Student ID: " + student2.getPersonID());
      System.out.print("\nStudent Name: " + student2.getName());
      System.out.print("\nStudent Program: " + student2.getCourse());

      studentEnrollment.addStudent(student2);

      System.out.println("\n");
      Student student3 = new Student();
      student3.setPersonID("2024373521");
      student3.setPersonName("Dan Middleton");
      student3.setCourse("Accountancy");
      System.out.print("Student ID: " + student3.getPersonID());
      System.out.print("\nStudent Name: " + student3.getName());
      System.out.print("\nStudent Program: " + student3.getCourse() +"\n");

      studentEnrollment.addStudent(student3);

      //Instructors

      Instructor instructor1 = new Instructor();
      System.out.println("\n-------Instructors-------");
      instructor1.mainTask();
      instructor1.setPersonID("2024515521");
      instructor1.setPersonName("Miguel Mercado");
      instructor1.setCourse("Nursing");
      System.out.print("Instructor ID: " + instructor1.getPersonID());
      System.out.print("\nInstructor Name: " + instructor1.getName());
      System.out.print("\nInstructor Program: " + instructor1.getCourse());


      System.out.println("\n");
      Instructor instructor2 = new Instructor();
      instructor2.setPersonID("2023123456");
      instructor2.setPersonName("John Legend");
      instructor2.setCourse("Nursing");
      System.out.print("Instructor ID: " + instructor2.getPersonID());
      System.out.print("\nInstructor Name: " + instructor2.getName());
      System.out.print("\nInstructor Program: " + instructor2.getCourse());


      System.out.println("\n");
      Instructor instructor3 = new Instructor();
      instructor3.setPersonID("2022245098");
      instructor3.setPersonName("Pristine Lebanon");
      instructor3.setCourse("Accountancy");
      System.out.print("Instructor ID: " + instructor3.getPersonID());
      System.out.print("\nInstructor Name: " + instructor3.getName());
      System.out.print("\nInstructor Program: " + instructor3.getCourse());

    }
}