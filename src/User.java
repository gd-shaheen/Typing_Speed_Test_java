import java.io.Serializable;

public class User implements Serializable
{
    private String userName;
    private String password;

    public User(String name , String pswd){
        this.userName = name;
        this.password = pswd;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User: \n\t userName: "+ userName;
    }
}

