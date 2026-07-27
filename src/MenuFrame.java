import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    private String username;

    public MenuFrame(String username) {
        this.username = username;

        setTitle("Welcome: " + username);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(8, 1,5, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        panel.add(new JLabel("Logged in as: " + username, SwingConstants.CENTER));



        JButton englishBtn = new JButton("English Typing Test");
        JButton mathBtn = new JButton("Math Typing Test");
        JButton leaderboardBtn = new JButton("Show Leaderboard");
        JButton recordsBtn = new JButton("My Records");
        JButton updtbtn = new JButton("Update my data");
        JButton logoutBtn = new JButton("Logout");
        JButton exitBtn = new JButton("Exit");

        panel.add(englishBtn);
        panel.add(mathBtn);
        panel.add(leaderboardBtn);
        panel.add(recordsBtn);
        panel.add(updtbtn);
        panel.add(logoutBtn);
        panel.add(exitBtn);

        // Button actions
        englishBtn.addActionListener(e -> {
            Igenerator gen = new SentenceGen();
            TypingTest test = new EnglishTyping(gen, username);

            new TestFrame(test);
        });

        mathBtn.addActionListener(e -> {
            Igenerator gen = new MathGen();
            TypingTest test = new MathTyping(gen, username);
           new TestFrame(test);
        });

        leaderboardBtn.addActionListener(e -> {
            new LeaderBoardFrame();
        });

        recordsBtn.addActionListener(e -> {
            new RecordFrame(username);
        });
        updtbtn.addActionListener(e ->{
            new UpdateFrame(username);
                });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        add(panel);
        setVisible(true);
    }
}
