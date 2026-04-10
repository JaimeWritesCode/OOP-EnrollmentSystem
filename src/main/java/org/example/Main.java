package org.example;
import org.example.model.*;
import org.example.service.CampusRegistrar;
import org.example.service.CourseRegistration;
import org.example.service.StudentRegistration;
import org.example.service.StudentRegistrationImpl;

import java.util.*;

public class Main {
    public static void main(String[] args) {

      Course c1 = new Course("2022555666", "Information Management", "BS Information Management");
      List<Course> courses = new ArrayList<>();

      courses.add(c1);


      Student s1 = new Student("2022111333", "Jaime", 21);
      List<Student> students = new ArrayList<>();

        Instructor instructor = new Instructor("2022111333", "Neon", courses, students, 30);

      System.out.println(instructor.getName());

      students.add(s1);

      System.out.println(instructor.displayCourseList());
        System.out.println(instructor.displayStudentList());

      System.out.println("===============Starting point===========================");
      Student student = new Student();
      System.out.print("Student ");
      student.mainTask();


      System.out.print("Instructor ");
      instructor.mainTask();

      CourseRegistration courseRegistration = new CourseRegistration();
      StudentRegistration studentRegistration = new StudentRegistrationImpl();



      Student s2 = new Student("2024373884", "Imase", 24);
      CampusRegistrar campusRegistrar = new CampusRegistrar(studentRegistration);

      studentRegistration.saveStudent(s1);
      studentRegistration.saveStudent(s2);

    campusRegistrar.displAllStudent();

      System.out.println("=====Scanner=====");

      Scanner input = new Scanner(System.in);

      System.out.println("Options");
      System.out.println("1 - Add a single student");

      System.out.print("Input option: ");
      String option = input.nextLine();

      switch(option){
        case "1":
          StudentRegistration newStudentRegistration = new StudentRegistrationImpl();

          System.out.print("Input student ID: ");
          String studentID = input.nextLine();

          System.out.print("Input student name: ");
          String studentName = input.nextLine();

          System.out.print("Input student age: ");
          int studentAge = input.nextInt();

          Student newStudent = new Student(studentID, studentName, studentAge);
          studentRegistration.saveStudent(newStudent);

          campusRegistrar.displAllStudent();
      }

    }

    //Turn everything into campus registrar ex CampusRegistrar.saveCourse(new Course());

  //StudentRegistrayionImpl studentRegistration = new StudentRegistration;
  //CourseRegistration courseRegistration = new CourseRegistration();

  //CampusRegistrar campusRegistrar = new CampusRegistrar(studentRegistration);
}