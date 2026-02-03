package servlet;

import dao.CustomerDao;
import model.Customer;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

public class CustomerServlet extends HttpServlet {

    private CustomerDao dao = new CustomerDao();


    protected void doPost(HttpServletRequest req, HttpServletResponse resp) {
        try {
            Customer c = new Customer();
            c.setCustomerId(Integer.parseInt(req.getParameter("id")));
            c.setCustomerName(req.getParameter("name"));
            c.setMobileNo(req.getParameter("mobile"));

            dao.addCustomer(c);
            resp.getWriter().print("Customer Created");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String id = req.getParameter("id");
            Customer c = dao.getCustomerById(id);

            if (c == null) {
                resp.getWriter().print("Customer Not Found");
                return;
            }

            resp.setContentType("application/json");
            resp.getWriter().print(
                    "{ \"id\":\"" + c.getCustomerId() + "\"," +
                            "\"name\":\"" + c.getCustomerName() + "\"," +
                            "\"mobile\":\"" + c.getMobileNo() + "\" }"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    protected void doPut(HttpServletRequest req, HttpServletResponse resp) {
        try {
            Customer c = new Customer();
            c.setCustomerId(Integer.parseInt(req.getParameter("id")));
            c.setCustomerName(req.getParameter("name"));
            c.setMobileNo(req.getParameter("mobile"));

            dao.updateCustomer(c);
            resp.getWriter().print("Customer Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String id = req.getParameter("id");
            dao.deleteCustomer(id);
            resp.getWriter().print("Customer Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



