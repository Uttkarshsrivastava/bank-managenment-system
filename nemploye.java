import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.Random;
public class nemploye extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)
throws IOException, ServletException 
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();
String firstName = req.getParameter("fname");
String lastName = req.getParameter("Lname");
String mail = req.getParameter("email");
String phone = req.getParameter("phone");
String dept = req.getParameter("department");
String branchName = req.getParameter("branch");   
String update = "";
Random random = new Random();
String s = "5698743210";
StringBuilder otp = new StringBuilder();
for (int i = 0; i < 6; i++) {
otp.append(s.charAt(random.nextInt(s.length())));
}
String ecode = otp.toString();
 try 
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection( "jdbc:oracle:thin:@localhost:1521:xe","system","system");
PreparedStatement psBranch = con.prepareStatement("SELECT BRANCH_ID FROM NEW_BRANCH WHERE BRANCH_NAME=?");
psBranch.setString(1, branchName);
ResultSet rs = psBranch.executeQuery();
int branchId = 0;
if (rs.next()) 
{
branchId = rs.getInt("BRANCH_ID");
} 
else
{
out.println("Branch not found!");
return;
}
rs.close();
psBranch.close();
PreparedStatement ps = con.prepareStatement("INSERT INTO eenrollement VALUES(?,?,?,?,?,?,?,?)");
ps.setString(1, ecode);
ps.setString(2, firstName);
ps.setString(3, lastName);
ps.setString(4, mail);
ps.setString(5, phone);
ps.setString(6, dept);
ps.setInt(7, branchId);   
ps.setString(8, update);
ps.executeUpdate();
RequestDispatcher rd = req.getRequestDispatcher("Login.html");
rd.include(req, res);
out.println("<br>Hi " + firstName + " " + lastName +", Now you are employee of our bank");
ps.close();
con.close();
} 
catch (Exception e)
{
out.println(e.getMessage());
}
out.close();
    }
}