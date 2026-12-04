package task4;

import java.util.ArrayList;

public class StudentRegistry {

  private ArrayList<Student> students = new ArrayList<>();


  public void addStudent(Student student) {
    students.add(student);
  }

  public ArrayList<Student> getStudents() {
    return students;
  }

  public void sortByName() {
    students.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
  }

  public void sortByStudentID() {
    students.sort((s1, s2) -> Integer.compare(s1.getMatriculationNumber(), s2.getMatriculationNumber()));
  }

  // find students by partial name match (case-insensitive)
  public ArrayList<Student> findStudentsByName(String name) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getName().toLowerCase().contains(name.toLowerCase())) {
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

  //find students by age range
  public ArrayList<Student> findStudentsByAgeRange(int minAge, int maxAge) {
    ArrayList<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getAge() >= minAge && student.getAge() <= maxAge) {
        result.add(student);
      }
    }
    return result;
  }

}
