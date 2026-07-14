package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/AttendanceFormServlet")  // ✅ FIXED
public class AttendanceFormServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        String id = req.getParameter("id");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><body style='font-family:Arial;'>");

        out.println("<h2>Add Attendance</h2>");

        out.println("<form action='attendanceServlet' method='post'>");

        out.println("<input type='hidden' name='student_id' value='" + id + "'>");

        out.println("Date: <input type='date' name='date' required><br><br>");

        out.println("Status: <select name='status'>");
        out.println("<option>Present</option>");
        out.println("<option>Absent</option>");
        out.println("</select><br><br>");

        out.println("<button type='submit'>Submit</button>");

        out.println("</form>");

        out.println("<br><a href='studentDetails?id=" + id + "'>⬅ Back</a>");

        out.println("</body></html>");
    }
}