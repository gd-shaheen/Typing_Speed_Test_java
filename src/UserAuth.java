import javax.swing.*;
import java.util.*;

public class UserAuth {
    private FileManager<User> list;
    private ArrayList<User> users;
    private static final String fileName = "user.dat";


    public UserAuth() {
        list = new FileManager<User>(fileName);
        users = list.load();
    }

    // Register
    public boolean register(String name, String pass) {
        if (name == null || pass == null) {
            return false;
        }
        if (name.trim().isEmpty() || pass.trim().isEmpty()) {
            return false;
        }
        if (userExists(name)) {
            return false;
        }

        users.add(new User(name, pass));
        list.save(users);
        return true;
    }

    // Login
    public boolean login(String name, String pass) {
        for (User u : users) {
            if (u.getUserName().equalsIgnoreCase(name) && u.getPassword().equals(pass)) {
                return true;
            }
        }
        return false;
    }


    private boolean userExists(String username) {
        for (User u : users) {
            if (u.getUserName().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }
    // Update or username or password
    public boolean updateUser(String name, String na, String pas) {
        boolean updated = false;
             if (userExists(name)) {
                 if (na == null || na.trim().isEmpty()) {
                     JOptionPane.showMessageDialog(
                             null,
                             "Please fill the text area first!",
                             "Username Required",
                             JOptionPane.WARNING_MESSAGE);
                               return false;
                 }
                 if (pas == null || pas.trim().isEmpty()) {
                     JOptionPane.showMessageDialog(
                             null,
                             "Please fill password area first!",
                             "Password Required",
                             JOptionPane.WARNING_MESSAGE);
                               return false;
                 }
                 for (User u : users) {
                     if (u.getUserName().equalsIgnoreCase(name)) {
                         //Updating specific index of arraylist
                         u.setUserName(na);
                         u.setPassword(pas);
                         updated = true;
                     }
                 }

                 // Saving updated user in file
                    list.save(users);
                 // Modifying Record
                 Record.updateRecord(name, na);
             }        return updated;
    }

}




