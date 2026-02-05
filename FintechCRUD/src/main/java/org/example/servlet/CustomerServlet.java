package org.example.servlet;

import org.example.dao.CustomerDao;
import org.example.model.Customer;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class CustomerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    private final CustomerDao dao = new CustomerDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Customer c = new Customer();
            c.setCustomerId(Integer.parseInt(req.getParameter("id")));
            c.setCustomerName(req.getParameter("name"));
            c.setMobileNo(req.getParameter("mobile"));

            dao.addCustomer(c);
            resp.getWriter().print("Customer Created");

        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Failed to create customer");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String id = req.getParameter("id");
            Customer c = dao.getCustomerById(id);

            if (c == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Customer Not Found");
                return;
            }

            resp.setContentType("application/json");
            resp.getWriter().print(
                    "{ \"id\":\"" + c.getCustomerId() + "\"," +
                            "\"name\":\"" + c.getCustomerName() + "\"," +
                            "\"mobile\":\"" + c.getMobileNo() + "\" }"
            );

        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Failed to fetch customer");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Customer c = new Customer();
            c.setCustomerId(Integer.parseInt(req.getParameter("id")));
            c.setCustomerName(req.getParameter("name"));
            c.setMobileNo(req.getParameter("mobile"));

            dao.updateCustomer(c);
            resp.getWriter().print("Customer Updated");

        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Failed to update customer");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String id = req.getParameter("id");
            dao.deleteCustomer(id);
            resp.getWriter().print("Customer Deleted");

        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Failed to delete customer");
        }
    }
}