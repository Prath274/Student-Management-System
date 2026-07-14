package com.performance.analytics;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

// ✅ REQUIRED IMPORTS
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/viewSkill")
public class ViewSkillServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String date = request.getParameter("date");
            String status = request.getParameter("status");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance VALUES(?,?,?)"
            );

            ps.setInt(1, id);
            ps.setString(2, date);     // OK for MySQL DATE
            ps.setString(3, status);

            ps.executeUpdate();

            // ✅ SUCCESS MESSAGE + NAVIGATION
            out.println("<h3>Attendance Added Successfully</h3>");
            out.println("<a href='index.html'>Go to Home</a><br>");
            out.println("<a href='attendance.html'>Add Again</a>");

        } catch (Exception e) {
            out.println("<h3>Error: " + e + "</h3>");
        }
    }
}