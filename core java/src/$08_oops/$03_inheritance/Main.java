package $08_oops.$03_inheritance;

class BankAccount {

    int balance;

    BankAccount() {
        this(0);
    }

    BankAccount(int amount) {
        this.balance = amount;
    }

    public void deposit(int amount) {
        System.out.println("deposit..");
    }
    public void withdraw(int amount) {
        System.out.println("withdraw..");
    }
}

//single level inheritance
class SavingsAccount extends BankAccount {

    SavingsAccount() {
        super();
    }

    SavingsAccount(int amount) {
        super(amount);
    }

    public void deposit(int amount) {
        System.out.println("Amount deposited");
    }
}

//Hierarchy
class A {
    public void greet() {
        System.out.println("Iam A");
    }
}

class B extends A {

}

class C extends A {

}

public class Main {
    public static void main(String[] args) {
        SavingsAccount obj = new SavingsAccount(1200);
        System.out.println(obj.balance);
    }
}
