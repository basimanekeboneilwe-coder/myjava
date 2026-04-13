package myjava;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * 
 * @Keboneilwe
 */
public class myjava {
    
    private static String storedFirstName = "";
    private static String storedLastName = "";
    private static String storedUsername = "";
    private static String storedPassword = "";
    private static String storedCell = "";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME");

        // Create an instance of the Login class (which contains the required methods)
        Login login = new Login();

        boolean registered = false;
        boolean loggedIn = false;

        System.out.println("REGISTRATION");
        
        //REQUEST USER TO ENTER FIRST NAME
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        
        //REQUEST USER TO ENTER LAST NAME
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();
        
        //REQUEST USER TO ENTER USERNAME
        System.out.print("Enter a username (must contain '_' and be max 5 characters): ");
        String username = input.nextLine();
        
        //REQUEST USER TO ENTER PASSWORD 
        System.out.print("Enter a password (8+ chars, 1 capital, 1 number, 1 special char): ");
        String password = input.nextLine();
        
        //REQUEST USER TO ENTER CELL NUMERS
        System.out.print("Enter your SA cell number (e.g., +27831234567): ");
        String cell = input.nextLine();

        // Call registerUser to validate and store details
        String regResult = login.registerUser(firstName, lastName, username, password, cell);
        System.out.println("\n" + regResult);

        // If registration succeeded, store the details in our static variables for login later
        if (regResult.startsWith("Welcome") || regResult.contains("successfully")) {
            // Actually registerUser already stores internally, but we also need to store in our static fields for loginUser to work.
            // Better: registerUser will set the stored variables. But because we
        }

        // After registration, if successful, proceed to login
        if (registeredSuccessfully(regResult)) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Enter your username: ");
            String loginUser = input.nextLine();
            System.out.print("Enter your password: ");
            String loginPass = input.nextLine();

            boolean loginOk = login.loginUser(loginUser, loginPass);
            String loginStatusMsg = login.returnLoginStatus(loginUser, loginPass);
            System.out.println(loginStatusMsg);
        } else {
            System.out.println("\nRegistration failed. Please restart the program and try again.");
        }

        input.close();
    }

    // Helper to check if registration success message indicates success
    private static boolean registeredSuccessfully(String regMsg) {
        return regMsg.contains("successfully") || regMsg.contains("Welcome");
    }
}

/**
 * Login class containing the six required methods.
 * Stores user details after successful registration.
 */
class Login {
    // Fields to hold the registered user's data
    private String firstName = "";
    private String lastName = "";
    private String username = "";
    private String password = "";
    private String cellNumber = "";

    // ---------- 1. checkUserName ----------
    /**
     * Checks if username has an underscore '_' and is max 5 characters long.
     * @param username The username to check
     * @return true if valid, false otherwise
     */
    public boolean checkUserName(String username) {
        // Must contain underscore and length <= 5
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // ---------- 2. checkPasswordComplexity ----------
    /**
     * Password rules: at least 8 chars, one capital letter, one number, one special character.
     * Special characters: any non-letter non-digit (e.g., !@#$%^&* etc.)
     * @param password The password to check
     * @return true if meets all rules, false otherwise
     */
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasCapital && hasNumber && hasSpecial;
    }

    // ---------- 3. checkCellPhoneNumber ----------
    /**
     * Validates South African cell number format: starts with +27 followed
     * Total length = 12 characters (including '+'). No spaces allowed.
     * @param cell The cell number string
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber(String cell) {
        if (cell == null) return false;
        // Regex: starts with +27, then exactly 9 digits (0-9)
        return cell.matches("\\+27[0-9]{9}");
    }

    // ---------- 4. registerUser ----------
    /**
     * Validates all inputs using the three check methods, and if valid, stores the user data.
     * Returns appropriate success or error message exactly as required by the brief.
     * @param firstName User's first name
     * @param lastName  User's last name
     * @param username  Desired username
     * @param password  Desired password
     * @param cell      Cell number
     * @return String message (success or specific error)
     */
    public String registerUser(String firstName, String lastName, String username, String password, String cell) {
        // Check username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        // Check password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        // Check cell number
        if (!checkCellPhoneNumber(cell)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // All valid - store the data
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellNumber = cell;

        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nRegistration successful!";
    }

    // ---------- 5. loginUser ----------
    /**
     * Checks if the entered username and password match the stored registered user.
     * @param enteredUsername The username entered at login
     * @param enteredPassword The password entered at login
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        // Compare with stored values (case-sensitive)
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // ---------- 6. returnLoginStatus ----------
    /**
     * Returns the appropriate login status message.
     * If login successful: "Welcome [First Name], [Last Name] it is great to see you again."
     * If failed: "Username or password incorrect, please try again."
     * @param enteredUsername The username entered at login
     * @param enteredPassword The password entered at login
     * @return Status message string
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + this.firstName + ", " + this.lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}