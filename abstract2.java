
abstract class BankAccount {
    final int accNo;
    final double minBalance = 1000;
    double balance;

    BankAccount(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }

    abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int no, double bal) {
        super(no, bal);
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required!");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int no, double bal) {
        super(no, bal);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

class Abstract2 {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(101, 5000);
        CurrentAccount c = new CurrentAccount(102, 3000);

        s.deposit(1000);
        s.withdraw(2000);
        s.display();

        System.out.println();

        c.deposit(500);
        c.withdraw(2000);
        c.display();
    }
}
