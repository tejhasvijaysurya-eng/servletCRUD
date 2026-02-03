package dao;

import java.sql.*;

public class TransactionDao {

    public void saveTransaction(String customerId, double amount) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO TRANSACTION_HISTORY (CUSTOMER_id,amount,txn_date,status) VALUES (?,?,CURDATE(),'SUCCESS')"
        );
        ps.setString(1, customerId);
        ps.setDouble(2, amount);
        ps.executeUpdate();
    }

    public void saveRejection(String customerId, double amount) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO REJECTION_LOG (CUSTOMER_id,amount,reason,rejected_at) VALUES (?,?,?,NOW())"
        );
        ps.setString(1, customerId);
        ps.setDouble(2, amount);
        ps.setString(3, "LIMIT_EXCEEDED");
        ps.executeUpdate();
    }
}