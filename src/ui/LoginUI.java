package ui;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame
{
    JTextField usernameField;
    JPasswordField passwordField;

    public LoginUI()
    {
        setTitle("Quiz Login");
        setSize(350, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40)); // padding

        JLabel title = new JLabel("Welcome to Quiz App", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameField = new JTextField(15);
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField = new JPasswordField(15);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JButton loginBtn = new JButton("Login");
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setBackground(new Color(70, 130, 180));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));

        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(userLabel);
        mainPanel.add(usernameField);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(passLabel);
        mainPanel.add(passwordField);
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(loginBtn);

        add(mainPanel);

        loginBtn.addActionListener(e -> {
            String user = usernameField.getText();
            if (user.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "Enter a username!");
                return;
            }
            new QuizUI(user).setVisible(true);
            dispose();
        });
    }
}
