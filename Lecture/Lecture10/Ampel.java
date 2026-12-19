package Lecture.Lecture10;

import javax.swing.*;
import java.awt.*;

public class Ampel extends JPanel {

  private int count; // true: green light on, false: red light on

  Ampel(int count) {
    this.count = count;
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.DARK_GRAY);
    g.fillRect(70, 160, 10, 80); // pole
    g.fillRect(40, 10, 70, 160); // housing

    g.setColor(count == 0 ? Color.RED : Color.GRAY);
    g.fillOval(55, 20, 40, 40);
    g.setColor(count == 1 ? Color.ORANGE : Color.GRAY);
    g.fillOval(55, 70, 40, 40);
    g.setColor(count == 2 ? Color.GREEN : Color.GRAY);
    g.fillOval(55, 120, 40, 40);
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(150, 250);
  }
}
