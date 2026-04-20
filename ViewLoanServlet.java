import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ViewLoanServlet extends HttpServlet
{
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();

try
{
Class.forName("oracle.jdbc.driver.OracleDriver");

Connection con = DriverManager.getConnection(
"jdbc:oracle:thin:@localhost:1521:XE","system","system");

PreparedStatement ps = con.prepareStatement("SELECT * FROM LOAN");
ResultSet rs = ps.executeQuery();

out.println("<h2>Loan Requests</h2>");
out.println("<table border=1>");
out.println("<tr>");
out.println("<th>Loan ID</th>");
out.println("<th>Account ID</th>");
out.println("<th>Name</th>");
out.println("<th>Amount</th>");
out.println("<th>EMI</th>");
out.println("<th>Status</th>");
out.println("<th>Action</th>");
out.println("</tr>");

while(rs.next())
{
out.println("<tr>");
out.println("<td>"+rs.getInt("LOAN_ID")+"</td>");
out.println("<td>"+rs.getInt("ACCOUNT_ID")+"</td>");
out.println("<td>"+rs.getString("FULL_NAME")+"</td>");
out.println("<td>"+rs.getDouble("LOAN_AMOUNT")+"</td>");
out.println("<td>"+rs.getDouble("EMI")+"</td>");
out.println("<td>"+rs.getString("STATUS")+"</td>");

out.println("<td>");
out.println("<a href='ApproveLoanServlet?loanId="+rs.getInt("LOAN_ID")+"'>Approve</a>");
out.println("</td>");

out.println("</tr>");
}

out.println("</table>");

con.close();
}
catch(Exception e)
{
out.println(e);
}
}
}