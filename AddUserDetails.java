package webLayer;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddUserDetails")
public class AddUserDetails extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String uname = request.getParameter("u");
        String pass = request.getParameter("p");
        String cpass = request.getParameter("c");

        if (!pass.equals(cpass)) {
            out.println("<h2>Passwords do not match</h2>");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jsp", "javauser", "1234");
            Statement stmt = con.createStatement();

            String query = "INSERT INTO signinPage1 (username, password) VALUES ('" + uname + "', '" + pass + "')";
            int result = stmt.executeUpdate(query);

            if (result == 1) {
                out.println("<h2>Registration Successful!</h2>");
                out.println("<a href='index.html'>Click here to login</a>");
            } else {
                out.println("<h2>Registration Failed</h2>");
            }

            con.close();
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
