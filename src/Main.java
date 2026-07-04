public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        BankService bankService = new BankService();
        TransactionService transactionService = new TransactionService();
        RechargeService rechargeService = new RechargeService();
        OTPService otpService = new OTPService();

        // Load existing database files if they exist
        FileManager.loadData(userService, transactionService);

        // Start Dashboard Loop
        Dashboard dashboard = new Dashboard(
            userService,
            bankService,
            transactionService,
            rechargeService,
            otpService
        );
        dashboard.start();
    }
}
