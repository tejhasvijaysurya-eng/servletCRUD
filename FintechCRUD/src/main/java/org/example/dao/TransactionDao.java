package org.example.dao;

import org.example.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDao {

    private static final String INSERT_TRANSACTION =
            "INSERT INTO TRANSACTION_HISTORY (CUSTOMER_id, amount, txn_date, status) " +
                    "VALUES (?, ?, CURDATE(), 'SUCCESS')";

    private static final String INSERT_REJECTION =
            "INSERT INTO REJECTION_LOG (CUSTOMER_id, amount, reason, rejected_at) " +
                    "VALUES (?, ?, ?, NOW())";

    public void saveTransaction(String customerId, double amount) {

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_TRANSACTION)) {

            ps.setString(1, customerId);
            ps.setDouble(2, amount);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to save transaction for customer: " + customerId, e
            );
        }
    }

    public void saveRejection(String customerId, double amount) {

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_REJECTION)) {

            ps.setString(1, customerId);
            ps.setDouble(2, amount);
            ps.setString(3, "LIMIT_EXCEEDED");
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to save rejection for customer: " + customerId, e
            );
        }
    }
}