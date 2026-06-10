package dao;

import model.Transaction;
import java.sql.*;
import java.util.*;

public class TransactionDAO {
    public void addTransaction(Transaction t, int userId) throws SQLException {
        String sql = "INSERT INTO transactions(user_id, type, amount, category, date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, t.getType());
            ps.setDouble(3, t.getAmount());
            ps.setString(4, t.getCategory());
            ps.setDate(5, java.sql.Date.valueOf(java.time.LocalDate.now()));
            ps.executeUpdate();
        }
    }

    public List<Transaction> getAllTransactions(int userId) throws SQLException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("category")
                ));
            }
        }
        return list;
    }
public void updateTransactionAmount(int id, double newAmount) {
    String sql = "UPDATE transactions SET amount=? WHERE id=?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setDouble(1, newAmount);
        ps.setInt(2, id);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void updateTransactionCategory(int id, String newCategory) {
    String sql = "UPDATE transactions SET category=? WHERE id=?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, newCategory);
        ps.setInt(2, id);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void updateTransactionType(int id, String newType) {
    String sql = "UPDATE transactions SET type=? WHERE id=?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, newType);
        ps.setInt(2, id);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void deleteTransaction(int id) {
    String sql = "DELETE FROM transactions WHERE id=?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
