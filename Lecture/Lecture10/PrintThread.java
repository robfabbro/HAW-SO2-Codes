package Lecture.Lecture10;

public class PrintThread extends Thread {

  @Override
  public void run() {
    System.out.println("Hooray, I'm thread!");
  }

}
