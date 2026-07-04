import java.util.Scanner;

public class Dashboard {
    private UserService userService;
    private BankService bankService;
    private TransactionService transactionService;
    private RechargeService rechargeService;
    private OTPService otpService;
    private Scanner scanner;
    private User loggedInUser;

    public Dashboard(UserService userService, BankService bankService, TransactionService transactionService, 
                     RechargeService rechargeService, OTPService otpService) {
        this.userService = userService;
        this.bankService = bankService;
        this.transactionService = transactionService;
        this.rechargeService = rechargeService;
        this.otpService = otpService;
        this.scanner = new Scanner(System.in);
        this.loggedInUser = null;
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n==================================");
            System.out.println("        PHONEPE CONSOLE");
            System.out.println("==================================");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    registerUserFlow();
                    break;
                case 2:
                    loginFlow();
                    break;
                case 3:
                    exit = true;
                    // Auto-saves upon exit
                    FileManager.saveData(userService.getUsers(), transactionService.getTransactions());
                    System.out.println("\nThank you for using PhonePe. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    private void registerUserFlow() {
        System.out.println("\n--- USER REGISTRATION ---");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();
        if (phone.isEmpty()) {
            System.out.println("Phone cannot be empty.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty.");
            return;
        }

        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }

        boolean success = userService.registerUser(name, phone, email, password);
        if (success) {
            User registered = userService.getUserByPhone(phone);
            System.out.println("\nRegistration Successful");
            System.out.println("UPI ID: " + registered.getUpiId());
        } else {
            System.out.println("\nRegistration Failed: Phone number is already registered.");
        }
    }

    private void loginFlow() {
        System.out.println("\n--- USER LOGIN ---");
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();

        User user = userService.login(phone, password);
        if (user != null) {
            // Generate and send OTP
            String otp = otpService.generateOTP();
            otpService.sendOTP(phone, otp);

            System.out.print("Enter OTP: ");
            String enteredOtp = scanner.nextLine().trim();

            if (otp.equals(enteredOtp)) {
                System.out.println("\nLogin Successful");
                loggedInUser = user;
                showDashboard();
            } else {
                System.out.println("\nLogin Failed: Incorrect OTP.");
            }
        } else {
            System.out.println("\nLogin Failed: Invalid phone number or password.");
        }
    }

    private void showDashboard() {
        boolean logout = false;
        while (!logout) {
            System.out.println("\n==========================");
            System.out.println("WELCOME TO PHONEPE");
            System.out.println("==========================");
            System.out.println("1. Profile");
            System.out.println("2. Add Bank Account");
            System.out.println("3. View Accounts");
            System.out.println("4. Send Money");
            System.out.println("5. Send Money To UPI");
            System.out.println("6. Check Balance");
            System.out.println("7. Mobile Recharge");
            System.out.println("8. Transaction History");
            System.out.println("9. Logout");
            System.out.print("Choose: ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    profileFlow();
                    break;
                case 2:
                    addBankFlow();
                    break;
                case 3:
                    bankService.viewAccounts(loggedInUser);
                    break;
                case 4:
                    sendMoneyFlow();
                    break;
                case 5:
                    sendMoneyToUpiFlow();
                    break;
                case 6:
                    transactionService.checkBalance(loggedInUser);
                    break;
                case 7:
                    mobileRechargeFlow();
                    break;
                case 8:
                    transactionService.viewTransactionHistory(loggedInUser);
                    break;
                case 9:
                    logout = true;
                    loggedInUser = null;
                    System.out.println("\nLogged out successfully.");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please enter a option from 1 to 9.");
            }
        }
    }

