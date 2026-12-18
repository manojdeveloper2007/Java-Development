package $08_oops.$06_encapsulation;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("manoj2007" , "manojboy562@gmail.com","12hgsadgjq",19);
        System.out.println(user1.getUsername());
        user1.changePassword("6naf7t1r2fweqf");
    }
}
