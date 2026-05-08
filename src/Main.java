package src;

public class Main {

    // main method to initialize the DatabaseManager and LoginManager, and start the login process
    public static void main(String[] args) {
        DatabaseManager dbManager = new DatabaseManager();
        LoginManager loginManager = new LoginManager(dbManager);

        loginManager.startLoginProcess();
    }
}