import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.Toolkit;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;
    JLabel statusLabel;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(350, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        panel.setBackground(Color.BLACK);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 50));
            buttons[i].setFocusPainted(false);
            buttons[i].setBackground(Color.WHITE);
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        statusLabel = new JLabel("Player X Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton resetBtn = new JButton("Reset");
        resetBtn.setFont(new Font("Arial", Font.BOLD, 14));
        resetBtn.addActionListener(e -> resetGame());

        add(statusLabel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(resetBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().equals("")) return;

        Toolkit.getDefaultToolkit().beep(); // 🔊 sound

        if (playerX) {
            clicked.setText("X");
            clicked.setForeground(Color.RED);
            statusLabel.setText("Player O Turn");
        } else {
            clicked.setText("O");
            clicked.setForeground(Color.BLUE);
            statusLabel.setText("Player X Turn");
        }

        playerX = !playerX;

        checkWinner();
    }

    void checkWinner() {
        int[][] winPatterns = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };    

        for (int[] pattern : winPatterns) {
            String b1 = buttons[pattern[0]].getText();
            String b2 = buttons[pattern[1]].getText();
            String b3 = buttons[pattern[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {

                // 🎨 highlight winning cells
                buttons[pattern[0]].setBackground(Color.YELLOW);
                buttons[pattern[1]].setBackground(Color.YELLOW);
                buttons[pattern[2]].setBackground(Color.YELLOW);

                Toolkit.getDefaultToolkit().beep(); // 🔊 win sound
                JOptionPane.showMessageDialog(this, "Player " + b1 + " Wins!");

                resetGame();
                return;
            }
        }
    }

    void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
            b.setBackground(Color.WHITE);
        }
        playerX = true;
        statusLabel.setText("Player X Turn");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
