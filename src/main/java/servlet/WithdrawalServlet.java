package servlet;

import dao.UserDAO;
import dao.TransactionDAO;
import model.Transaction;
import model.User;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;

@WebServlet("/withdraw")
public class WithdrawalServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private TransactionDAO txnDAO = new TransactionDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();
        JsonObject responseJson = new JsonObject();

        try {
            Transaction txn = gson.fromJson(req.getReader(), Transaction.class);
            User user = userDAO.getUserById(txn.getUserId());

            if (user == null || user.getBalance() < txn.getAmount()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                responseJson.addProperty("message", "Invalid request or insufficient balance");

            } else {
                double newBalance = user.getBalance() - txn.getAmount();
                userDAO.updateBalance(user.getUserId(), newBalance);

                txn.setType("Withdrawal");
                txn.setDate(new Timestamp(System.currentTimeMillis()));
                txn.setBalance(newBalance);
                txnDAO.addTransaction(txn);

                resp.setStatus(HttpServletResponse.SC_OK);
                responseJson.addProperty("newBalance", newBalance);
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            responseJson.addProperty("message", "Internal server error");
        }

        out.print(responseJson.toString());
        out.close();
    }
}
