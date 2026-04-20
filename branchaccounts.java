import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class branchaccounts extends HttpServlet
{
public void service(HttpServletRequest req, HttpServletResponse res)throws IOException, ServletException {
res.setContentType("text/html");
PrintWriter out = res.getWriter();
try
{
String branchStr = req.getParameter("branchId");
if(branchStr == null || branchStr.trim().isEmpty()){
out.println("<h3>Error: Branch ID not provided!</h3>");
return;
}
int branchId = Integer.parseInt(branchStr);
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system","system");
PreparedStatement ps = con.prepareStatement("select * from account  WHERE BRANCH_ID=?");
ps.setInt(1, branchId);
ResultSet rs = ps.executeQuery();
if(!rs.isBeforeFirst())
{
out.println("<h3>No data found for this Branch ID.</h3>");
} 
else
{ 
out.println("<html><body>");
out.println("<h2>All Accounts</h2>");
out.println("<table border='1'>");
out.println("<tr>");
out.println("<th> ACCOUNT_ID </th>");
out.println("<th> FULL_NAME </th>");
out.println("<th>DOB </th>");
out.println("<th> GENDER </th>");
out.println("<th>EMAIL</th>");
out.println("<th>MOBILE </th>");
out.println("<th>ADDRESS </th>");
out.println("<th> ACCOUNT_TYPE </th>");
out.println("<th> DEPOSIT  </th>");
out.println("<th>BRANCH_ID   </th>");
out.println("<th>EMP_CODE </th>");
out.println("</tr>");
while(rs.next()){
    out.println("<tr>");
    out.println("<td>" + rs.getInt("ACCOUNT_ID") + "</td>");
    out.println("<td>" + rs.getString("FULL_NAME") + "</td>");
    out.println("<td>" + rs.getDate("DOB") + "</td>");
    out.println("<td>" + rs.getString("GENDER") + "</td>");
    out.println("<td>" + rs.getString("EMAIL") + "</td>");
    out.println("<td>" + rs.getString("MOBILE") + "</td>");
    out.println("<td>" + rs.getString("ADDRESS") + "</td>");
    out.println("<td>" + rs.getString("ACCOUNT_TYPE") + "</td>");
    out.println("<td>" + rs.getDouble("DEPOSIT") + "</td>");
    out.println("<td>" + rs.getInt("BRANCH_ID") + "</td>");
    out.println("<td>" + rs.getString("EMP_CODE") + "</td>");
    out.println("</tr>");
}
}
out.println("</table>");
out.println("</body></html>");

 rs.close();
 ps.close();
  con.close();

} 
catch (Exception e)
 {
 out.println("Error: " + e.getMessage());
        }

        out.close();
    }
}