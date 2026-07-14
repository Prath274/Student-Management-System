package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.*;
import java.sql.*;

@WebServlet("/getStudents")
public class GetStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id FROM students");

            out.println("<option value=''>Select Student ID</option>");

            while(rs.next()) {
                int id = rs.getInt(1);
                out.println("<option value='" + id + "'>" + id + "</option>");
            }

        } catch(Exception e) {
            out.println("Error: " + e);
        }
    }
}