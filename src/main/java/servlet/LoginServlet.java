package servlet;

import dao.UserDAO;
import model.User;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();
        JsonObject responseJson = new JsonObject();

        try {
            User inputUser = gson.fromJson(req.getReader(), User.class);
            User dbUser = userDAO.getUserByAccountNumber(inputUser.getAccountNumber());

            if (dbUser != null && dbUser.getPin().equals(inputUser.getPin())) {
                resp.setStatus(HttpServletResponse.SC_OK);
                responseJson.addProperty("userId", dbUser.getUserId());
            } else {
                resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                responseJson.addProperty("message", "Invalid account number or PIN");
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
