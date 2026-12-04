import javax.swing.*;
import java.awt.*;

public class HelloWorld {
  public HelloWorld() {
    // Window Creation
    JFrame frame = new JFrame("Menu example");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    frame.setSize(400, 300);
    frame.setLocation(50, 50);
    
    // Menu Bar Creation
    JMenuBar menuBar = new JMenuBar();
    frame.setJMenuBar(menuBar);
    JMenu menuFile = new JMenu("File");
    menuBar.add(menuFile);
    menuFile.add(new JMenuItem("Open"));
    menuFile.add(new JMenuItem("Save"));
    menuFile.addSeparator();
    menuFile.add(new JMenuItem("Exit"));
    JMenu menuHelp = new JMenu("Help");
    menuBar.add(menuHelp);
    menuHelp.add(new JMenuItem("Help"));
    menuHelp.add(new JMenuItem("About"));
    
    // Grid Layout
    // frame.setLayout(new GridLayout(2, 1));
    // ImageIcon image = new ImageIcon("./Lecture/Lecture7/icon.png");
    // Image originalImage = image.getImage();
    // Image scaledImage = originalImage.getScaledInstance(100, 50, Image.SCALE_SMOOTH);
    // ImageIcon resizedIcon = new ImageIcon(scaledImage);
    // JLabel label1 = new JLabel("Icon", resizedIcon, JLabel.CENTER);
    // label1.setHorizontalTextPosition(JLabel.CENTER);
    // label1.setVerticalTextPosition(JLabel.BOTTOM);
    // JLabel label2 = new JLabel("Right-aligned text");
    // label2.setHorizontalAlignment(JLabel.RIGHT);
    // label2.setBorder(BorderFactory.createEtchedBorder(Color.RED, Color.ORANGE));
    // frame.add(label1);
    // frame.add(label2);

    // Content Pane
    // Container contentPane = frame.getContentPane();
    // contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
    // contentPane.add(new JButton("Ready"));
    // contentPane.add(new JButton("Set"));
    // contentPane.add(new JButton("Go"));
    // contentPane.add(new JButton("Again"));
    // frame.pack();
    // frame.setVisible(true);

    //Nested Layouts
    // frame.setLayout(new GridLayout(2,2));
    // JLabel label1 = new JLabel("Top left");
    // label1.setHorizontalTextPosition(JLabel.CENTER);
    // label1.setVerticalTextPosition(JLabel.CENTER);
    // frame.add(label1);

    frame.add(new Ampel());
    frame.pack();
    frame.setVisible(true);


  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(HelloWorld::new);
  }
}