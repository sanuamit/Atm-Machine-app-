import java.util.*;

public class Account {
    private String cardNumber;
    private String pin;
    private double balance;
    private Deque<String> transactions; // keep last 10

    public Account(String cardNumber, String pin, double initialBalance) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactions = new ArrayDeque<>();
        addTransaction(String.format("Account created. Initial balance: %.2f", initialBalance));
    }

    public String getCardNumber() { return cardNumber; }
    public boolean checkPin(String inputPin) { return pin.equals(inputPin); }
    public void setPin(String newPin) { this.pin = newPin; }
    public double getBalance() { return balance; }

    public synchronized boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (amount > balance) return false;
        balance -= amount;
        addTransaction(String.format("Withdrawn: %.2f | New balance: %.2f", amount, balance));
        return true;
    }

    public synchronized boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        addTransaction(String.format("Deposited: %.2f | New balance: %.2f", amount, balance));
        return true;
    }

    private void addTransaction(String text) {
        String timestamp = new Date().toString();
        String entry = String.format("[%s] %s", timestamp, text);
        if (transactions.size() == 10) {
            transactions.removeFirst();
        }
        transactions.addLast(entry);
    }

    public List<String> getMiniStatement() {
        return new ArrayList<>(transactions);
    }
}
