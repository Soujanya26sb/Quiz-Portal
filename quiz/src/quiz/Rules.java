package quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Rules extends JFrame implements ActionListener {

    private String name;
    private JButton start, back;

    public Rules(String name) {
        this.name = name;

        setTitle("Quiz Rules");
        setSize(800, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Welcome " + name + " to Simple Minds");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 28));
        heading.setForeground(new Color(128, 0, 0));
        getContentPane().add(heading);

        JLabel rules = new JLabel();
        rules.setForeground(new Color(0, 0, 128));
        rules.setBounds(20, 90, 700, 350);
        rules.setFont(new Font("Stencil", Font.BOLD, 16));
        rules.setText(
            "<html>" +
                "1. You are trained to be a programmer and not a story teller, answer point to point" + "<br><br>" +
                "2. Do not unnecessarily smile at the person sitting next to you, they may also not know the answer" + "<br><br>" +
                "3. You may have lot of options in life but here all the questions are compulsory" + "<br><br>" +
                "4. Crying is allowed but please do so quietly." + "<br><br>" +
                "5. Only a fool asks and a wise answers (Be wise, not otherwise)" + "<br><br>" +
                "6. Do not get nervous if your friend is answering more questions, may be he/she is doing Jai Mata Di" + "<br><br>" +
                "7. Brace yourself, this paper is not for the faint hearted" + "<br><br>" +
                "8. May you know more than what John Snow knows, Good Luck" + "<br><br>" +
            "<html>"
        );
        getContentPane().add(rules);

        back = new JButton("Back");
        back.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        back.setBounds(250, 500, 100, 30);
        back.setBackground(new Color(0, 128, 0));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        getContentPane().add(back);

        start = new JButton("Start");
        start.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        start.setBounds(400, 500, 100, 30);
        start.setBackground(new Color(0, 0, 128));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        getContentPane().add(start);
        
        JLabel label_1 = new JLabel("");
        label_1.setIcon(new ImageIcon("C:\\Users\\sbsou\\Downloads\\question-quiz-test-faq-information-others-removebg-preview.png"));
        label_1.setBounds(12, 20, 758, 570);
        getContentPane().add(label_1);
        
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            String userID = JOptionPane.showInputDialog(this, "Enter your user ID:");
            if (userID != null && !userID.trim().isEmpty()) {
                new Quiz(userID).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "User ID is required to start the quiz.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Rules("User");
    }
}
