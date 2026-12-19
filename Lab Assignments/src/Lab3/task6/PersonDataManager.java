package task6;

import java.util.List;
import java.util.ArrayList;
import java.lang.reflect.Field;
import java.io.*;

public class PersonDataManager {

  public void saveToFileCSV(List<Person> persons, String filename) throws ExceptionDataPersistence {
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
      writer.println("ID,FirstName,LastName,Age");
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

  public void saveToFileJson(List<Person> persons, String filename) throws ExceptionDataPersistence {
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
      writer.println("[");
      for (Person person : persons) {
        writer.write(convertObjToJsonString(person));
      }
      writer.println("]");
    } catch (IOException e) {
      throw new ExceptionDataPersistence("Failed to save person data", e);
    }
  }

  public static String convertObjToJsonString(Object obj) throws ExceptionDataPersistence {
    StringBuilder json = new StringBuilder("{");
    Class<?> clazz = obj.getClass();
    Field[] fields = clazz.getDeclaredFields();

    for (int i = 0; i < fields.length; i++) {
      Field field = fields[i];
      field.setAccessible(true);
      Object value;
      try {
        value = field.get(obj);
        System.err.println(field);
      } catch (IllegalAccessException e) {
        throw new ExceptionDataPersistence("Failed to save person data", e);
      }

      // Escape quotes in strings
      String name = "\"" + field.getName() + "\":\"";
      if (value instanceof String) {
        String val = (String) value;
        json.append(name).append(escapeJson(val));
      } else {
        json.append(name).append(value).append("\"");
      }
    }

    json.append("},");

    return json.toString();
  }

  private static String escapeJson(String s) {
    return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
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
    if (parts.length != 4) {
      throw new IllegalArgumentException("Invalid data format");
    }
    int convertedAge = -1;
    try {
      convertedAge = Integer.parseInt(parts[3]);
    } catch(Exception e){
      throw new IllegalArgumentException("Invalid data format");
    }
    // Parse and validate data, throw exceptions for invalid formats
    return new Person(parts[1], parts[2], convertedAge);
  }
}