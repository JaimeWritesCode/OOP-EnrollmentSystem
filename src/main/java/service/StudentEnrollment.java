package service;
import org.example.model.Student;
import java.util.ArrayList;


public class StudentEnrollment {
    private ArrayList<Student> students = new ArrayList();

    //create
    public void addStudent(Student student){
        students.add(student);
    }

    //read
    public void displayall(){
        System.out.println(students);
    }

    void updateStudent(){

    }
    //update
    public void updateStudent(Student student){
    for(int i = 0; i < students.size(); i++){
        if(students.get(i).getPersonID() == (student.getPersonID())){
            students.set(i, student);
            break;
        }
    }
    }

    //Delete

    }

