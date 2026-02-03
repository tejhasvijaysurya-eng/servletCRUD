package dao;

import java.sql.*;

public class LimitDao {

    public double getDailyLimit(String customerId) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT daily_limit FROM CUSTOMER_LIMIT WHERE CUSTOMER_id=?"
        );
        ps.setString(1, customerId);
        ResultSet rs = ps.executeQuery();
        return rs.next() ? rs.getDouble(1) : 0;
    }
}