import java.util.ArrayList;

public class TransactionService {
    private ArrayList<Transaction> transactions;

    public TransactionService() {
        this.transactions = new ArrayList<>();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    private boolean sendMoney(User sender, BankAccount senderAccount, User receiver, double amount) {
        if (senderAccount.getBalance() < amount) {
            System.out.println("\nPayment Failed: Insufficient balance in the selected bank account.");
            return false;
        }

        if (receiver.getBankAccounts().isEmpty()) {
            System.out.println("\nPayment Failed: The receiver has not linked any bank account to their PhonePe yet.");
            return false;
        }

        // Deposit to receiver's primary (first linked) account
        BankAccount receiverAccount = receiver.getBankAccounts().get(0);

        if (senderAccount.withdraw(amount)) {
            receiverAccount.deposit(amount);
            
            // Record transaction
            Transaction txn = new Transaction(sender.getPhoneNumber(), receiver.getPhoneNumber(), amount, "SEND");
            transactions.add(txn);
            
            System.out.println("\nPayment Successful!");
            System.out.println("Sent ₹" + amount + " to " + receiver.getName());
            System.out.println("Remaining Balance in " + senderAccount.getBankName() + ": ₹" + senderAccount.getBalance());
            return true;
        }
        
        System.out.println("\nPayment Failed: Transaction error.");
        return false;
    }

    public boolean sendMoneyByPhone(User sender, BankAccount senderAccount, String receiverPhone, double amount, UserService userService) {
        User receiver = userService.getUserByPhone(receiverPhone);
        if (receiver == null) {
            System.out.println("\nPayment Failed: Receiver phone number not registered on PhonePe.");
            return false;
        }
        if (sender.getPhoneNumber().equals(receiverPhone)) {
            System.out.println("\nPayment Failed: Cannot send money to yourself.");
            return false;
        }
        return sendMoney(sender, senderAccount, receiver, amount);
    }

    public boolean sendMoneyByUpi(User sender, BankAccount senderAccount, String receiverUpi, double amount, UserService userService) {
        User receiver = userService.getUserByUpi(receiverUpi);
        if (receiver == null) {
            System.out.println("\nPayment Failed: UPI Not Found.");
            return false;
        }
        if (sender.getUpiId().equalsIgnoreCase(receiverUpi)) {
            System.out.println("\nPayment Failed: Cannot send money to yourself.");
            return false;
        }
        return sendMoney(sender, senderAccount, receiver, amount);
    }

    public void checkBalance(User user) {
        if (user.getBankAccounts().isEmpty()) {
            System.out.println("\nNo bank accounts linked to check balance.");
            return;
        }

        System.out.println("\n==================================");
        System.out.println("CHECK BALANCE");
        System.out.println("==================================");
        for (BankAccount account : user.getBankAccounts()) {
            System.out.println(account.getBankName());
            System.out.println("Balance:\n₹" + account.getBalance());
            System.out.println("----------------");
        }
    }

    public void viewTransactionHistory(User user) {
        boolean found = false;
        System.out.println("\n==================================");
        System.out.println("TRANSACTION HISTORY");
        System.out.println("==================================");
        
        // Loop backward to show recent transactions first
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction txn = transactions.get(i);
            if (txn.getSenderPhone().equals(user.getPhoneNumber()) || 
                txn.getReceiverIdentifier().equals(user.getPhoneNumber()) || 
                txn.getReceiverIdentifier().equalsIgnoreCase(user.getUpiId())) {
                
                System.out.println(txn);
                System.out.println("----------------------------------");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No transaction history available.");
        }
    }

    public void recordRecharge(String senderPhone, String mobileNumber, double amount) {
        Transaction txn = new Transaction(senderPhone, mobileNumber, amount, "RECHARGE");
        transactions.add(txn);
    }
}
