package model;

public class User {
    private int userId;
    private String accountNumber;
    private String pin;
    private double balance;

    public User() {}

    public User(int userId, String accountNumber, String pin, double balance) {
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // getters & setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
