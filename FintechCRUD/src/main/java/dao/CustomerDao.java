package dao;

import model.Customer;
import java.sql.*;

public class CustomerDao {

    public static void addCustomer(Customer c) {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO customer VALUES (?, ?, ?)");
            ps.setInt(1, c.customerId);
            ps.setString(2, c.customerName);
            ps.setString(3, c.mobileNo);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
