import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

public class LeaderBoardFrame extends JFrame {

    JTextArea area;

    public LeaderBoardFrame() {
        setTitle("Leaderboard");
        setSize(500,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"Rank", "User", "Test", "Score"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        LeaderBoard lb = new LeaderBoard();
        ArrayList<Record> top = lb.getTop();
        int Rank = 1;
        // Loop for adding each data to table
        for (Record r : top) {
            model.addRow(new Object[]{
                            Rank++,
                            r.getUserName(),
                            r.getTestType(),
                            r.getScore()});

        }
        JPanel pan = new JPanel(new GridLayout(1, 1));
        pan.setBorder(BorderFactory.createEmptyBorder(0,30, 30, 30));
        JButton can = new JButton("Cancel");
        pan.add(can);
        add(pan, BorderLayout.SOUTH);
        add(new JScrollPane(table));
        can.addActionListener(e ->{
            dispose();
        });
        setVisible(true);
    }
}
