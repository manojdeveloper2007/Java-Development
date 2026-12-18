package $08_oops.$07_polymorphism;

interface Payment {
    void pay();
}

class UpiPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Pay using UPI.");
    }
}

class CreditCardPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Pay using CreditCard.");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment pay1 = new UpiPayment();
        pay1.pay();
        Payment pay2 = new CreditCardPayment();
        pay2.pay();
    }
}
