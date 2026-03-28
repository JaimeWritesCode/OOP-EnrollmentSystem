package org.example.service;
import org.example.model.Course;

import java.util.ArrayList;

public class CourseRegistration implements CourseReg {
    private ArrayList<Course> courses = new ArrayList<>();

    @Override
    public void saveCourse(Course course) {
        courses.add(course);
    }

    @Override
    public void displayAllCourse() {
        for (Course course : courses) {
            System.out.println(courses);
        }
    }

    @Override
    public void updateCourse(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getcourseID() == course.getcourseID()) {
                courses.set(i, course);
                break;
            }
        }
    }

    @Override
    public String removeCourse(Course course) {
        if (courses.remove(course)) {
            System.out.println("A course has been removed.");
        }
        return "That course cannot be found.";
    }
}