    private void profileFlow() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- PROFILE ---");
            System.out.println(loggedInUser);
            System.out.println("\n1 Change Name");
            System.out.println("2 Change Email");
            System.out.println("3 Change Password");
            System.out.println("4 Go Back");
            System.out.print("Choose option: ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine().trim();
                    if (!newName.isEmpty()) {
                        userService.changeName(loggedInUser, newName);
                        System.out.println("Name updated successfully.");
                    } else {
                        System.out.println("Name cannot be empty.");
                    }
                    break;
                case 2:
                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine().trim();
                    if (!newEmail.isEmpty()) {
                        userService.changeEmail(loggedInUser, newEmail);
                        System.out.println("Email updated successfully.");
                    } else {
                        System.out.println("Email cannot be empty.");
                    }
                    break;
                case 3:
                    System.out.print("Enter New Password: ");
                    String newPassword = scanner.nextLine().trim();
                    if (!newPassword.isEmpty()) {
                        userService.changePassword(loggedInUser, newPassword);
                        System.out.println("Password updated successfully.");
                    } else {
                        System.out.println("Password cannot be empty.");
                    }
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addBankFlow() {
        System.out.println("\n--- ADD BANK ACCOUNT ---");
        System.out.print("Enter Bank Name: ");
        String bankName = scanner.nextLine().trim();
        System.out.print("Enter Account Number: ");
        String accountNum = scanner.nextLine().trim();
        System.out.print("Enter IFSC: ");
        String ifsc = scanner.nextLine().trim();
        System.out.print("Enter Opening Balance: ");
        double balance = readDoubleInput();

        if (bankName.isEmpty() || accountNum.isEmpty() || ifsc.isEmpty() || balance < 0) {
            System.out.println("\nError: Invalid input details. Cannot link bank account.");
            return;
        }

        bankService.addBankAccount(loggedInUser, bankName, accountNum, ifsc, balance);
    }

    private void sendMoneyFlow() {
        System.out.println("\n--- SEND MONEY ---");
        BankAccount senderAccount = selectBankAccount(loggedInUser);
        if (senderAccount == null) return;

        System.out.print("Enter Receiver Phone Number: ");
        String receiverPhone = scanner.nextLine().trim();
        System.out.print("Enter Amount: ");
        double amount = readDoubleInput();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        transactionService.sendMoneyByPhone(loggedInUser, senderAccount, receiverPhone, amount, userService);
    }

    private void sendMoneyToUpiFlow() {
        System.out.println("\n--- SEND MONEY TO UPI ---");
        BankAccount senderAccount = selectBankAccount(loggedInUser);
        if (senderAccount == null) return;

        System.out.print("Enter Receiver UPI ID: ");
        String receiverUpi = scanner.nextLine().trim();
        System.out.print("Enter Amount: ");
        double amount = readDoubleInput();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        transactionService.sendMoneyByUpi(loggedInUser, senderAccount, receiverUpi, amount, userService);
    }

    private void mobileRechargeFlow() {
        System.out.println("\n--- MOBILE RECHARGE ---");
        BankAccount senderAccount = selectBankAccount(loggedInUser);
        if (senderAccount == null) return;

        System.out.print("Enter Mobile Number: ");
        String mobileNumber = scanner.nextLine().trim();
        System.out.print("Enter Operator (e.g. Jio, Airtel, Vi): ");
        String operator = scanner.nextLine().trim();
        System.out.print("Enter Recharge Amount: ");
        double amount = readDoubleInput();

        if (mobileNumber.isEmpty() || operator.isEmpty() || amount <= 0) {
            System.out.println("Invalid recharge details.");
            return;
        }

        rechargeService.rechargeMobile(loggedInUser, senderAccount, mobileNumber, operator, amount, transactionService);
    }

    private BankAccount selectBankAccount(User user) {
        if (user.getBankAccounts().isEmpty()) {
            System.out.println("\nError: Please link a bank account first.");
            return null;
        }
        if (user.getBankAccounts().size() == 1) {
            return user.getBankAccounts().get(0);
        }

        System.out.println("\nSelect Bank Account to use:");
        for (int i = 0; i < user.getBankAccounts().size(); i++) {
            System.out.println((i + 1) + ". " + user.getBankAccounts().get(i).getBankName() + 
                               " (A/C: " + user.getBankAccounts().get(i).getAccountNumber() + ")");
        }
        System.out.print("Choose (1-" + user.getBankAccounts().size() + "): ");
        int selection = readIntInput();

        if (selection < 1 || selection > user.getBankAccounts().size()) {
            System.out.println("Invalid selection.");
            return null;
        }
        return user.getBankAccounts().get(selection - 1);
    }

    private int readIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid numeric entry. Try again: ");
            }
        }
    }

    private double readDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid amount. Enter a valid decimal number: ");
            }
        }
    }
}
