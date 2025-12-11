import java.util.*;

public class ATM {
    private Map<String, Account> accounts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    private Account current = null;

    public ATM() {
        seedDemoAccounts();
    }

    // create sample accounts
    public void seedDemoAccounts() {
        Account a1 = new Account("1111222233334444", "1234", 5000.00);
        Account a2 = new Account("9999888877776666", "0000", 1500.50);
        accounts.put(a1.getCardNumber(), a1);
        accounts.put(a2.getCardNumber(), a2);
    }

    public void start() {
        clearScreen();
        System.out.println("=== Welcome to CLI ATM (Java) ===");
        while (true) {
            if (current == null) showLoginMenu();
            else showAccountMenu();
        }
    }

    private void showLoginMenu() {
        System.out.println();
        System.out.println("Please choose an option:");
        System.out.println("1) Insert card (Login)");
        System.out.println("2) Exit");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": login(); break;
            case "2": exitApp(); break;
            default: System.out.println("Invalid choice. Try again.");
        }
    }

    private void login() {
        System.out.print("\nEnter card number: ");
        String card = scanner.nextLine().trim();
        if (!accounts.containsKey(card)) {
            System.out.println("Card not recognized. Returning to menu.");
            return;
        }
        Account acc = accounts.get(card);
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine().trim();
        if (acc.checkPin(pin)) {
            current = acc;
            System.out.println("Login successful. Welcome!");
        } else {
            System.out.println("Incorrect PIN. Returning to menu.");
        }
    }

    private void showAccountMenu() {
        System.out.println();
        System.out.println("--- ATM Menu ---");
        System.out.println("1) Check balance");
        System.out.println("2) Withdraw");
        System.out.println("3) Deposit");
        System.out.println("4) Mini-statement");
        System.out.println("5) Change PIN");
        System.out.println("6) Logout");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": checkBalance(); break;
            case "2": withdraw(); break;
            case "3": deposit(); break;
            case "4": miniStatement(); break;
            case "5": changePin(); break;
            case "6": logout(); break;
            default: System.out.println("Invalid choice. Try again.");
        }
    }

    private void checkBalance() {
        System.out.printf("Current balance: %.2f%n", current.getBalance());
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (current.withdraw(amount)) {
                System.out.printf("Please collect your cash: %.2f%n", amount);
            } else {
                System.out.println("Withdrawal failed (insufficient funds or invalid amount).");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (current.deposit(amount)) {
                System.out.printf("Successfully deposited: %.2f%n", amount);
            } else {
                System.out.println("Deposit failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private void miniStatement() {
        System.out.println("\n--- Mini Statement (last up to 10 entries) ---");
        List<String> list = current.getMiniStatement();
        if (list.isEmpty()) System.out.println("No transactions yet.");
        for (String t : list) System.out.println(t);
    }

    private void changePin() {
        System.out.print("Enter current PIN: ");
        String oldPin = scanner.nextLine().trim();
        if (!current.checkPin(oldPin)) {
            System.out.println("Wrong PIN.");
            return;
        }
        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine().trim();
        if (!isValidPin(newPin)) {
            System.out.println("PIN must be 4 digits.");
            return;
        }
        current.setPin(newPin);
        System.out.println("PIN changed successfully.");
    }

    private boolean isValidPin(String pin) {
        return pin.matches("\\d{4}");
    }

    private void logout() {
        System.out.println("Logging out...");
        current = null;
    }

    private void exitApp() {
        System.out.println("Thank you for using CLI ATM. Goodbye!");
        System.exit(0);
    }

    private void clearScreen() {
        System.out.println("\n\n");
    }
}
