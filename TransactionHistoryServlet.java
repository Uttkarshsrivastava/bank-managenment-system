import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class TransactionHistoryServlet extends HttpServlet
{
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int account_id = Integer.parseInt(req.getParameter("accountId"));

        try
        {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:XE","system","system");

            String sql =
            "SELECT AMOUNT, TRANS_DATE, BALANCE, 'CREDIT' AS TYPE FROM CREDIT WHERE ACCOUNT_ID=? " +
            "UNION ALL " +
            "SELECT AMOUNT, TRANS_DATE, BALANCE, 'DEBIT' AS TYPE FROM DEBIT WHERE ACCOUNT_ID=? " +
            "ORDER BY TRANS_DATE DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, account_id);
            ps.setInt(2, account_id);

            ResultSet rs = ps.executeQuery();

            out.println("<html><head><title>Transaction History</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:#f4f6f9;}");
            out.println("table{border-collapse:collapse;width:70%;margin:auto;background:white;}");
            out.println("th,td{padding:10px;border:1px solid #ccc;text-align:center;}");
            out.println("th{background:#0a3d62;color:white;}");
            out.println("h2{text-align:center;margin-top:40px;}");
            out.println("</style>");

            out.println("</head><body>");

            out.println("<h2>Transaction History (Account: "+account_id+")</h2>");
            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Type</th>");
            out.println("<th>Amount</th>");
            out.println("<th>Date</th>");
            out.println("<th>Balance</th>");
            out.println("</tr>");

            boolean found = false;

            while(rs.next())
            {
                found = true;

                out.println("<tr>");
                out.println("<td>"+rs.getString("TYPE")+"</td>");
                out.println("<td>"+rs.getDouble("AMOUNT")+"</td>");
                out.println("<td>"+rs.getDate("TRANS_DATE")+"</td>");
                out.println("<td>"+rs.getDouble("BALANCE")+"</td>");
                out.println("</tr>");
            }

            if(!found)
            {
                out.println("<tr><td colspan='4'>No Transactions Found</td></tr>");
            }

            out.println("</table>");
            out.println("</body></html>");

            rs.close();
            ps.close();
            con.close();
        }
        catch(Exception e)
        {
            out.println("Error: " + e.getMessage());
        }
    }
}