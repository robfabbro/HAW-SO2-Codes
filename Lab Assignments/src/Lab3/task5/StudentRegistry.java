package task5;

import java.util.ArrayList;
import java.util.List;

public class StudentRegistry {

  private ArrayList<Student> students = new ArrayList<>();
  private List<StudentObserver> observers = new ArrayList<>();

  public StudentRegistry() {
    students = new ArrayList<Student>();
    observers = new ArrayList<StudentObserver>();
  }

  //getters and setters
  public ArrayList<Student> getStudents() {
    return students;
  }

  // ************************
  //SORTING METHODS
  // ************************
  // sort the students by name in ascending order
  public void sortByName() {
    students.sort((s1, s2) -> s1.getFullName().compareTo(s2.getFullName()));
  }

  // sort the students by matriculation number in ascending order
  public void sortByStudentID() {
    students.sort((s1, s2) -> Integer.compare(s1.getMatriculationNumber(), s2.getMatriculationNumber()));
  }

  // ************************
  //SEARCH METHODS
  // ************************
  // find students by partial name match (case-insensitive)
  public ArrayList<Student> findStudentsByName(String name) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getFullName().toLowerCase().contains(name.toLowerCase())) {
        result.add(student);
      }
    }
    return result;
  }

  // find students by matriculation number range
  public ArrayList<Student> findStudentsByIDRange(int minID, int maxID) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getMatriculationNumber() >= minID && student.getMatriculationNumber() <= maxID) {
        result.add(student);
      }
    }
    return result;
  }

  // find students older than a specific age
  public ArrayList<Student> findStudentsOlderThan(int age) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getAge() > age) {
        result.add(student);
      }
    }
    return result;
  }

  // find students younger than a specific age
  public ArrayList<Student> findStudentsYoungerThan(int age) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getAge() < age) {
        result.add(student);
      }
    }
    return result;
  }

  // find students by age range
  public ArrayList<Student> findStudentsByAgeRange(int minAge, int maxAge) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getAge() >= minAge && student.getAge() <= maxAge) {
        result.add(student);
      }
    }
    return result;
  }

  // ************************
  //OBSERVER MANAGEMENT METHODS
  // ************************
  public void addObserver(StudentObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(StudentObserver observer) {
    observers.remove(observer);
  }


  // ************************
  // OBSERVER NOTIFICATION METHODS
  // ************************

  private void notifyStudentAdded(Student student) {
    for (StudentObserver observer : observers) {
      observer.onStudentAdded(student);
    }
  }

  private void notifyStudentRemoved(Student student) {
    for (StudentObserver observer : observers) {
      observer.onStudentRemoved(student);
    }
  }

  private void notifyStudentModified(Student student) {
    for (StudentObserver observer : observers) {
      observer.onStudentModified(student);
    }
  }

  // ************************
  // STUDENT MANAGEMENT METHODS
  // ************************
  public void addStudent(Student student) {
    students.add(student);
    notifyStudentAdded(student);
  }

  public void removeStudent(Student student) {
    students.remove(student);
    notifyStudentRemoved(student);
  }

  public void modifyStudent(Student student, String newFirstName, String newLastName, int newAge) {
    student.setFirstName(newFirstName);
    student.setLastName(newLastName);
    student.setAge(newAge);
    notifyStudentModified(student);
  }


}
