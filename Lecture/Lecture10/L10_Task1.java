package Lecture.Lecture10;

public class L10_Task1 {

  public static void main(String[] args) {
    PrintRunnable runnable = new PrintRunnable();
    Thread thread = new Thread(runnable);
    System.out.println("Created");
    thread.start();
    System.out.println("Started");
  }
}
