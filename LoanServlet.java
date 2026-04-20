import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoanServlet extends HttpServlet
{
protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();

int accountId = Integer.parseInt(req.getParameter("accountId"));
String name = req.getParameter("name");
String loanType = req.getParameter("loanType");
double amount = Double.parseDouble(req.getParameter("amount"));
double income = Double.parseDouble(req.getParameter("income"));
int duration = Integer.parseInt(req.getParameter("duration"));

/* EMI Calculation */
double rate = 0.09; // 9% interest
int months = duration * 12;

double emi = (amount * rate/12 * Math.pow(1 + rate/12, months)) /
             (Math.pow(1 + rate/12, months) - 1);

try
{
Class.forName("oracle.jdbc.driver.OracleDriver");

Connection con = DriverManager.getConnection(
"jdbc:oracle:thin:@localhost:1521:XE","system","system");

PreparedStatement ps = con.prepareStatement(
"INSERT INTO LOAN VALUES(LOAN_SEQ.NEXTVAL,?,?,?,?,?,?,?,?,SYSDATE)");

ps.setInt(1, accountId);
ps.setString(2, name);
ps.setString(3, loanType);
ps.setDouble(4, amount);
ps.setDouble(5, income);
ps.setInt(6, duration);
ps.setDouble(7, emi);
ps.setString(8, "PENDING");

ps.executeUpdate();

out.println("<h2>Loan Applied Successfully</h2>");
out.println("<h3>Estimated EMI: " + (int)emi + "</h3>");

con.close();
}
catch(Exception e)
{
out.println(e);
}
}
}