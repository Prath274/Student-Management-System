package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            Connection con = DBConnection.getConnection();

            int id = Integer.parseInt(req.getParameter("id"));

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM students WHERE id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();

            con.close();

            // Redirect back to list
            res.sendRedirect("viewStudent");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}