package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        PrintWriter out = res.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            int id = Integer.parseInt(req.getParameter("id"));

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM students WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<html><body>");
                out.println("<h2>Edit Student</h2>");

                out.println("<form action='UpdateStudentServlet' method='post'>");

                out.println("<input type='hidden' name='id' value='" + rs.getInt("id") + "'>");

                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br><br>");
                out.println("Age: <input type='number' name='age' value='" + rs.getInt("age") + "'><br><br>");
                out.println("Course: <input type='text' name='course' value='" + rs.getString("course") + "'><br><br>");

                out.println("<button type='submit'>Update</button>");
                out.println("</form>");

                out.println("</body></html>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}