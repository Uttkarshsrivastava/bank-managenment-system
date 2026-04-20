import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoanStatusServlet extends HttpServlet
{
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();

int accountId = Integer.parseInt(req.getParameter("accountId"));

try
{
Class.forName("oracle.jdbc.driver.OracleDriver");

Connection con = DriverManager.getConnection(
"jdbc:oracle:thin:@localhost:1521:XE","system","system");

PreparedStatement ps = con.prepareStatement(
"SELECT LOAN_ID, LOAN_TYPE, LOAN_AMOUNT, EMI, STATUS FROM LOAN WHERE ACCOUNT_ID=?");

ps.setInt(1, accountId);

ResultSet rs = ps.executeQuery();

out.println("<html><head><title>Loan Status</title>");

out.println("<style>");
out.println("body{font-family:Arial;background:#f4f6f9;}");
out.println("table{border-collapse:collapse;width:60%;margin:auto;background:white;}");
out.println("th,td{padding:10px;border:1px solid #ccc;text-align:center;}");
out.println("th{background:#0a3d62;color:white;}");
out.println("h2{text-align:center;margin-top:40px;}");
out.println("</style>");

out.println("</head><body>");

out.println("<h2>Loan Status</h2>");
out.println("<table>");

out.println("<tr>");
out.println("<th>Loan ID</th>");
out.println("<th>Loan Type</th>");
out.println("<th>Loan Amount</th>");
out.println("<th>EMI</th>");
out.println("<th>Status</th>");
out.println("</tr>");

boolean found = false;

while(rs.next())
{
found = true;

out.println("<tr>");
out.println("<td>"+rs.getInt("LOAN_ID")+"</td>");
out.println("<td>"+rs.getString("LOAN_TYPE")+"</td>");
out.println("<td>"+rs.getDouble("LOAN_AMOUNT")+"</td>");
out.println("<td>"+rs.getDouble("EMI")+"</td>");
out.println("<td>"+rs.getString("STATUS")+"</td>");
out.println("</tr>");
}

if(!found)
{
out.println("<tr><td colspan='5'>No Loan Found</td></tr>");
}

out.println("</table>");
out.println("</body></html>");

con.close();
}
catch(Exception e)
{
out.println(e);
}
}
}