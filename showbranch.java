import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class showbranch extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException {
res.setContentType("text/html");
PrintWriter out = res.getWriter();
try
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system","system");
PreparedStatement ps = con.prepareStatement("select * from new_branch");
ResultSet rs = ps.executeQuery();
out.println("<html><body>");
out.println("<h2>All Branches</h2>");
out.println("<table border='1'>");
out.println("<tr>");
out.println("<th>ID</th>");
out.println("<th>Name</th>");
out.println("<th>State</th>");
out.println("<th>Address</th>");
out.println("<th>Pincode</th>");
out.println("<th>Opening Date</th>");
out.println("<th>Status</th>");
out.println("</tr>");
while (rs.next()) 
{
out.println("<tr>");
out.println("<td>" + rs.getInt("BRANCH_ID") + "</td>");
out.println("<td>" + rs.getString("BRANCH_NAME") + "</td>");
 out.println("<td>" + rs.getString("STATE") + "</td>");
 out.println("<td>" + rs.getString("ADDRESS") + "</td>");
out.println("<td>" + rs.getInt("PINCODE") + "</td>");
 out.println("<td>" + rs.getDate("OPENING_DATE") + "</td>");
 out.println("<td>" + rs.getString("STATUS") + "</td>");
 out.println("</tr>");
 }

 out.println("</table>");
out.println("</body></html>");

 rs.close();
 ps.close();
  con.close();

} 
catch (Exception e)
 {
 out.println("Error: " + e.getMessage());
        }

        out.close();
    }
}