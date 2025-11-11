import java.util.ArrayList;
public class AuthSystem {
    private ArrayList<User> users;

    public AuthSystem() {
        users = new ArrayList<>();
    }

    public void registerUser(String username, String password, double initialBudget) {
        for (User u : users) {
            if (u.getName().equals(username)) {
                System.out.println("Username already exists");
                return;
            }
        }

        Budget budget = new Budget(initialBudget);
        users.add(new User(username, password, budget));
        System.out.println("Registration successful");
    }

    public void login(String username, String password) {
        for (User u : users) {
            if (u.getName().equals(username)) {
                if (u.checkPassword(password)) {
                    System.out.println("Login Successful, Welcome " + username);
                }
                else
                    System.out.println("Incorrect Password");

                return;
            }
        }
        System.out.println("User not found. \nSign up to make a new account");

    }
    // log out method pending...
    
}
