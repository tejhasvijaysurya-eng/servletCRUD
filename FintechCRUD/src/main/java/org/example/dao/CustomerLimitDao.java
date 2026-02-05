package org.example.dao;

import org.example.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLimitDao {

    private static final String GET_DAILY_LIMIT =
            "SELECT daily_limit FROM CUSTOMER_LIMIT WHERE CUSTOMER_id = ?";

    public double getDailyLimit(String customerId) {

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_DAILY_LIMIT)) {

            ps.setString(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

            return 0;

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch daily limit for customer: " + customerId, e);
        }
    }
}