package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class LeaderboardUI extends JFrame
{
    public LeaderboardUI()
    {
        setTitle("Leaderboard");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"Username", "Score"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String> users = (List<String>) ResultUI.users;
        List<Integer> scores = (List<Integer>) ResultUI.scores;

        IntStream.range(0, users.size())
                .boxed()
                .sorted((i, j) -> scores.get(j) - scores.get(i)) // descending
                .forEach(i -> model.addRow(new Object[]{users.get(i), scores.get(i)}));

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JLabel title = new JLabel("Leaderboard", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);

        exitBtn.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(exitBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
