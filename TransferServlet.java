import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
public class TransferServlet extends HttpServlet {
protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
res.setContentType("text/html");
PrintWriter out = res.getWriter();
HttpSession session = req.getSession();
if(session.getAttribute("lock") != null) {
out.println("<h3>Duplicate Transaction Blocked</h3>");
 return;
}
session.setAttribute("lock", "true");
int senderId = Integer.parseInt(req.getParameter("sender"));
int receiverId = Integer.parseInt(req.getParameter("receiver"));
double amount = Double.parseDouble(req.getParameter("amount"));
Connection con = null;
try 
{
Class.forName("oracle.jdbc.driver.OracleDriver");
con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "system");
con.setAutoCommit(false); 
PreparedStatement checkSender = con.prepareStatement( "SELECT deposit FROM account WHERE account_id=? FOR UPDATE");
            checkSender.setInt(1, senderId);
            ResultSet rsSender = checkSender.executeQuery();

            if (!rsSender.next()) {
                con.rollback();
                out.println("<h3>Sender Account Not Found</h3>");
                return;
            }

            double senderBalance = rsSender.getDouble("deposit");

            if (senderBalance < amount) {
                con.rollback();
                out.println("<h3>Insufficient Balance</h3>");
                return;
            }

       
            PreparedStatement debit = con.prepareStatement(
                    "UPDATE account SET deposit = deposit - ? WHERE account_id=? AND deposit >= ?");
            debit.setDouble(1, amount);
            debit.setInt(2, senderId);
            debit.setDouble(3, amount);

            int rowsDebited = debit.executeUpdate();
            if (rowsDebited == 0) {
                con.rollback();
                out.println("<h3>Debit Failed</h3>");
                return;
            }

           
            PreparedStatement checkReceiver = con.prepareStatement(
                    "SELECT deposit FROM account WHERE account_id=? FOR UPDATE");
            checkReceiver.setInt(1, receiverId);
            ResultSet rsReceiver = checkReceiver.executeQuery();

            if (!rsReceiver.next()) {
                con.rollback();
                out.println("<h3>Receiver Account Not Found</h3>");
                return;
            }

            
            PreparedStatement credit = con.prepareStatement(
                    "UPDATE account SET deposit = deposit + ? WHERE account_id=?");
            credit.setDouble(1, amount);
            credit.setInt(2, receiverId);
            credit.executeUpdate();

            
            PreparedStatement debitHistory = con.prepareStatement(
                    "INSERT INTO debit(account_id, amount, trans_date, balance) " +
                    "VALUES(?, ?, SYSDATE, (SELECT deposit FROM account WHERE account_id=?))");
            debitHistory.setInt(1, senderId);
            debitHistory.setDouble(2, amount);
            debitHistory.setInt(3, senderId);
            debitHistory.executeUpdate();

            
PreparedStatement creditHistory = con.prepareStatement("INSERT INTO credit(account_id, amount, trans_date, balance) " +
                    "VALUES(?, ?, SYSDATE, (SELECT deposit FROM account WHERE account_id=?))");
            creditHistory.setInt(1, receiverId);
            creditHistory.setDouble(2, amount);
            creditHistory.setInt(3, receiverId);
            creditHistory.executeUpdate();

            
            con.commit();

           
            res.sendRedirect(req.getContextPath() + "/success.html");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
            out.println("<h3>Error: " + e + "</h3>");
        } finally {
            try { if (con != null) con.close(); } catch (Exception e) {}
            
            session.removeAttribute("lock");
        }
    }
}