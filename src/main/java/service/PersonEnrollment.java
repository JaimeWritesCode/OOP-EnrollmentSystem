package service;
import org.example.model.Person;
import java.util.ArrayList;

public class PersonEnrollment {
    private ArrayList<Person> persons = new ArrayList();

    //Create
    public void addPerson(Person person){
        persons.add(person);
    }

    //Read
    public void displayAll(){
        System.out.println(persons);
    }


    //Update
    public void updatePerson(Person person){
     for(int i = 0; i < persons.size(); i++){
         if(persons.get(i).getName().equals(person.getName())){
             persons.set(i, person);
         }
     }
    }

    //Remove


    @Override
    public String toString() {
        return "PersonEnrollment{" +
                "persons=" + persons +
                '}';
    }
}

