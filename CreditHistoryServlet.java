import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class CreditHistoryServlet extends HttpServlet
{
protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException
{
 
response.setContentType("text/html");
PrintWriter out = response.getWriter();
int accountId = Integer.parseInt(request.getParameter("accountId"));
try
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
PreparedStatement ps = con.prepareStatement("SELECT AMOUNT, TRANS_DATE, BALANCE FROM CREDIT WHERE ACCOUNT_ID=? ORDER BY TRANS_DATE DESC");
ps.setInt(1, accountId);
ResultSet rs = ps.executeQuery();
out.println("<html><head><title>Credit History</title></head><body>");
out.println("<h2>Credit History for Account: " + accountId + "</h2>");
out.println("<table border='1' cellpadding='10'>");
out.println("<tr>");
out.println("<th>Amount</th>");
out.println("<th>Date</th>");
out.println("<th>Balance</th>");
out.println("</tr>");
boolean found = false;
while (rs.next()) 
{
  found = true;
    out.println("<tr>");
 out.println("<td>" + rs.getDouble("AMOUNT") + "</td>");
out.println("<td>" + rs.getDate("TRANS_DATE") + "</td>");
out.println("<td>" + rs.getDouble("BALANCE") + "</td>");
out.println("</tr>");
}
if (!found) 
{
out.println("<tr><td colspan='3'>No Transactions Found</td></tr>");
}
out.println("</table>");
out.println("</body></html>");
} 
catch (Exception e) 
{
e.printStackTrace();
out.println("Error: " + e.getMessage());
        }
    }
}