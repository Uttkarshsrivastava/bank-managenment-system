import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.Random;
public class AccountCreate extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)
throws IOException, ServletException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();
String fullName = req.getParameter("fullname");
String dob = req.getParameter("dob");
String gender = req.getParameter("gender");
String email = req.getParameter("email");
String mobile = req.getParameter("mobile");
String address = req.getParameter("address");
String accountType = req.getParameter("account_type");
String deposit = req.getParameter("deposit");
String branchName = req.getParameter("branch");
HttpSession session = req.getSession();
String empCode = (String)session.getAttribute("emp_code");
try
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
PreparedStatement psBranch = con.prepareStatement("SELECT BRANCH_ID FROM NEW_BRANCH WHERE BRANCH_NAME=?");
psBranch.setString(1, branchName);
ResultSet rs = psBranch.executeQuery();
int branchId = 0;
if(rs.next()){
branchId = rs.getInt("branch_id");
}
else
{
out.println("Branch not found");
return;
}
Random random = new Random();
int accId = 100000 + random.nextInt(900000);
PreparedStatement ps = con.prepareStatement("INSERT INTO account VALUES(?,?,?,?,?,?,?,?,?,?,?)");
ps.setInt(1, accId);
ps.setString(2, fullName);
ps.setDate(3, Date.valueOf(dob));
ps.setString(4, gender);
ps.setString(5, email);
ps.setString(6, mobile);
ps.setString(7, address);
ps.setString(8, accountType);
ps.setInt(9, Integer.parseInt(deposit));
ps.setInt(10, branchId);
ps.setString(11, empCode);
ps.executeUpdate();
RequestDispatcher rd = req.getRequestDispatcher("Login.html");
rd.include(req, res);
out.println("<br>Hi " + fullName +", Now you are the family of our bank");
ps.close();
con.close();
}
catch(Exception e){
out.println(e);
}

out.close();
}
}