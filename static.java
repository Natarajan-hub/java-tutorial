
class BankAccount {
    int accountNo;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    static void changeRate(double rate) {
        interestRate = rate;
    }

    static void calculateInterest(BankAccount a) {
        System.out.println("Account " + a.accountNo +
            " Interest: " + (a.balance * interestRate / 100));
    }
}

class Static {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Interest Rate: " + BankAccount.interestRate);
        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);

        BankAccount.changeRate(8.0);

        System.out.println("\nAfter Changing Interest Rate:");
        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
    }
}
