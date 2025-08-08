import javax.swing.*;
import java.awt.*;

public class HitAMole {
    int boardWidth = 600;
    int boardHeight = 650;

    JFrame frame = new JFrame("Mario: Hit A Mole");
    JLabel label = new JLabel();
    JPanel panel = new JPanel();
    JPanel bPanel = new JPanel();

    JButton[] buttons = new JButton[9];

    ImageIcon moleIcon;
    ImageIcon plantIcon;

    HitAMole() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        label.setFont(new Font("Arial", Font.PLAIN, 50));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setText("Score: 0");
        label.setOpaque(true);

        panel.setLayout(new BorderLayout());
        panel.add(label);
        frame.add(panel, BorderLayout.NORTH);
        bPanel.setLayout(new GridLayout(3, 3));

//        plantIcon = new ImageIcon(getClass().getResource("./piranha.png"));
//        moleIcon = new ImageIcon(getClass().getResource("./monty.png"));
        Image plantImg = new ImageIcon(getClass().getResource("./piranha.png")).getImage();
        plantIcon = new ImageIcon(plantImg.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
//        bPanel.setBackground(Color.BLUE);

        for(int i = 0;i < 9;i++) {
            JButton tile = new JButton();
            buttons[i] = tile;
            bPanel.add(tile);
            tile.setIcon(plantIcon);
        }
        frame.add(bPanel);
    }
}
