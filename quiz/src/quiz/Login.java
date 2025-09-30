package quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener{
 
    JButton rules, back;
    JTextField tfname;
    
    Login() {
    	setTitle("Login");
        getContentPane().setBackground(Color.WHITE);
        getContentPane().setLayout(null);
        
        JLabel image = new JLabel(new ImageIcon("C:\\Users\\sbsou\\Downloads\\login.jpeg"));
        image.setBounds(0, 0, 557, 448);
        getContentPane().add(image);
        
        JLabel heading = new JLabel("Simple Minds");
        heading.setBounds(670, 53, 300, 45);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 40));
        heading.setForeground(new Color(128, 0, 0));
        getContentPane().add(heading);
        
        JLabel name = new JLabel("Enter your name");
        name.setBounds(697, 133, 300, 20);
        name.setFont(new Font("Viner Hand ITC", Font.BOLD, 25));
        name.setForeground(new Color(128, 0, 0));
        getContentPane().add(name);
        
        tfname = new JTextField();
        tfname.setForeground(new Color(0, 0, 0));
        tfname.setBounds(670, 198, 300, 25);
        tfname.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        getContentPane().add(tfname);
        
        rules = new JButton("Rules");
        rules.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        rules.setBounds(850, 282, 120, 25);
        rules.setBackground(new Color(255, 255, 255));
        rules.setForeground(new Color(128, 0, 0));
        rules.addActionListener(this);
        getContentPane().add(rules);
        
        back = new JButton("Back");
        back.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        back.setBounds(670, 282, 120, 25);
        back.setBackground(new Color(255, 255, 255));
        back.setForeground(new Color(128, 0, 0));
        back.addActionListener(this);
        getContentPane().add(back);
        
        setSize(1065, 495);
        setLocation(200, 150);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == rules) {
            String name = tfname.getText();
            setVisible(false);
            new Rules(name);
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}