package $08_oops.$06_encapsulation;

public class User {
    private String username;
    private String email;
    private String password;
    private int age;

    public User(String username , String email , String password , int age) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.age = age;
    }

    public void changePassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }
}
