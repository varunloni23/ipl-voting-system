import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class VoteServlet extends HttpServlet {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/poll_system";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String team = request.getParameter("team");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            PreparedStatement ps = con.prepareStatement("INSERT INTO votes (team) VALUES (?)");
            ps.setString(1, team);
            ps.executeUpdate();

            ResultSet rs = con.createStatement().executeQuery(
                "SELECT team, COUNT(*) AS vote_count FROM votes GROUP BY team ORDER BY vote_count DESC");

            out.println("<html><head><title>Results</title><style>" +
                "body{font-family:Arial;background:#f2f2f2;text-align:center;padding-top:40px}" +
                "h1{color:#2c3e50}h2{color:#27ae60}" +
                "table{margin:20px auto;border-collapse:collapse;background:white;box-shadow:0 0 10px rgba(0,0,0,.1)}" +
                "th,td{padding:12px 30px;border:1px solid #ddd}th{background:#2980b9;color:#fff}" +
                "a{display:inline-block;margin-top:20px;padding:10px 25px;background:#2980b9;color:#fff;text-decoration:none;border-radius:5px}" +
                "</style></head><body>");
            out.println("<h1>Thanks for voting for " + team + "!</h1><h2>Current Results</h2>");
            out.println("<table><tr><th>Team</th><th>Votes</th></tr>");
            while (rs.next())
                out.println("<tr><td>" + rs.getString("team") + "</td><td>" + rs.getInt("vote_count") + "</td></tr>");
            out.println("</table><a href='index.html'>Vote Again</a></body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
