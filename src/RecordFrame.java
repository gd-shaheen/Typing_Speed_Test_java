import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.*;

public class RecordFrame extends JFrame {

    JTextArea area;

    public RecordFrame(String username) {
        setTitle("My Records");
        setSize(600,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {
                "User", "Test Type", "WPM", "Time(sec)", "Accuracy", "Score"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        ArrayList<Record> list = Record.readRecords();
        for (Record r : list) {
            if (r.getUserName().equalsIgnoreCase(username)) {
               model.addRow(new Object[]{
                       r.getUserName(),r.getTestType(),
                       r.getWpm(), r.getTime(),
                       r.getAccuracy() , r.getScore()

               });
            }
        } JPanel pan = new JPanel(new GridLayout(1, 1));
        pan.setBorder(BorderFactory.createEmptyBorder(0,30, 30, 30));
        JButton can = new JButton("Cancel");
        pan.add(can);
        add(pan, BorderLayout.SOUTH);
        can.addActionListener(e ->{
            dispose();
        });

        add(new JScrollPane(table));

        setVisible(true);
    }
}
