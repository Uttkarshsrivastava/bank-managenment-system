import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ShowAllAccountsServlet extends HttpServlet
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

            String sql = "SELECT * FROM ACCOUNT";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            out.println("<html><head><title>All Accounts</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:#f4f6f9;}");
            out.println("table{border-collapse:collapse;width:80%;margin:auto;background:white;}");
            out.println("th,td{padding:10px;border:1px solid #ccc;text-align:center;}");
            out.println("th{background:#0a3d62;color:white;}");
            out.println("h2{text-align:center;margin-top:30px;}");
            out.println("</style>");

            out.println("</head><body>");

            out.println("<h2>All Bank Accounts</h2>");
            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Account ID</th>");
            out.println("<th>Full Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Mobile</th>");
            out.println("<th>Balance</th>");
            out.println("</tr>");

            while(rs.next())
            {
                out.println("<tr>");
                out.println("<td>"+rs.getInt("ACCOUNT_ID")+"</td>");
                out.println("<td>"+rs.getString("FULL_NAME")+"</td>");
                out.println("<td>"+rs.getString("EMAIL")+"</td>");
                out.println("<td>"+rs.getString("MOBILE")+"</td>");
                out.println("<td>"+rs.getDouble("DEPOSIT")+"</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</body></html>");

            rs.close();
            ps.close();
            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}