/*package dao;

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
*/
package dao;

import model.Customer;
import java.sql.*;

public class CustomerDao {

    public void addCustomer(Customer c) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO CUSTOMER VALUES (?,?,?)"
        );
        ps.setString(1, String.valueOf(c.getCustomerId()));
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getMobileNo());
        ps.executeUpdate();
    }

    public Customer getCustomerById(String id) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM CUSTOMER WHERE CUSTOMER_id=?"
        );
        ps.setString(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Customer c = new Customer();
            c.setCustomerId(Integer.parseInt(rs.getString("CUSTOMER_id")));
            c.setCustomerName(rs.getString("CUSTOMER_name"));
            c.setMobileNo(rs.getString("mobile_no"));
            return c;
        }
        return null;
    }

    public void updateCustomer(Customer c) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE CUSTOMER SET CUSTOMER_name=?, mobile_no=? WHERE CUSTOMER_id=?"
        );
        ps.setString(1, c.getCustomerName());
        ps.setString(2, c.getMobileNo());
        ps.setString(3, String.valueOf(c.getCustomerId()));
        ps.executeUpdate();
    }

    public void deleteCustomer(String id) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM CUSTOMER WHERE CUSTOMER_id=?"
        );
        ps.setString(1, id);
        ps.executeUpdate();
    }
}
