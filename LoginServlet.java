import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class LoginServlet extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException
{
res.setContentType("text/html");
PrintWriter out = res.getWriter();
String type = req.getParameter("role");        
String user = req.getParameter("username");   
String password = req.getParameter("password");
try 
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "system");
if ("user".equalsIgnoreCase(type))
{
 PreparedStatement ps = con.prepareStatement("SELECT FULL_NAME , DEPOSIT from  account WHERE  branch_id =? AND account_id=?");
ps.setString(1, user);
ps.setString(2, password);
ResultSet rs = ps.executeQuery();
if (rs.next())
{
HttpSession session = req.getSession();
String fullName = rs.getString("FULL_NAME");
int balance = rs.getInt("DEPOSIT");
session.setAttribute("account_id", user);
res.sendRedirect("user.html?name=" + fullName+ "&bal=" + balance);
}
else
{
out.println("<script>alert('Invalid username or password');</script>");
RequestDispatcher dispatcher = req.getRequestDispatcher("index.html");
dispatcher.include(req, res);
}
rs.close();
ps.close();
}
else if("admin".equalsIgnoreCase(type)) 
{
if ("Simran".equals(user) && "admin".equals(password))
{
HttpSession session = req.getSession();
session.setAttribute("admin", user);
res.sendRedirect("Admin.html");
}
else
{
res.sendRedirect("index.html");
}
}
else if("branch".equalsIgnoreCase(type))
{
PreparedStatement ps = con.prepareStatement("SELECT FIRST_NAME, LAST_NAME,department FROM eenrollement WHERE branch_id=? AND emp_code=?");
ps.setString(1, user);   
ps.setString(2, password); 
ResultSet rs = ps.executeQuery();
if(rs.next())
{
String firstName = rs.getString("FIRST_NAME");
String lastName = rs.getString("LAST_NAME");
String fullName = firstName + " " + lastName;
String dept = rs.getString("department");
HttpSession session = req.getSession();
String empCode = (String) session.getAttribute("empCode");
session.setAttribute("empName", fullName);
session.setAttribute("branch", user);
if("ADMIN".equalsIgnoreCase(dept))
{
res.sendRedirect("branchadmin.html?name=" + fullName);
}
else
{
res.sendRedirect("bankemployee.html?name=" + fullName);
}
}
else
{
res.sendRedirect("index.html");
}
}
con.close();
}
catch(Exception e)
{
out.println(e);
}
}
}

