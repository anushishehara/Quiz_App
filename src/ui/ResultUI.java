package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ResultUI extends JFrame
{

    public static final List<String> users = new ArrayList<>();
    public static final List<Integer> scores = new ArrayList<>();

    public ResultUI(String username, int score)
    {
        setTitle("Result");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));


        users.add(username);
        scores.add(score);

        JLabel resultLabel = new JLabel(username + ", your score: " + score, SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(resultLabel);

        JButton retryBtn = new JButton("Retry Quiz");
        JButton leaderboardBtn = new JButton("Leaderboard");
        JButton exitBtn = new JButton("Exit");

        add(retryBtn);
        add(leaderboardBtn);
        add(exitBtn);


        retryBtn.addActionListener(e -> {
            new QuizUI(username).setVisible(true);
            dispose();
        });

               leaderboardBtn.addActionListener(e -> {
            new LeaderboardUI().setVisible(true);
            dispose();
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }
}
