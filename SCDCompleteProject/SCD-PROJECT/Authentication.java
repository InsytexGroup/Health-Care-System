import java.util.*;

class Authentication {
    private String userID;
    private String name;
    private String email;
    private boolean isLoggedIn;

    private Stack<Date> loginHistory = new Stack<>();

    private static Authentication instance; // Singleton instance

    // Private constructor (only accessible inside the class)
    private Authentication(String userID, String name, String email) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.isLoggedIn = false;
    }

    // Public method to access the singleton instance
    public static Authentication getInstance(String userID, String name, String email) {
        if (instance == null) {
            instance = new Authentication(userID, name, email);
        }
        return instance;
    }

    // Login method
    public void login(String inputID) {
        if (inputID.equals(this.userID)) {
            isLoggedIn = true;
            loginHistory.push(new Date());
            System.out.println(" Login successful. Welcome, " + name + "!");
        } else {
            System.out.println(" Invalid ID.");
        }
    }

    // Logout method
    public void logout() {
        if (isLoggedIn) {
            isLoggedIn = false;
            System.out.println(" User logged out.");
        } else {
            System.out.println(" User not logged in.");
        }
    }

    // Show login history
    public void showLoginHistory() {
        System.out.println("Login history:");
        for (Date date : loginHistory) {
            System.out.println("- " + date.toString());
        }
    }

    // Check login status
    public boolean isLoggedIn() {
        return isLoggedIn;
    }
}
