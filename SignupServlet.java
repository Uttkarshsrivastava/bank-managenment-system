import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        request.setCharacterEncoding("UTF-8");

        // Read form parameters
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");

        // Validate input values
        if (name == null || name.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            contact == null || contact.trim().isEmpty()) {

            response.getWriter().println("All fields are required");
            return;
        }

        // Trim values (important for Oracle)
        name = name.trim();
        password = password.trim();
        email = email.trim();
        contact = contact.trim();

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // Convert contact number
            long contactNo = Long.parseLong(contact);

            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Create database connection
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "system",
                    "system"
            );

            // Prepare SQL insert statement
            String sql = "INSERT INTO EMPLOYEE (NAME, PASSWORD, EMAIL, CONTACT) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(sql);

            // Set values
            ps.setString(1, name);
            ps.setString(2, password);
            ps.setString(3, email);
            ps.setLong(4, contactNo);

            // Execute insert
            ps.executeUpdate();

            // Redirect to login page
            response.sendRedirect("Login.html");

        } catch (NumberFormatException e) {
            response.getWriter().println("Invalid contact number");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
