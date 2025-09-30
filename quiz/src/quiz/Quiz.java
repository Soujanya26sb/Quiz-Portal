package quiz;

import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;

public class Quiz extends JFrame {
    private static final long serialVersionUID = 1L;
    private final String[][] questions = {
        {"Who developed the Java programming language?", "Microsoft", "Oracle", "Sun Microsystems", "Google"},
        {"In which year was the first version of Java released?", "1991", "1995", "1998", "2000"},
        {"What was the original name for Java?", "C++++", "Oak", "Pine", "Maple"},
        {"What does JVM stand for?", "Java Version Machine", "Java Virtual Mechanism", "Java Verified Module", "Java Virtual Machine"},
        {"Which of the following is responsible for converting bytecode into machine code?", "JDK", "JRE", "JVM", "Java Compiler"},
        {"What does JDK include?", "Only a compiler", "Only a runtime environment", "Both a compiler and a runtime environment", "None of the above"},
        {"Which of the following is NOT a part of the JRE?", "Bytecode verifier", "Classloader", "Java Compiler", "Java API classes"},
        {"What is the primary function of JRE?", "Compilation", "Debugging", "Execution", "Development"},
        {"Can you run a Java program without JRE?", "Yes", "No"},
        {"Which of the following is not a primitive data type in Java?", "byte", "String", "double", "short"}
    };

    private final String[] correctAnswers = {
        "Sun Microsystems", "1995", "Oak", "Java Virtual Machine", "JVM",
        "Both a compiler and a runtime environment", "Java Compiler", "Execution", "No", "String"
    };

    private final ButtonGroup[] answerGroups = new ButtonGroup[questions.length];
    private final JLabel timerLabel = new JLabel("Time Remaining: 20:00", JLabel.CENTER);
    private Timer timer;
    private int correctCount = 0;
    private int wrongCount = 0;
    private String userID;

    public Quiz(String userID) {
        this.userID = userID;

        setTitle("Simple Mind Quiz");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        getContentPane().add(mainPanel);

        JLabel titleLabel = new JLabel("Simple Mind Quiz", JLabel.CENTER);
        titleLabel.setBackground(new Color(128, 0, 128));
        titleLabel.setFont(new Font("Viner Hand ITC", Font.BOLD, 30));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel quizPanel = new JPanel();
        quizPanel.setBackground(new Color(255, 255, 255));
        quizPanel.setLayout(new GridLayout(questions.length, 1));
        mainPanel.add(new JScrollPane(quizPanel), BorderLayout.CENTER);

        for (int i = 0; i < questions.length; i++) {
            JPanel questionPanel = new JPanel(new GridLayout(5, 1));
            JLabel questionLabel = new JLabel((i + 1) + ". " + questions[i][0]);
            questionPanel.add(questionLabel);

            ButtonGroup group = new ButtonGroup();
            for (int j = 1; j < questions[i].length; j++) {
                JRadioButton optionButton = new JRadioButton(questions[i][j]);
                group.add(optionButton);
                questionPanel.add(optionButton);
            }
            answerGroups[i] = group;
            quizPanel.add(questionPanel);
        }

        JPanel southPanel = new JPanel(new GridLayout(2, 1));
        mainPanel.add(southPanel, BorderLayout.SOUTH);
        timerLabel.setBackground(new Color(255, 0, 0));
        timerLabel.setFont(new Font("Stencil", Font.PLAIN, 16));

        southPanel.add(timerLabel);

        JButton submitButton = new JButton("Submit");
        submitButton.setBackground(new Color(0, 128, 0));
        submitButton.setFont(new Font("Stencil", Font.PLAIN, 16));
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitQuiz();
            }
        });
        southPanel.add(submitButton);

        startTimer();
    }

    private void startTimer() {
        timer = new Timer(1000, new ActionListener() {
            int timeRemaining = 20 * 60;

            @Override
            public void actionPerformed(ActionEvent e) {
                int minutes = timeRemaining / 60;
                int seconds = timeRemaining % 60;
                timerLabel.setText(String.format("Time Remaining: %02d:%02d", minutes, seconds));
                if (timeRemaining <= 0) {
                    timer.stop();
                    submitQuiz();
                }
                timeRemaining--;
            }
        });
        timer.start();
    }

    private void submitQuiz() {
        if (timer != null) {
            timer.stop();
        }

        correctCount = 0;
        wrongCount = 0;

        for (int i = 0; i < questions.length; i++) {
            String selectedAnswer = getSelectedAnswer(i);
            if (selectedAnswer != null) {
                if (selectedAnswer.equals(correctAnswers[i])) {
                    correctCount++;
                } else {
                    wrongCount++;
                }
            } else {
                wrongCount++;
            }
        }

        int marksObtained = correctCount * 1; 
        saveScoreToDatabase(userID, marksObtained);

        JOptionPane.showMessageDialog(this, "Quiz Completed!\nCorrect Answers: " + correctCount
                + "\nWrong Answers: " + wrongCount + "\nMarks Obtained: " + marksObtained + "/" + questions.length);
    }

    private String getSelectedAnswer(int questionIndex) {
        for (AbstractButton button : Collections.list(answerGroups[questionIndex].getElements())) {
            if (button.isSelected()) {
                return button.getText();
            }
        }
        return null;
    }

    private void saveScoreToDatabase(String userID, int score) {
        Connection con = null;
        PreparedStatement pst = null;

        try {            
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz", "root", "");
            String checkQuery = "SELECT COUNT(*) FROM student WHERE userID = ?";
            pst = con.prepareStatement(checkQuery);
            pst.setString(1, userID);
            ResultSet rs = pst.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                String updateQuery = "UPDATE student SET score = ? WHERE userID = ?";
                pst = con.prepareStatement(updateQuery);
                pst.setInt(1, score);
                pst.setString(2, userID);
                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Score updated successfully for user: " + userID);
                } else {
                    System.out.println("Failed to update score for user: " + userID);
                }
            } else {
                String insertQuery = "INSERT INTO scores (userID, score) VALUES (?, ?)";
                pst = con.prepareStatement(insertQuery);
                pst.setString(1, userID);
                pst.setInt(2, score);
                int rowsAffected = pst.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Score inserted successfully for user: " + userID);
                } else {
                    System.out.println("Failed to insert score for user: " + userID);
                }
            }

        } catch (Exception e) {
            System.out.println("Failed to update/insert score: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                System.out.println("Failed to close database connection: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        String userID = JOptionPane.showInputDialog(null, "Enter your user ID:", "User ID", JOptionPane.PLAIN_MESSAGE);

        if (userID != null && !userID.trim().isEmpty()) {
            EventQueue.invokeLater(() -> new Quiz(userID).setVisible(true));
        } else {
            JOptionPane.showMessageDialog(null, "User ID is required to start the quiz.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}