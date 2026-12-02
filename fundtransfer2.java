
class FundTransfer2 {

    void transfer(String mobileNumber, int amount) {

      
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Transfer Mode: Mobile Wallet");
        
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.transfer("9876543210", 5000);
    }
}
