package Lecture.Lecture9;

import java.util.Scanner;
import java.io.*;
import java.lang.Math;

public class L9_Task1 {

  public static void main(String[] args) throws IOException {


    File txtFile = new File("test.txt");

    if(!txtFile.createNewFile()){
      System.out.println("Mate it is already here");
    }

    try(BufferedWriter bw = new BufferedWriter(new FileWriter("test.txt"))) {
      bw.write("To be...");
      bw.newLine();
      bw.write("or not to be...");
      bw.newLine();
    } finally {
      System.out.println("Wir haben geschrieben");
    }
    
    
    try(BufferedReader br = new BufferedReader(new FileReader("test.txt"))){
      String line1 = br.readLine();
      System.out.println("Line 1: " + line1);
      String line2 = br.readLine();
      System.out.println("Line 2: " + line2);
    } finally {
      System.out.println("Wir haben gelesen");
    }

  }

}
