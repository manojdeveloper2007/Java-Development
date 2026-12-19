package $11_multithreading;

class Bank extends Thread {
    private float amount;
    public Bank(float amount) {
        this.amount = amount;
    }

    synchronized public void deposit(float amount) {
        this.amount += amount;
        System.out.println(Thread.currentThread().getName() + " Deposit amount "+amount);
    }

    synchronized public void withdraw(float amount) throws ArithmeticException {
        if (this.amount < amount) {
            throw new ArithmeticException("Insufficient amount");
        }

        this.amount -= amount;
        System.out.println(Thread.currentThread().getName() + " Withdraw amount "+amount);
    }

    synchronized public float getBalance() {
        return this.amount;
    }

}

public class Main {
    public static void main(String[] args) {
        Bank obj = new Bank(2000);
        try {
            Thread thread1 = new Thread(() -> {
                for (int i = 0; i < 3; i++) {
                    obj.deposit((i * 100) + 500);
                }

                System.out.println(obj.getBalance());
                for (int i = 0; i < 3; i++) {
                    obj.withdraw(2000);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                }
            });
            thread1.start();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
