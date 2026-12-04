package task4;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

public class Task4 {

  public static void main(String[] args) {
    // Add students to registry with dummy data
    Student[] sampleStudents = {
      new Student(1, "Alice", 85.5, 20),
      new Student(2, "Bob", 90.0, 22),
      new Student(3, "Charlie", 78.0, 19),
      new Student(1, "Alice", 85.5, 20), // Duplicate student for testing
      new Student(5, "David", 92.0, 21),
      new Student(6, "Eve", 88.0, 23),
      new Student(7, "Frank", 75.0, 24),
      new Student(8, "Grace", 95.0, 23),
      new Student(9, "Heidi", 80.0, 19),
      new Student(10, "Ivan", 82.0, 18),
    };


    // instantiates our student registry and then adds our sample data to it
    StudentRegistry registry = new StudentRegistry();
    for (Student student : sampleStudents) {
      registry.addStudent(student);
    }



    // Checking equality between students
    System.out.println("Equality Checking:");
    System.out.println("Student 1 equals Student 4: " + sampleStudents[0].equals(sampleStudents[3]));
    System.out.println("Student 1 equals Student 2: " + sampleStudents[0].equals(sampleStudents[1]));
    System.out.println("Student 1 equals Student 1: " + sampleStudents[0].equals(sampleStudents[1]));

    // Sort students by grade (natural ordering using the Double.compare method)
    Arrays.sort(sampleStudents, (s1, s2) -> {
      return Double.compare(s1.getGrade(), s2.getGrade());
    });

    // Display sorted students by grade (natural ordering)
    System.out.println("\n\nStudents sorted by grade:");
    for (Student student : sampleStudents) {
      System.out.printf("%-15s: %.1f%n", student.getName(), student.getGrade());
    }

    // Sort students by name using a custom comparator
    Arrays.sort(sampleStudents, (s1, s2) -> {
      return s1.compareByName(s2);
    });

    // Display sorted students by name using a custom comparator
    System.out.println("\n\nStudents sorted by name:");
    for (Student student : sampleStudents) {
      System.out.printf("%-15s: %.1f%n", student.getName(), student.getGrade());
    }

    // Find duplicate students and display them
    System.out.println("\n\nFinding Duplicate Students:");
    // Use a HashSet to track unique students based on their overridden hashCode method
    Set<Student> uniqueStudents = new HashSet<>();
    for (Student student : sampleStudents) {
      // The add method returns false if the student is already in the set, indicating a duplicate
      if (!uniqueStudents.add(student)) {
        // so if the student is a duplicate, we print it out
        System.out.println("Found duplicate: " + student.getName() + ": " + student.getGrade());
      }
    }

    // Search for students by ID
    int searchID = 3;
    System.out.println("\n\nSearching for Student with ID " + searchID + ":");
    for (Student student : sampleStudents) {
      if (student.getMatriculationNumber() == searchID) {
        System.out.println("Found: " + student.getName() + ": " + student.getGrade());
      }
    }

    // Search for students by Name
    String searchName = "Andrew";
    System.out.println("\n\nSearching for Students with name '" + searchName + "':");
    for (Student student : sampleStudents) {
      if (student.getName().equals(searchName)) {
        System.out.println("Found: " + student.getName() + ": " + student.getGrade());
      }
    }


    // Search for students by partial name match (case-insensitive)
    String partialName = "ali";
    System.out.println("\n\nSearching for Students with partial name match '" + partialName + "':");
    ArrayList<Student> partialNameStudents = registry.findStudentsByName(partialName);
    for (Student student : partialNameStudents) {
      System.out.println("Found: " + student.getName() + ": " + student.getGrade());
    }

    // Search for students by matriculation number range
    int minID = 5;
    int maxID = 7;
    System.out.println("\n\nSearching for Students with matriculation number range " + minID + " to " + maxID + ":");
    ArrayList<Student> idRangeStudents = registry.findStudentsByIDRange(minID, maxID);
    for (Student student : idRangeStudents) {
      System.out.println("Found: " + student.getName() + ": " + student.getGrade());
    }  


    // Search for students between a specific age range
    int minAge = 20;
    int maxAge = 22;
    System.out.println("\n\nSearching for Students with age range " + minAge + " to " + maxAge + ":");
    ArrayList<Student> ageRangeStudents = registry.findStudentsByAgeRange(minAge, maxAge);
    for (Student student : ageRangeStudents) {
      System.out.println("Found: " + student.getName() + ": " + student.getAge());
    }

    // demonstrate the difference between List, Set, and Map usage
    System.out.println("\n\nDemonstrating List, Set, and Map usage:");
    // List usage (ArrayList)
    ArrayList<Student> studentList = new ArrayList<>(Arrays.asList(sampleStudents));
    System.out.println("List size: " + studentList.size());
    // Set usage (HashSet)
    Set<Student> studentSet = new HashSet<>(Arrays.asList(sampleStudents));
    System.out.println("Set size (duplicates removed): " + studentSet.size());
    // Map usage (HashMap)
    // For demonstration, we can create a map of matriculation number to student name
    java.util.Map<Integer, String> studentMap = new java.util.HashMap<>();
    for (Student student : sampleStudents) {
      studentMap.put(student.getMatriculationNumber(), student.getName());  
    }
    System.out.println("Map size: " + studentMap.size());
    
  }
}
