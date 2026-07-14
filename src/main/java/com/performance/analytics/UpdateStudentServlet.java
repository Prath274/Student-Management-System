package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        PrintWriter out = res.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            int age = Integer.parseInt(req.getParameter("age"));
            String course = req.getParameter("course");

            PreparedStatement ps = con.prepareStatement(
                "UPDATE students SET name=?, age=?, course=? WHERE id=?"
            );

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);

            ps.executeUpdate();

            out.println("<h2>Updated Successfully ✔</h2>");
            out.println("<a href='viewStudent'>Back</a>");

            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}