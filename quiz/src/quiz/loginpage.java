package quiz;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.ImageIcon;
import java.awt.Color;

public class loginpage extends JFrame {

    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    loginpage frame = new loginpage();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public loginpage() {
    	setTitle("LoginPage");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 439, 455);
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUsername = new JLabel("USERNAME");
        lblUsername.setForeground(new Color(128, 0, 0));
        lblUsername.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblUsername.setBounds(20, 45, 138, 48);
        contentPane.add(lblUsername);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        usernameField.setBounds(180, 48, 123, 30);
        contentPane.add(usernameField);
        usernameField.setColumns(10);

        JLabel lblPassword = new JLabel("PASSWORD");
        lblPassword.setForeground(new Color(128, 0, 0));
        lblPassword.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblPassword.setBounds(20, 106, 129, 36);
        contentPane.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        passwordField.setBounds(180, 108, 123, 30);
        contentPane.add(passwordField);

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setForeground(new Color(128, 0, 0));
        btnLogin.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        btnLogin.setBounds(47, 225, 123, 48);
        contentPane.add(btnLogin);

        JButton btnBack = new JButton("BACK");
        btnBack.setForeground(new Color(128, 0, 0));
        btnBack.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        btnBack.setBounds(47, 299, 123, 48);
        contentPane.add(btnBack);

        JCheckBox chckbxNewCheckBox = new JCheckBox("show password");
        chckbxNewCheckBox.setForeground(new Color(128, 0, 0));
        chckbxNewCheckBox.setFont(new Font("Viner Hand ITC", Font.BOLD, 16));
        chckbxNewCheckBox.setBounds(104, 166, 143, 30);
        contentPane.add(chckbxNewCheckBox);
        
        JLabel label = new JLabel("");
        label.setIcon(new ImageIcon("C:\\Users\\sbsou\\OneDrive\\Pictures\\Saved Pictures\\pngtree-2fa-two-steps-authentication-password-secure-notice-login-verification-or-sms-with-code-a-smartphone-for-website-in-flat-vector-illustration-picture-image_7943753.png"));
        label.setBounds(20, 13, 668, 576);
        contentPane.add(label);

        chckbxNewCheckBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (chckbxNewCheckBox.isSelected()) {
                    passwordField.setEchoChar((char) 0); 
                } else {
                    passwordField.setEchoChar('*'); 
                }
            }
        });

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(contentPane, "Login Successful");

                    RegistrationForm registrationForm = new RegistrationForm();
                    registrationForm.setVisible(true);
                    dispose();  
                } else {
                    JOptionPane.showMessageDialog(contentPane, "Invalid Username or Password");
                }
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); 
            }
        });
    }
}
