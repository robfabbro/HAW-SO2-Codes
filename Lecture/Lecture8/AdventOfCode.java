package Lecture.Lecture8;

import java.util.Map;
import java.util.HashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.PriorityQueue;

public class AdventOfCode {

  public static void main(String[] args) {
    // Read input from a file
    File inputFile = new File("./Lecture/Lecture8/puzzleInput.txt");

    // Create a priority queue to store the frequency of numbers, sorted from highest to lowest frequency
    PriorityQueue<Map.Entry<Integer, Integer>> highestFrequencies = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
    PriorityQueue<Map.Entry<Integer, Integer>> lowestFrequencies = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

    // variables to store the three numbers with the highest and lowest frequency
    Map.Entry<Integer, Integer> mostFrequentEntry = null;
    Map.Entry<Integer, Integer> secondMostFrequentEntry = null;
    Map.Entry<Integer, Integer> thirdMostFrequentEntry = null; 
    Map.Entry<Integer, Integer> leastFrequentEntry = null;
    Map.Entry<Integer, Integer> secondLeastFrequentEntry = null;
    Map.Entry<Integer, Integer> thirdLeastFrequentEntry = null;


    //read each line of the file and try and catch any exceptions that may occur
    try(Scanner scanner = new Scanner(inputFile)) {
      // while the scanner has a next line, read the line and try to parse it as an integer, if it fails, print an error message
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        try {
          int number = Integer.parseInt(line);
          // Update the frequency of the number in the map
          highestFrequencies.offer(Map.entry(number, highestFrequencies.stream().filter(entry -> entry.getKey() == number).map(Map.Entry::getValue).findFirst().orElse(0) + 1));
          lowestFrequencies.offer(Map.entry(number, lowestFrequencies.stream().filter(entry -> entry.getKey() == number).map(Map.Entry::getValue).findFirst().orElse(0) + 1));

          // Update the most frequent entries
          if (mostFrequentEntry == null || highestFrequencies.peek().getValue() > mostFrequentEntry.getValue()) {
            thirdMostFrequentEntry = secondMostFrequentEntry;
            secondMostFrequentEntry = mostFrequentEntry;
            mostFrequentEntry = highestFrequencies.peek();
          } else if (secondMostFrequentEntry == null || highestFrequencies.peek().getValue() > secondMostFrequentEntry.getValue()) {
            thirdMostFrequentEntry = secondMostFrequentEntry;
            secondMostFrequentEntry = highestFrequencies.peek();
          } else if (thirdMostFrequentEntry == null || highestFrequencies.peek().getValue() > thirdMostFrequentEntry.getValue()) {
            thirdMostFrequentEntry = highestFrequencies.peek();
          }

          // Update the least frequent entries
          if (leastFrequentEntry == null || lowestFrequencies.peek().getValue() < leastFrequentEntry.getValue()) {
            thirdLeastFrequentEntry = secondLeastFrequentEntry;
            secondLeastFrequentEntry = leastFrequentEntry;
            leastFrequentEntry = lowestFrequencies.peek();
          } else if (secondLeastFrequentEntry == null || lowestFrequencies.peek().getValue() < secondLeastFrequentEntry.getValue()) {
            thirdLeastFrequentEntry = secondLeastFrequentEntry;
            secondLeastFrequentEntry = lowestFrequencies.peek();   
          } else if (thirdLeastFrequentEntry == null || lowestFrequencies.peek().getValue() < thirdLeastFrequentEntry.getValue()) {
            thirdLeastFrequentEntry = lowestFrequencies.peek();
          } 
          

        } catch (NumberFormatException e) {
          System.err.println("Invalid number in input file: " + line);
        }
      }
    } catch (FileNotFoundException e) {
      System.err.println("File not found: " + e.getMessage());
      System.err.println("Exiting program.");
      return;
    }

    // Extract the numbers and frequencies from the entries
    int maxNumber = mostFrequentEntry != null ? mostFrequentEntry.getKey() : 0;
    int maxFrequency = mostFrequentEntry != null ? mostFrequentEntry.getValue() : 0;
    int secondMaxNumber = secondMostFrequentEntry != null ? secondMostFrequentEntry.getKey() : 0;
    int secondMaxFrequency = secondMostFrequentEntry != null ? secondMostFrequentEntry.getValue() : 0;
    int thirdMaxNumber = thirdMostFrequentEntry != null ? thirdMostFrequentEntry.getKey() : 0;
    int thirdMaxFrequency = thirdMostFrequentEntry != null ? thirdMostFrequentEntry.getValue() : 0;
    int minNumber = leastFrequentEntry != null ? leastFrequentEntry.getKey() : 0;
    int minFrequency = leastFrequentEntry != null ? leastFrequentEntry.getValue() : 0;
    int secondMinNumber = secondLeastFrequentEntry != null ? secondLeastFrequentEntry.getKey() : 0;
    int secondMinFrequency = secondLeastFrequentEntry != null ? secondLeastFrequentEntry.getValue() : 0;
    int thirdMinNumber = thirdLeastFrequentEntry != null ? thirdLeastFrequentEntry.getKey() : 0;
    int thirdMinFrequency = thirdLeastFrequentEntry != null ? thirdLeastFrequentEntry.getValue() : 0;

    System.out.println("Three numbers with the highest frequency:");
    System.out.println("1. Number: " + maxNumber + ", Frequency: " + maxFrequency);
    System.out.println("2. Number: " + secondMaxNumber + ", Frequency: " + secondMaxFrequency);
    System.out.println("3. Number: " + thirdMaxNumber + ", Frequency: " + thirdMaxFrequency);

    System.out.println("\nThree numbers with the lowest frequency:");
    System.out.println("1. Number: " + minNumber + ", Frequency: " + minFrequency);
    System.out.println("2. Number: " + secondMinNumber + ", Frequency: " + secondMinFrequency);
    System.out.println("3. Number: " + thirdMinNumber + ", Frequency: " + thirdMinFrequency);

    // calculate the product of the three numbers with the highest frequency
    long productHighFrequency = (long) maxNumber * secondMaxNumber * thirdMaxNumber;
    System.out.println("Product of the three numbers with the highest frequency: " + productHighFrequency);

    long productLowFrequency = (long) minNumber * secondMinNumber * thirdMinNumber;
    System.out.println("Product of the three numbers with the lowest frequency: " + productLowFrequency);

  }

}
