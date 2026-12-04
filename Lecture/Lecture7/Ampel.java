import javax.swing.*;
import java.awt.*;

public class Ampel extends JPanel {

  private final boolean green; // true: green light on, false: red light on

  Ampel(boolean green) {
    this.green = green;
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.DARK_GRAY);
    g.fillRect(70, 160, 10, 80); // pole
    g.fillRect(40, 10, 70, 160); // housing

    g.setColor(green ? Color.GRAY : Color.RED);
    g.fillOval(55, 20, 40, 40);
    g.setColor(Color.GRAY);
    g.fillOval(55, 70, 40, 40);
    g.setColor(green ? Color.GREEN : Color.GRAY);
    g.fillOval(55, 120, 40, 40);
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(150, 250);
  }
}
