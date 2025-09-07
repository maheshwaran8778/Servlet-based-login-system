package webLayer;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/validation")
public class validation extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String uname = request.getParameter("u");
        String pass = request.getParameter("p");

        try {
            if (uname.equals("admin") && pass.equals("admin123")) {
                out.println("<h1>Welcome Admin</h1>");
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jsp", "javauser", "1234");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM signinPage1 WHERE username='" + uname + "' AND password='" + pass + "'");

            if (rs.next()) {
                out.println("<h1>Welcome, " + uname + "!</h1>");
            } else {
                out.println("<h2>Invalid Username or Password</h2>");
                out.println("<a href='login.html'>Try Again</a>");
            }

            con.close();
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
