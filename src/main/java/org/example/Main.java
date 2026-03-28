package org.example;
import org.example.model.*;
import service.StudentEnrollment;
import service.TuitionFeePayment;
//import java.util.List;
////import service.Instructor;
//import service.PersonEnrollment;
//import service.StudentEnrollment;

//import java.util.ArrayList;
import java.util.*;

public class Main {
    public static void main(String[] args) {


      Course c1 = new Course("2022555666", "Information Management", "BS Information Management");
      List<Course> courses = new ArrayList<>();

      courses.add(c1);

      Student s1 = new Student(2022111333, "Jaime", 21);
      List<Student> students = new ArrayList<>();

        Instructor instructor = new Instructor(2022111333, "Jaime", courses, students);
      students.add(s1);

      System.out.println(instructor.displayCourseList());
        System.out.println(instructor.displayStudentList());


//      Course course = new Course();
////      StudentEnrollment studentEnrollment = new StudentEnrollment();
//      TuitionFeePayment tuitionFeePayment = new TuitionFeePayment();
//      String choice = "0";
//      Scanner input = new Scanner(System.in);
//
//      System.out.println("====Tuition Fee Payment Output====");
//      System.out.println("Total tuition price: " + tuitionFeePayment.calculateTuitionFee(3, 0.10));
//      tuitionFeePayment.makePayment(2700);
//      System.out.println("Remaining balance: " + tuitionFeePayment.getRemainingBalance());
//      System.out.println("Transaction status: " + tuitionFeePayment.isFullyPaid());
//      System.out.println("");
//
//
//      System.out.println("=======SAMPLE OUTPUT=======");
//
//      Student student1 = new Student();
//      System.out.println("-------Students-------");
//      student1.mainTask();
//      student1.setPersonID("2024373521");
//      student1.setPersonName("Jaime Palacio");
//      student1.setCourse("BSIT");
//
//      studentEnrollment.addStudent(student1);
//
//      System.out.print("Student ID: " + student1.getPersonID());
//      System.out.print("\nStudent Name: " + student1.getName());
//      System.out.print("\nStudent Program: " + student1.getCourse());
//
//
//      //Instructors
//
//      Instructor instructor1 = new Instructor();
//      System.out.println("\n-------Instructors-------");
//      instructor1.mainTask();
//      instructor1.setPersonID("2024515521");
//      instructor1.setPersonName("Miguel Mercado");
//      instructor1.setCourse("Nursing");
//      System.out.print("Instructor ID: " + instructor1.getPersonID());
//      System.out.print("\nInstructor Name: " + instructor1.getName());
//      System.out.print("\nInstructor Program: " + instructor1.getCourse());

//      System.out.println("\n=====================");
//      System.out.println("SELECT AN OPTION");
//      System.out.println("=====================");
//
//      System.out.println("1-Add Student Info");
//      System.out.println("2-Add Instructor Info");
//
//
//      System.out.print("Select: ");
//      choice = input.nextLine();
//
//      switch(choice){
//        case "1":
//          System.out.println("=====Type 0 to stop=====");
//          String studentID = "Default";
//
//          while(true) {
//            ArrayList<Student> students = new ArrayList<>();
//
//            System.out.println("Set Student ID: ");
//            studentID = input.nextLine();
//
//            if(studentID == "0"){
//              for(int i = 0; i < students.size(); i++){
//                System.out.println("Student ID: " + students.get(i).getPersonID());
//                break;
//              }
//
//
//            }
//          }
  //    }

    }
}