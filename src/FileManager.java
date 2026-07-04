import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String USERS_FILE = DATA_DIR + "/users.ser";
    private static final String TRANSACTIONS_FILE = DATA_DIR + "/transactions.ser";

    public static void saveData(ArrayList<User> users, ArrayList<Transaction> transactions) {
        try {
            File dir = new File(DATA_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Save Users (This automatically serializes BankAccounts because it's a field in User)
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
                oos.writeObject(users);
            }

            // Save Transactions
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRANSACTIONS_FILE))) {
                oos.writeObject(transactions);
            }

            System.out.println("\n[System] All data saved successfully.");
        } catch (IOException e) {
            System.err.println("\n[System Error] Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadData(UserService userService, TransactionService transactionService) {
        File usersFile = new File(USERS_FILE);
        File transactionsFile = new File(TRANSACTIONS_FILE);

        if (usersFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(usersFile))) {
                ArrayList<User> loadedUsers = (ArrayList<User>) ois.readObject();
                userService.setUsers(loadedUsers);
                System.out.println("[System] Loaded users database successfully.");
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("[System Error] Error loading users: " + e.getMessage());
            }
        } else {
            System.out.println("[System] No existing user records found. Starting fresh.");
        }

        if (transactionsFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(transactionsFile))) {
                ArrayList<Transaction> loadedTransactions = (ArrayList<Transaction>) ois.readObject();
                transactionService.setTransactions(loadedTransactions);
                System.out.println("[System] Loaded transactions database successfully.");
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("[System Error] Error loading transactions: " + e.getMessage());
            }
        } else {
            System.out.println("[System] No existing transaction records found. Starting fresh.");
        }
    }
}
