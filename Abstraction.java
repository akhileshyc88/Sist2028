abstract class ATM {
    abstract void withdraw();
}

class Bank extends ATM {
    void withdraw() {
        System.out.println("Rs.5000 withdrawn");
    }
}

class Abstraction {
    public static void main(String[] args) {
        ATM obj = new Bank();
        obj.withdraw();
    }
}