package entity;

public class User {
    private int id;
    private String fullName;
    private String iin;
    private String email;
    private String password;

    public User(String fullName, String iin, String email, String password) {
        this.fullName = fullName;
        this.iin = iin;
        this.email = email;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public String getIin() {
        return iin;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}