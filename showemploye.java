import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.Random;
public class showemploye extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)
throws IOException, ServletException 
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();
out.println("<html><head><title>Employee List</title>");
out.println("<style>");
out.println("table{border-collapse:collapse;width:90%;margin:auto;}");
out.println("th,td{border:1px solid black;padding:8px;text-align:center;}");
out.println("th{background-color:#2C3E50;color:white;}");
out.println("</style></head><body>");
out.println("<h2 style='text-align:center;'>Employee List</h2>");
 try {
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
PreparedStatement ps = con.prepareStatement("Select * from eenrollement");

            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>Emp Code</th>");
            out.println("<th>First Name</th>");
            out.println("<th>Last Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Department</th>");
            out.println("<th>Branch</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("EMP_CODE") + "</td>");
                out.println("<td>" + rs.getString("FIRST_NAME") + "</td>");
                out.println("<td>" + rs.getString("LAST_NAME") + "</td>");
                out.println("<td>" + rs.getString("EMAIL") + "</td>");
                out.println("<td>" + rs.getString("PHONE") + "</td>");
                out.println("<td>" + rs.getString("DEPARTMENT") + "</td>");
                out.println("<td>" + rs.getInt("BRANCH_ID") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h3>");
        }

        out.println("</body></html>");
        out.close(); 
    }
}