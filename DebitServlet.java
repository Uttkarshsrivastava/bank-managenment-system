import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class DebitServlet extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
int accountId = Integer.parseInt(request.getParameter("accountId"));
double amount = Double.parseDouble(request.getParameter("amount"));
response.setContentType("text/html");
PrintWriter out = response.getWriter();
try 
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
PreparedStatement ps = con.prepareStatement("INSERT INTO DEBIT (ACCOUNT_ID, AMOUNT, TRANS_DATE) VALUES (?, ?, SYSDATE)");
ps.setInt(1, accountId);
ps.setDouble(2, amount);
int i = ps.executeUpdate();
if (i > 0)
{
PreparedStatement ps2 = con.prepareStatement("SELECT DEPOSIT FROM ACCOUNT WHERE ACCOUNT_ID=?");
ps2.setInt(1, accountId);
ResultSet rs = ps2.executeQuery();
double balance = 0;
if (rs.next()) 
{
balance = rs.getDouble("DEPOSIT");
}
out.println("<h2>Debit Successful</h2>");
out.println("<h3>Remaining Balance: " + balance + "</h3>");
}
} 
catch (Exception e) 
{
e.printStackTrace();
if (e.getMessage().contains("Insufficient Balance"))
{
out.println("<h2 style='color:red;'>Insufficient Balance</h2>");
} 
else 
{
out.println("Error: " + e.getMessage());
 }
 }
 }
 }