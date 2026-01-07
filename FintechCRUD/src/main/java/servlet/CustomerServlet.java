package servlet;

import dao.CustomerDao;
import model.Customer;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;


public class CustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Customer c = new Customer();
        c.customerId = Integer.parseInt(req.getParameter("id"));
        c.customerName = req.getParameter("name");
        c.mobileNo = req.getParameter("mobile");

        CustomerDao.addCustomer(c);

        res.getWriter().print("Customer Added");
    }
}
