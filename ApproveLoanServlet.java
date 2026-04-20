import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ApproveLoanServlet extends HttpServlet
{
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException
{
int loanId = Integer.parseInt(req.getParameter("loanId"));

try
{
Class.forName("oracle.jdbc.driver.OracleDriver");

Connection con = DriverManager.getConnection(
"jdbc:oracle:thin:@localhost:1521:XE","system","system");

con.setAutoCommit(false);   // transaction start

// Step 1: Get Loan Details
PreparedStatement ps1 = con.prepareStatement(
"SELECT ACCOUNT_ID, LOAN_AMOUNT FROM LOAN WHERE LOAN_ID=?");

ps1.setInt(1, loanId);
ResultSet rs = ps1.executeQuery();

int accountId = 0;
double amount = 0;

if(rs.next())
{
accountId = rs.getInt("ACCOUNT_ID");
amount = rs.getDouble("LOAN_AMOUNT");
}

// Step 2: Update Loan Status
PreparedStatement ps2 = con.prepareStatement(
"UPDATE LOAN SET STATUS='APPROVED' WHERE LOAN_ID=?");

ps2.setInt(1, loanId);
ps2.executeUpdate();

// Step 3: Add Loan Amount to Account Balance
PreparedStatement ps3 = con.prepareStatement(
"UPDATE ACCOUNT SET DEPOSIT = DEPOSIT + ? WHERE ACCOUNT_ID=?");

ps3.setDouble(1, amount);
ps3.setInt(2, accountId);
ps3.executeUpdate();

con.commit(); // transaction complete

res.sendRedirect("ViewLoanServlet");

con.close();
}
catch(Exception e)
{
e.printStackTrace();
}
}
}