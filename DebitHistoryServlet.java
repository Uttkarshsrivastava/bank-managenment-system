import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class DebitHistoryServlet extends HttpServlet
{
protected void doGet(HttpServletRequest req , HttpServletResponse res)throws ServletException,IOException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();
int accountId = Integer.parseInt(req.getParameter("accountId"));
try
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
PreparedStatement ps = con.prepareStatement("SELECT AMOUNT,TRANS_DATE,BALANCE FROM DEBIT WHERE ACCOUNT_ID =? ORDER BY TRANS_DATE DESC");
ps.setInt(1,accountId);
ResultSet rs = ps.executeQuery();
out.println("<html><head><title>Debit History</title>");
out.println("<style>");
out.println("table{border-collapse: collapse; width: 60%; margin: auto;}");
out.println("th,td{border:1px solid black; padding:10px;text-align:center;}");;
out.println("th{background-color:#c0392b; color: white;}");
out.println("</style>");
out.println("</head><body>");
out.println("<h2 style='text-align:center;'>Debit History for Account :"+ accountId + "</h2>");
out.println("<table>");
out.println("<tr><th>Amount</th><th>Date</th><th>Balance</th></tr>");
boolean found = false;
while(rs.next())
{
found = true;
out.println("<tr>");
out.println("<td>" + rs.getDouble("AMOUNT") + "</td>");
out.println("<td>" + rs.getDate("TRANS_DATE") + "</td>");
out.println("<td>" + rs.getDouble("BALANCE") + "</td>");
out.println("</tr>");
}
if(!found)
{
out.println("<tr><td colspan = '3'> No Debit TransactionFound</td></tr>");
}
out.println("</table>");
out.println("</body></html>");
}
catch(Exception e)
{
e.printStackTrace();
out.println("Error: " +e.getMessage());
}
}
}