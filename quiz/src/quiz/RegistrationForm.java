package quiz;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.ImageIcon;
import java.awt.Color;

public class RegistrationForm extends JFrame {

    private JPanel contentPane;
    private JTextField textName;
    private JTextField textEmail;
    private JTextField textMobile;
    private JTextField textAddress;
    private JTextField textUserID;
    private JPasswordField passwordField;
    private JComboBox<String> comboGender;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    RegistrationForm frame = new RegistrationForm();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public RegistrationForm() {
    	setTitle("RegistrationForm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 520, 587);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(192, 192, 192));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblRegistrationForm = new JLabel("REGISTRATION FORM");
        lblRegistrationForm.setForeground(new Color(0, 0, 128));
        lblRegistrationForm.setFont(new Font("Viner Hand ITC", Font.BOLD, 25));
        lblRegistrationForm.setBounds(97, 13, 290, 44);
        contentPane.add(lblRegistrationForm);

        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(new Color(128, 0, 0));
        lblName.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblName.setBounds(50, 70, 100, 30);
        contentPane.add(lblName);

        textName = new JTextField();
        textName.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        textName.setBounds(194, 69, 200, 30);
        contentPane.add(textName);
        textName.setColumns(10);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(new Color(128, 0, 0));
        lblEmail.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblEmail.setBounds(50, 125, 100, 30);
        contentPane.add(lblEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        textEmail.setBounds(194, 126, 200, 30);
        contentPane.add(textEmail);
        textEmail.setColumns(10);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setForeground(new Color(128, 0, 0));
        lblGender.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblGender.setBounds(50, 187, 100, 30);
        contentPane.add(lblGender);

        comboGender = new JComboBox<>();
        comboGender.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        comboGender.addItem("Select");
        comboGender.addItem("Male");
        comboGender.addItem("Female");
        comboGender.addItem("Other");
        comboGender.setBounds(194, 188, 200, 30);
        contentPane.add(comboGender);

        JLabel lblMobile = new JLabel("Mobile:");
        lblMobile.setForeground(new Color(128, 0, 0));
        lblMobile.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblMobile.setBounds(50, 252, 100, 30);
        contentPane.add(lblMobile);

        textMobile = new JTextField();
        textMobile.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        textMobile.setBounds(194, 253, 200, 30);
        contentPane.add(textMobile);
        textMobile.setColumns(10);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setForeground(new Color(128, 0, 0));
        lblAddress.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblAddress.setBounds(50, 307, 100, 30);
        contentPane.add(lblAddress);

        textAddress = new JTextField();
        textAddress.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        textAddress.setBounds(194, 308, 200, 30);
        contentPane.add(textAddress);
        textAddress.setColumns(10);

        JLabel lblUserID = new JLabel("User ID:");
        lblUserID.setForeground(new Color(128, 0, 0));
        lblUserID.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblUserID.setBounds(50, 362, 100, 30);
        contentPane.add(lblUserID);

        textUserID = new JTextField();
        textUserID.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        textUserID.setBounds(194, 363, 200, 30);
        contentPane.add(textUserID);
        textUserID.setColumns(10);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setForeground(new Color(128, 0, 0));
        lblPassword.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        lblPassword.setBounds(50, 417, 100, 30);
        contentPane.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Viner Hand ITC", Font.BOLD, 13));
        passwordField.setBounds(194, 418, 200, 30);
        contentPane.add(passwordField);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        btnSubmit.setBounds(152, 482, 100, 30);
        btnSubmit.setBackground(new Color(0, 128, 0));
        btnSubmit.setForeground(Color.WHITE);
        contentPane.add(btnSubmit);

        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textName.getText();
                String email = textEmail.getText();
                String gender = (String) comboGender.getSelectedItem();
                String mobile = textMobile.getText();
                String address = textAddress.getText();
                String userID = textUserID.getText();
                String password = new String(passwordField.getPassword());

                if (name.isEmpty() || email.isEmpty() || gender.equals("Select") || mobile.isEmpty() || address.isEmpty() || userID.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(contentPane, "Please fill out all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Class.forName("com.mysql.jdbc.Driver");
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz", "root", "");
                    String query = "INSERT INTO student(name, email, gender, mobile, address, userID, password, score, reg_date) VALUES (?, ?, ?, ?, ?, ?, ?, 0, NOW())";
                    PreparedStatement pstmt = con.prepareStatement(query);
                    pstmt.setString(1, name);
                    pstmt.setString(2, email);
                    pstmt.setString(3, gender);
                    pstmt.setString(4, mobile);
                    pstmt.setString(5, address);
                    pstmt.setString(6, userID);
                    pstmt.setString(7, password);
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(contentPane, "Registration Successful");
                    con.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(contentPane, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });

        JButton btnNext = new JButton("Next");
        btnNext.setFont(new Font("Viner Hand ITC", Font.BOLD, 20));
        btnNext.setBounds(294, 482, 100, 30);
        btnNext.setBackground(new Color(0, 0, 128));
        btnNext.setForeground(Color.WHITE);
        contentPane.add(btnNext);

        btnNext.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                Login loginFrame = new Login();
                loginFrame.setVisible(true);
            }
        });
        
        JLabel label = new JLabel("");
        label.setBounds(399, 27, 56, 16);
        contentPane.add(label);
    }
}
