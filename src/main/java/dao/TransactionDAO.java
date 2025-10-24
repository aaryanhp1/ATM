package dao;

import util.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public void addTransaction(Transaction txn) {
        String sql = "INSERT INTO transaction_tbl (user_id, transaction_type, amount, date, balance) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, txn.getUserId());
            ps.setString(2, txn.getType());
            ps.setDouble(3, txn.getAmount());
            ps.setTimestamp(4, txn.getDate());
            ps.setDouble(5, txn.getBalance());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Transaction> getTransactionsByUser(int userId) {
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT * FROM transaction_tbl WHERE user_id = ? ORDER BY date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    txns.add(new Transaction(
                            rs.getInt("transaction_id"),
                            rs.getInt("user_id"),
                            rs.getString("transaction_type"),
                            rs.getDouble("amount"),
                            rs.getTimestamp("date"),
                            rs.getDouble("balance")
                    ));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return txns;
    }
}
