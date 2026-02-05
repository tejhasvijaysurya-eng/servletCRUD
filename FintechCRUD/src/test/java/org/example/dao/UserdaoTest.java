package org.example.dao;

import org.example.DBUtil;
import org.example.model.Customer;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class CustomerDaoTest {

    @Test
    void shouldInsertCustomer() throws Exception {

        Connection connection = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        when(connection.prepareStatement(anyString()))
                .thenReturn(ps);


        try (MockedStatic<DBUtil> mocked = mockStatic(DBUtil.class)) {
            mocked.when(DBUtil::getConnection)
                    .thenReturn(connection);

            CustomerDao dao = new CustomerDao();
            Customer c = new Customer(1, "John", "9999999999");

            assertDoesNotThrow(() -> dao.addCustomer(c));

            verify(ps).executeUpdate();
        }
    }
}