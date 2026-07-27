import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UpdateFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
        public UpdateFrame(String username){

            setTitle("User Updatation:");
            setSize(400, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout(10, 10));
            JLabel title = new JLabel("Updating " + username, JLabel.CENTER);
            add(title,BorderLayout.NORTH);

           // Panel for taking username and password again
            JPanel main = new JPanel(new GridLayout(4,2));
            main.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));

            //add labelled area of username
            main.add(new JLabel("Username"));
            userField = new JTextField();
            main.add(userField);
            // Adding empty labels in between to show better appearance
            main.add(new JLabel(""));
            main.add(new JLabel(""));

            //add labelled area to password
            main.add(new JLabel("Password"));
            passField = new JPasswordField();
            main.add(passField);
            add(main, BorderLayout.CENTER);
            // Maintaining Display


            // Making another panel for buttons
            JPanel btn = new JPanel(new GridLayout(1, 2));
            btn.setBorder(BorderFactory.createEmptyBorder(40, 30, 20, 30));
            // Making buttons
            JButton updtbtn = new JButton("Update");
            JButton backbtn = new JButton("Back");

            // Adding buttons to panel
            btn.add(updtbtn);
            btn.add(backbtn);
            add(btn, BorderLayout.SOUTH);
            // Action performed by buttons

            UserAuth a = new UserAuth();

            updtbtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                  if (a.updateUser(username, userField.getText(),
                            new String(passField.getPassword()))){
                      JOptionPane.showMessageDialog(null,"Username updated Successfully!");
                      dispose();
                      new MenuFrame(userField.getText());
                  }
                }});
            backbtn.addActionListener(e ->{
                dispose();
            });

            setVisible(true);




        }
}
