//package service;
//import org.example.model.Person;
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class PersonEnrollment {
//    private ArrayList<Person> personArrayList = new ArrayList();
//    Scanner scan = new Scanner(System.in);
//
//    //Create
//    public void addPerson(Person person){
//        personArrayList.add(person);
//    }
//
//    //Read
//    public void displayAll(){
//        System.out.println(personArrayList);
//    }
//
//
//    //Update
//    public void updatePerson(Person person){
//     for(int i = 0; i < personArrayList.size(); i++){
//         if(personArrayList.get(i).getPersonID() == (person.getPersonID())){
//             System.out.print("Enter name: ");
//             String name = scan.nextLine();
//
//             System.out.print("Enter age: ");
//             int age = scan.nextInt();
//
//             personArrayList.set(i, new Person(person.getPersonID(), name, age));
//             break;
//         }
//     }
//    }
//
//    //Remove
//    public String delete(Person person) {
//        for (int i = 0; i < personArrayList.size(); i++) {
//            if (personArrayList.get(i).getPersonID() == (person.getPersonID())) {
//                personArrayList.remove(i);
//                return "Successfully Deleted";
//            }
//        }
//        return "Error";
//    }
//
//}
//
//
