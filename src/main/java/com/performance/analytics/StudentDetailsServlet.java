package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/studentDetails")
public class StudentDetailsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        out.println("<html><body style='font-family:Arial;'>");

        try {
            Connection con = DBConnection.getConnection();

            int id = Integer.parseInt(req.getParameter("id"));

            // ================= STUDENT DETAILS =================
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM students WHERE id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Student Details</h2>");
                out.println("<b>ID:</b> " + rs.getInt("id") + "<br>");
                out.println("<b>Name:</b> " + rs.getString("name") + "<br>");
                out.println("<b>Course:</b> " + rs.getString("course") + "<br>");
            }

            // ================= ATTENDANCE =================
            out.println("<h3>Attendance Records</h3>");

            PreparedStatement psA = con.prepareStatement(
                "SELECT date, status FROM attendance WHERE student_id=?"
            );
            psA.setInt(1, id);
            ResultSet rsA = psA.executeQuery();

            int totalDays = 0;
            int presentDays = 0;

            while (rsA.next()) {
                totalDays++;

                String status = rsA.getString("status");

                if ("Present".equalsIgnoreCase(status)) {
                    presentDays++;
                }

                out.println(rsA.getDate("date") + " : " + status + "<br>");
            }

            int absentDays = totalDays - presentDays;

            double attendancePercentage = 0;
            if (totalDays > 0) {
                attendancePercentage = (presentDays * 100.0) / totalDays;
            }

            out.println("<br><b>Total Days:</b> " + totalDays);
            out.println("<br><b>Present:</b> " + presentDays);
            out.println("<br><b>Absent:</b> " + absentDays);
            out.println("<br><b>Attendance %:</b> " + String.format("%.2f", attendancePercentage) + "%");

            // ================= MARKS =================
            out.println("<h3>Marks</h3>");

            PreparedStatement psM = con.prepareStatement(
                "SELECT subject, marks FROM marks WHERE student_id=?"
            );
            psM.setInt(1, id);

            ResultSet rsM = psM.executeQuery();

            int totalMarks = 0;
            int subjectCount = 0;

            while (rsM.next()) {
                int mark = rsM.getInt("marks");

                totalMarks += mark;
                subjectCount++;

                out.println(rsM.getString("subject") + " : " + mark + "<br>");
            }

            double percentage = 0;
            if (subjectCount > 0) {
                percentage = totalMarks / (double) subjectCount;
            }

            // ================= RATING =================
            String rating;

            if (percentage >= 90) {
                rating = "<span style='color:green;'>Excellent 🌟</span>";
            } else if (percentage >= 75) {
                rating = "<span style='color:blue;'>Good 👍</span>";
            } else if (percentage >= 50) {
                rating = "<span style='color:orange;'>Average 🙂</span>";
            } else {
                rating = "<span style='color:red;'>Poor ❌</span>";
            }

            out.println("<br><b>Total Marks:</b> " + totalMarks);
            out.println("<br><b>Subjects:</b> " + subjectCount);
            out.println("<br><b>Percentage:</b> " + String.format("%.2f", percentage) + "%");
            out.println("<br><b>Performance:</b> " + rating);

            // ================= BUTTONS =================
            out.println("<br><br>");

            out.println("<a href='MarksFormServlet?id=" + id + "'>");
            out.println("<button>Add Marks</button></a> ");

            out.println("<a href='AttendanceFormServlet?id=" + id + "'>");
            out.println("<button>Add Attendance</button></a> ");

            out.println("<a href='EditServlet?id=" + id + "'>");
            out.println("<button>Edit Student</button></a> ");

            out.println("<br><br>");
            out.println("<a href='viewStudent'>⬅ Back</a>");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        }

        out.println("</body></html>");
    }
}