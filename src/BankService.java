public class BankService {

    public void addBankAccount(User user, String bankName, String accountNumber, String ifsc, double openingBalance) {
        BankAccount account = new BankAccount(bankName, accountNumber, ifsc, openingBalance);
        user.addBankAccount(account);
        System.out.println("\nBank Account Linked Successfully!");
    }

    public void viewAccounts(User user) {
        if (user.getBankAccounts().isEmpty()) {
            System.out.println("\nNo bank accounts linked to your PhonePe account yet.");
            return;
        }

        System.out.println("\n==================================");
        System.out.println("YOUR BANK ACCOUNTS");
        System.out.println("==================================");
        int index = 1;
        for (BankAccount account : user.getBankAccounts()) {
            System.out.println(index);
            System.out.println("Bank:\n" + account.getBankName());
            System.out.println("Account:\n" + account.getAccountNumber());
            System.out.println("Balance:\n" + account.getBalance());
            System.out.println("----------------");
            index++;
        }
    }
}
