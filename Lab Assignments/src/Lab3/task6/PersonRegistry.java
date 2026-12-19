package task6;

import java.util.ArrayList;
import java.util.List;

public class PersonRegistry {

  private ArrayList<Person> persons = new ArrayList<>();
  private List<InterfaceObserver> observers = new ArrayList<>();

  public PersonRegistry() {
    persons = new ArrayList<Person>();
    observers = new ArrayList<InterfaceObserver>();
  }

  // getters and setters
  public ArrayList<Person> getPersons() {
    return persons;
  }

  public void displayAllPersons() {

      System.out.println("\nDISPLAYING ALL PERSON DATA");
      System.out.println("----------------------------------\n");

    int personCount = 0;
    for(Person person : persons){
      personCount++;
      System.out.println("---------- Person "+ personCount +" ----------");
      person.displayInfo();
    }
    if(personCount == 0){
      System.out.println("PersonRegistry is currently empty...\n\n");
    }
  }

  // ************************
  // SORTING METHODS
  // ************************
  // sort the persons by name in ascending order
  public void sortByName() {
    persons.sort((s1, s2) -> s1.getFullName().compareTo(s2.getFullName()));
  }

  // sort the persons by matriculation number in ascending order
  public void sortByID() {
    persons.sort((s1, s2) -> Integer.compare(s1.getId(), s2.getId()));
  }

  // ************************
  // SEARCH METHODS
  // ************************
  // find persons by partial name match (case-insensitive)
  public ArrayList<Person> findPersonsByName(String name) {
    ArrayList<Person> result = new ArrayList<>();
    for (Person person : persons) {
      if (person.getFullName().toLowerCase().contains(name.toLowerCase())) {
        result.add(person);
      }
    }
    return result;
  }

  // find persons by matriculation number range
  public ArrayList<Person> findStudentsByIDRange(int minID, int maxID) {
    ArrayList<Person> result = new ArrayList<>();
    for (Person person : persons) {
      if (person.getId() >= minID && person.getId() <= maxID) {
        result.add(person);
      }
    }
    return result;
  }

  // find persons older than a specific age
  public ArrayList<Person> findStudentsOlderThan(int age) {
    ArrayList<Person> result = new ArrayList<>();
    for (Person person : persons) {
      if (person.getAge() > age) {
        result.add(person);
      }
    }
    return result;
  }

  // find persons younger than a specific age
  public ArrayList<Person> findStudentsYoungerThan(int age) {
    ArrayList<Person> result = new ArrayList<>();
    for (Person person : persons) {
      if (person.getAge() < age) {
        result.add(person);
      }
    }
    return result;
  }

  // find persons by age range
  public ArrayList<Person> findStudentsByAgeRange(int minAge, int maxAge) {
    ArrayList<Person> result = new ArrayList<>();
    for (Person person : persons) {
      if (person.getAge() >= minAge && person.getAge() <= maxAge) {
        result.add(person);
      }
    }
    return result;
  }

  // ************************
  // OBSERVER MANAGEMENT METHODS
  // ************************
  public void addObserver(InterfaceObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(InterfaceObserver observer) {
    observers.remove(observer);
  }

  // ************************
  // OBSERVER NOTIFICATION METHODS
  // ************************

  private void notifyPersonAdded(Person person) {
    for (InterfaceObserver observer : observers) {
      observer.onPersonAdded(person);
    }
  }

  private void notifyPersonRemoved(Person person) {
    for (InterfaceObserver observer : observers) {
      observer.onPersonRemoved(person);
    }
  }

  private void notifyPersonModified(Person person) {
    for (InterfaceObserver observer : observers) {
      observer.onPersonModified(person);
    }
  }

  // ************************
  // STUDENT MANAGEMENT METHODS
  // ************************
  public void addPerson(Person person) {
    persons.add(person);
    notifyPersonAdded(person);
  }

  public void removeStudent(Person person) {
    persons.remove(person);
    notifyPersonRemoved(person);
  }

  public void modifyPerson(Person person, String newFirstName, String newLastName, int newAge) {
    person.setFirstName(newFirstName);
    person.setLastName(newLastName);
    person.setAge(newAge);
    notifyPersonModified(person);
  }

}
