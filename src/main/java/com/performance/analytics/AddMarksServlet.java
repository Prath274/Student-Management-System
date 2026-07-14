package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/AddMarksServlet")
public class AddMarksServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            Connection con = DBConnection.getConnection();

            int studentId = Integer.parseInt(req.getParameter("student_id"));

            String[] subjects = req.getParameterValues("subject");
            String[] marksArr = req.getParameterValues("marks");

            for (int i = 0; i < subjects.length; i++) {

                if (subjects[i] != null && !subjects[i].trim().isEmpty()) {

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO marks(student_id, subject, marks) VALUES(?,?,?)"
                    );

                    ps.setInt(1, studentId);
                    ps.setString(2, subjects[i]);
                    ps.setInt(3, Integer.parseInt(marksArr[i]));

                    ps.executeUpdate();
                }
            }

            con.close();

            // Redirect back to student details
            res.sendRedirect("studentDetails?id=" + studentId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}