package Lecture.Lecture10;

import javax.swing.*;
import java.awt.*;

public class L10_Task2 {

  public void main(String args[]) throws Exception {
    // Window Creation
    JFrame frame = new JFrame("Menu example");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    frame.setSize(400, 400);
    frame.setLocation(50, 50);

    int on_off = 0;

    while(true){
      Component drawn = frame.add(new Ampel(on_off));
      frame.pack();
      frame.setVisible(true);
      try{
        Thread.sleep(1000);
      } catch(Exception e){
        throw new InterruptedException();
      }
      frame.remove(drawn);
      on_off = (on_off + 1) % 3;
    }


  }
}