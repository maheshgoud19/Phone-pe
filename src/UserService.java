import java.util.ArrayList;

public class UserService {
    private ArrayList<User> users;

    public UserService() {
        this.users = new ArrayList<>();
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    public User getUserByPhone(String phone) {
        for (User user : users) {
            if (user.getPhoneNumber().equals(phone)) {
                return user;
            }
        }
        return null;
    }

    public User getUserByUpi(String upi) {
        for (User user : users) {
            if (user.getUpiId().equalsIgnoreCase(upi)) {
                return user;
            }
        }
        return null;
    }

    public boolean registerUser(String name, String phone, String email, String password) {
        if (getUserByPhone(phone) != null) {
            return false; // Phone already registered
        }

        // Clean name to generate a unique UPI ID
        String cleanName = name.replaceAll("\\s+", "").toLowerCase();
        String candidateUpi = cleanName + "@phonepe";
        int counter = 1;
        while (getUserByUpi(candidateUpi) != null) {
            candidateUpi = cleanName + counter + "@phonepe";
            counter++;
        }

        User newUser = new User(name, phone, email, password, candidateUpi);
        users.add(newUser);
        return true;
    }

    public User login(String phone, String password) {
        User user = getUserByPhone(phone);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public void changeName(User user, String newName) {
        if (user != null) {
            user.setName(newName);
        }
    }

    public void changeEmail(User user, String newEmail) {
        if (user != null) {
            user.setEmail(newEmail);
        }
    }

    public void changePassword(User user, String newPassword) {
        if (user != null) {
            user.setPassword(newPassword);
        }
    }
}
