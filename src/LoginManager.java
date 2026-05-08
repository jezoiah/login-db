package src;
import java.util.Scanner;

public class LoginManager {

    private DatabaseManager dbManager;
    private static final int MAX_ATTEMPTS = 3;

    // constructor to initialize the DatabaseManager object
    public LoginManager(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    // method to authenticate user credentials by calling the authenticateUser method of the DatabaseManager class
    public boolean login(String username, String password) 
    {
        return dbManager.authenticateUser(username, password);
    }

    // method to start the login process, allowing users to add credentials and test login attempts
    public void startLoginProcess() {
        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {
                System.out.println();
                System.out.println("--- MENU ---");
                System.out.println("1. Add User Credential");
                System.out.println("2. Test Login");
                System.out.println("3. Exit");

                System.out.print("Select an option (1-3): ");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1" -> addUser(scanner);
                    case "2" -> testLogin(scanner);
                    case "3" -> {
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
    }
    
    // method to add a new user by calling the registerUser method of the DatabaseManager class
    private void addUser(Scanner scanner) 
    {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine();

        System.out.print("Enter new password: ");
        String password = scanner.nextLine();

        if (dbManager.registerUser(username, password)) {
            System.out.println("User successfully added.");
        } else {
            System.out.println("User already exists.");
        }
    }

    // method to test login attempts by calling the login method of the DatabaseManager class
    private void testLogin(Scanner scanner) 
    {
        int attemptCount = 0;
        while (attemptCount < MAX_ATTEMPTS) {

            System.out.print("Enter username: ");
            String inputUsername = scanner.nextLine();

            System.out.print("Enter password: ");
            String inputPassword = scanner.nextLine();

            if (login(inputUsername, inputPassword)) {
                System.out.println("Login successful!");
                return;
            } else {
                attemptCount++;

                System.out.println("Invalid username or password. Attempts remaining: " + (MAX_ATTEMPTS - attemptCount) + "\n");
            }
        }
        System.out.println("Terminated. Too many failed attempts.");
    }
}