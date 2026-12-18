package $08_oops.$05_interfaces;

class Ecommerce implements Authentication {

    @Override
    public void login() {
        System.out.println("Login successfully on ecommerce");
    }

    @Override
    public void logout() {
        System.out.println("Logout successfuly on ecommerce");
    }
}

class Banking implements Authentication {

    @Override
    public void login() {
        System.out.println("Banking app reach login");
    }

    @Override
    public void logout() {
        System.out.println("Banking app reach logout");
    }
}

public class Main {
    public static void main(String[] args) {
        Authentication obj1 = new Ecommerce();
        obj1.login();
        Authentication obj2 = new Banking();
        obj2.logout();
    }
}
