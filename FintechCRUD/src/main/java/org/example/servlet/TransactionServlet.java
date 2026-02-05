package org.example.servlet;

import org.example.dao.CustomerLimitDao;
import org.example.dao.TransactionDao;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/transaction")
public class TransactionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) {
        try {
            String customerId = req.getParameter("customerId");
            double amount = Double.parseDouble(req.getParameter("amount"));

            CustomerLimitDao limitDao = new CustomerLimitDao();
            TransactionDao txnDao = new TransactionDao();

            double dailyLimit = limitDao.getDailyLimit(customerId);

            if (amount <= dailyLimit) {
                txnDao.saveTransaction(customerId, amount);
                resp.getWriter().print("Transaction Successful");
            } else {
                txnDao.saveRejection(customerId, amount);
                resp.getWriter().print("Transaction Rejected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}