import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class GetReceiverServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int senderId = Integer.parseInt(req.getParameter("sender"));
        int receiverId = Integer.parseInt(req.getParameter("receiver"));

        Connection con = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection( "jdbc:oracle:thin:@localhost:1521:XE", "system", "system");

            // Fetch receiver details
            PreparedStatement pst = con.prepareStatement("SELECT full_name, gender, email, mobile, address FROM account WHERE account_id=?");
            pst.setInt(1, receiverId);
            ResultSet rs = pst.executeQuery();

            if (!rs.next()) {
                out.println("<h3>Receiver not found!</h3>");
                return;
            }

            String name = rs.getString("full_name");
            String gender = rs.getString("gender");
            String email = rs.getString("email");
            String mobile = rs.getString("mobile");
            String address = rs.getString("address");

            // Show transfer form with receiver details
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Confirm Transfer</title></head><body>");
            out.println("<h2>Receiver Details</h2>");
            out.println("Name: " + name + "<br>");
            out.println("Gender: " + gender + "<br>");
            out.println("Email: " + email + "<br>");
            out.println("Mobile: " + mobile + "<br>");
            out.println("Address: " + address + "<br><br>");

            out.println("<form action='TransferServlet' method='post'>");
            out.println("<input type='hidden' name='sender' value='" + senderId + "'>");
            out.println("<input type='hidden' name='receiver' value='" + receiverId + "'>");
            out.println("Amount: <input type='number' name='amount' required><br><br>");
            out.println("<button onclick='this.disabled=true; this.form.submit();'>Send Payment</button>");
            out.println("</form>");

            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        } finally {
            try {
                if (con != null) con.close();
            } catch (Exception e) {}
        }
    }
}