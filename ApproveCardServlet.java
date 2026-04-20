import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.Random;
public class ApproveCardServlet extends HttpServlet {
protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
{
int requestId = Integer.parseInt(req.getParameter("requestId"));
int accountId = Integer.parseInt(req.getParameter("accountId"));
String cardType = req.getParameter("cardType");
try
{
Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
Random rnd = new Random();
String cardNumber = "";
for(int i=0;i<16;i++) cardNumber += rnd.nextInt(10);
PreparedStatement ps1 = con.prepareStatement("INSERT INTO CARDS(ACCOUNT_ID, CARD_NUMBER, CARD_TYPE) VALUES(?, ?, ?)");
ps1.setInt(1, accountId);
 ps1.setString(2, cardNumber);
 ps1.setString(3, cardType);
ps1.executeUpdate();
PreparedStatement ps2 = con.prepareStatement("UPDATE CARD_REQUESTS SET STATUS='APPROVED', APPROVED_DATE=SYSDATE WHERE REQUEST_ID=?");
ps2.setInt(1, requestId);
 ps2.executeUpdate();
con.close();
} catch(Exception e) 
{ e.printStackTrace(); }

                res.sendRedirect("AdminCardRequestsServlet");
    }
}