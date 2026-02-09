import javax.swing.*;
import java.awt.*;


public class RockPaperScissorsRunner {
    public static void main(String[] args) {
        RockPaperScissorsFrame frame = new RockPaperScissorsFrame();

        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Toolkit tk = Toolkit.getDefaultToolkit();

        Dimension screenSize = tk.getScreenSize();
        int screenWidth = screenSize.width;

        int frameWidth = (int) (screenWidth * 0.5);
        frame.setSize(frameWidth, frameWidth);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}
