package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/attendanceServlet")   // URL mapping (used in form action)
public class AttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        try {
            // 🔗 DB Connection
            Connection con = DBConnection.getConnection();

            // 📥 Get form data
            int studentId = Integer.parseInt(req.getParameter("student_id"));
            String date = req.getParameter("date");
            String status = req.getParameter("status");

            // 🧾 Insert into DB
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance(student_id, date, status) VALUES(?,?,?)"
            );

            ps.setInt(1, studentId);
            ps.setString(2, date);
            ps.setString(3, status);

            int rows = ps.executeUpdate();

            // ✅ Success message
            if (rows > 0) {
                out.println("<h2 style='color:green;'>Attendance Added Successfully ✔</h2>");
            } else {
                out.println("<h2 style='color:red;'>Failed to Add Attendance</h2>");
            }

            // 🔙 Navigation
            out.println("<br><a href='studentDetails?id=" + studentId + "'>⬅ Back to Student</a>");
            out.println("<br><a href='viewStudent'>📋 View Students</a>");

            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}