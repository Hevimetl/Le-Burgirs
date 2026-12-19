package utility.objects;

import java.io.Serializable;

public class User implements Serializable {
    private String userName;
    private String password;
    private boolean isManager;

    public User(String userName, String password, boolean isManager) {
        this.userName = userName;
        this.password = password;
        this.isManager = isManager;
    }

    public User(String userName, String password) {
        this(userName, password, false);
    }

    public User() {
        this.isManager = false;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public boolean isManager() {
        return isManager;
    }


    public void setManager(boolean isManager) {
        this.isManager = isManager;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", isManager=" + isManager +
                '}';
    }
}
