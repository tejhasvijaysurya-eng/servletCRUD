package org.example.dao;


import org.example.DBUtil;
import org.example.exception.MyClassException;
import org.example.model.LoggingUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoggingDAO {
    private static final Logger log = LoggerFactory.getLogger(LoggingDAO.class);

    static final int LOGGING_NAME = 1;
    static final int LOGGING_PASSWORD = 2;

    private static final int GET_PASSWORD = 1;


    String Sql = "Insert into users(username,password)" +
            "VALUES(?,?)";

    String GET_PASS = " select password from users where username = ?";


    public void loggingUser(LoggingUser loggingUser) {

        String sql = "INSERT INTO users(username, password) VALUES (?, ?)";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, loggingUser.getLoggingName());
            ps.setString(2, loggingUser.getLoggingPassword());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error while logging user", e);
        }
    }

    public String getPass(String username) {

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_PASS)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            log.info("Query Executed");

            if (rs.next()) {
                return rs.getString("password");
            } else {
                return null;
            }

        } catch (Exception e) {
            throw new MyClassException("Failed to get password", e);
        }
    }
}