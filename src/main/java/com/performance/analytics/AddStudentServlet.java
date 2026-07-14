package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        out.println("<html><body style='font-family:Arial;'>");

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();

            int id = Integer.parseInt(req.getParameter("id").trim());
            String name = req.getParameter("name");
            int age = Integer.parseInt(req.getParameter("age").trim());
            String course = req.getParameter("course");

            ps = con.prepareStatement(
                "INSERT INTO students(id,name,age,course) VALUES(?,?,?,?)"
            );

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<h2 style='color:green;'>Student Added Successfully ✔</h2>");
            } else {
                out.println("<h2 style='color:red;'>Failed to Add Student</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace(); // check console
            out.println("<h2 style='color:red;'>Error: " + e.getMessage() + "</h2>");
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        out.println("<br><a href='addStudent.html'>Add Another</a>");
        out.println("<br><a href='viewStudent'>View Students</a>");
        out.println("</body></html>");
    }
}