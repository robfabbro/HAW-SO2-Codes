package task6;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.FileReader;

public class PersonDataManager {
  public void saveToFile(List<Person> persons, String filename) throws ExceptionDataPersistence {
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
      writer.println("MatriculationNumber,FirstName,LastName,Age");
      for (Person person : persons) {
        writer.printf("%d,%s,%s,%d%n",
            person.getId(),
            person.getFirstName(),
            person.getLastName(),
            person.getAge());
      }
    } catch (IOException e) {
      throw new ExceptionDataPersistence("Failed to save person data", e);
    }
  }

  public List<Person> loadFromFile(String filename) throws ExceptionDataPersistence {
    List<Person> persons = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
      String line = reader.readLine(); // Skip header
      while ((line = reader.readLine()) != null) {
        try {
          Person person = parsePersonLine(line);
          persons.add(person);
        } catch (IllegalArgumentException e) {
          System.err.println("Skipping invalid line: " + line);
        }
      }
    } catch (IOException e) {
      throw new ExceptionDataPersistence("Failed to load person data", e);
    }
    return persons;
  }

  private Person parsePersonLine(String line) {
    String[] parts = line.split(",");
    if (parts.length == 4) {
      throw new IllegalArgumentException("Invalid data format");
    }
    // Parse and validate data, throw exceptions for invalid formats
    return new Student(parts[1], parts[2]);
  }
}