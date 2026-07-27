import javax.swing.*;
import java.awt.*;

public class TestFrame extends JFrame {

    JTextArea questionArea;
    JTextArea inputArea;
    JButton submitBtn;
    TypingTest test;
    long startTime;

    public TestFrame(TypingTest test) {
        this.test = test;

        setTitle("Typing Test");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //Top panel
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        JLabel instructionLabel = new JLabel("Type the following sentence:");
        instructionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

                // Question area
        questionArea = new JTextArea(3, 40);
        questionArea.setText(test.getText());
        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(new Font("Arial", Font.BOLD, 14));
        questionArea.setBackground(Color.gray);
        questionArea.setBorder(
                BorderFactory.createTitledBorder("Sentence")
        );

        JScrollPane questionScroll = new JScrollPane(questionArea);

        topPanel.add(instructionLabel, BorderLayout.NORTH);
        topPanel.add(questionScroll, BorderLayout.CENTER);

        // Input area

        inputArea = new JTextArea(5 , 40);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        inputArea.setFont(new Font("Arial", Font.PLAIN, 14));
        inputArea.setBorder(
                BorderFactory.createTitledBorder("Your Input:")
        );

        JScrollPane inputScroll = new JScrollPane(inputArea);

        // submit button

        submitBtn = new JButton("Submit");
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));

        // layout

        mainPanel.add(questionArea, BorderLayout.NORTH);
        mainPanel.add(inputArea, BorderLayout.CENTER);
        mainPanel.add(submitBtn, BorderLayout.SOUTH);

        add(mainPanel);

        startTime = System.currentTimeMillis();
        // Button action
        submitBtn.addActionListener(e -> {

            if (inputArea.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please type the sentence first!",
                        "Input Required",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            long endTime = System.currentTimeMillis();
            test.processResult(inputArea.getText(), startTime, endTime);
            dispose();
        });

        setVisible(true);
    }
}
