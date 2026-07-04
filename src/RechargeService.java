public class RechargeService {

    public boolean rechargeMobile(User user, BankAccount account, String mobileNumber, String operator, double amount, TransactionService transactionService) {
        if (account.getBalance() < amount) {
            System.out.println("\nRecharge Failed: Insufficient balance in the selected bank account.");
            return false;
        }

        if (account.withdraw(amount)) {
            // Log as a transaction in TransactionService
            String receiverInfo = mobileNumber + " (" + operator + ")";
            transactionService.recordRecharge(user.getPhoneNumber(), receiverInfo, amount);

            System.out.println("\nRecharge Successful!");
            System.out.println("Mobile " + mobileNumber + " (" + operator + ") recharged with ₹" + amount);
            System.out.println("Remaining Balance in " + account.getBankName() + ": ₹" + account.getBalance());
            return true;
        }

        System.out.println("\nRecharge Failed: Transaction error.");
        return false;
    }
}
