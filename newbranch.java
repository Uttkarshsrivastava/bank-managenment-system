import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.Random;

public class newbranch extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String bName = req.getParameter("branchName");
        String ste = req.getParameter("state");
        String add = req.getParameter("address");
        String pcode = req.getParameter("pincode");
        String opDate = req.getParameter("openingDate");
        String sts = req.getParameter("status");
        String update = "";

        // OTP generation
        Random random = new Random();
        String s = "34569";
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            otp.append(s.charAt(random.nextInt(s.length())));
        }

        String branchCode = otp.toString();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "system",
                    "system");

            PreparedStatement ps = con.prepareStatement(
                    "insert into new_branch values(?,?,?,?,?,?,?,?)");
            ps.setString(1, branchCode);
            ps.setString(2, bName);
            ps.setString(3, ste);
            ps.setString(4, add);
            ps.setString(5, pcode);
          ps.setDate(6, java.sql.Date.valueOf(opDate));
            ps.setString(7, sts);
            ps.setString(8, update);

            ps.executeUpdate();

             RequestDispatcher rd = req.getRequestDispatcher("Login.html");
             rd.include(req, res);

            out.println("<br> Hey " + bName + ", your branch is successfully created");

            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }

        out.close();
    }

    public void destroy() {
    }

    public String getServletInfo() {
        return null;
    }

    public ServletConfig getServletConfig() {
        return null;
    }
}