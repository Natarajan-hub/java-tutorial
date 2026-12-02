
class FundTransfer {

    void transfer(long accountNumber, double amount) {

        
       
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Transfer Mode: NEFT");
        System.out.println("Transaction Fee: Rs.0");
        System.out.println("Total Amount: Rs." + amount);
        
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.transfer(1234567890L, 5000.0);
    }
}
