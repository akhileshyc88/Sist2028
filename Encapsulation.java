class Bank {
    private double balance = 5000;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}


class Encapsulation {
    public static void main(String[] args) {
        Bank obj = new Bank();

        obj.deposit(20000);
        System.out.println("Balance: " + obj.getBalance());
    }
}