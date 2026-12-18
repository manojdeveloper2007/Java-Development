package $09_exceptionHandling;
// custom exception
class InsufficentException extends Exception {
    InsufficentException() {
        super("Insufficient amount to withdraw");
    }
}

class CustomException extends Exception {
    CustomException(String message) {
        super(message);
    }
}

class Bank {
    private float balance;

    public Bank(float amount) {
        this.balance = amount;
    }

    public void deposit(float amount) throws CustomException {
        if (amount < 0) {
            throw new CustomException("Amount cannot be negative");
        }
        this.balance += amount;
    }

    public void withdraw(float amount) throws InsufficentException {
        if (amount > this.balance) {
            throw new InsufficentException();
        }

        this.balance -= amount;
    }

    public float getBalance() {
        return this.balance;
    }
}

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(1000f);

        try {
            bank.deposit(2000f);
            System.out.println("Amount : "+bank.getBalance());
            bank.withdraw(1200f);
            System.out.println("After withdraw : "+bank.getBalance());
            bank.deposit(-213);
        }

        catch (CustomException e) {
            System.out.println(e.getMessage());
        }

        catch (InsufficentException e) {
            System.out.println(e.getMessage());
        }

    }
}
