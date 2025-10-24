package model;

import java.sql.Timestamp;

public class Transaction {
    private int transactionId;
    private int userId;
    private String type;
    private double amount;
    private Timestamp date;
    private double balance;

    public Transaction() {}

    public Transaction(int transactionId, int userId, String type, double amount, Timestamp date, double balance) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.balance = balance;
    }

    // getters & setters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Timestamp getDate() { return date; }
    public void setDate(Timestamp date) { this.date = date; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
