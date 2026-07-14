package com.performance.analytics;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/report")
public class StudentReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Connection con = DBConnection.getConnection();

            // ================= STUDENT DETAILS =================
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT * FROM students WHERE id=?"
            );
            ps1.setInt(1, id);
            ResultSet rs1 = ps1.executeQuery();

            out.println("<h1>🎓 Student Report Card</h1>");

            if(rs1.next()) {
                out.println("<h2>Student Details</h2>");
                out.println("ID: " + rs1.getInt(1) + "<br>");
                out.println("Name: " + rs1.getString(2) + "<br>");
                out.println("Age: " + rs1.getInt(3) + "<br>");
                out.println("Course: " + rs1.getString(4) + "<br><br>");
            }

            // ================= MARKS =================
            PreparedStatement ps2 = con.prepareStatement(
                "SELECT subject, marks FROM marks WHERE student_id=?"
            );
            ps2.setInt(1, id);
            ResultSet rs2 = ps2.executeQuery();

            out.println("<h2>📊 Marks</h2>");

            int totalMarks = 0;
            int subjectCount = 0;

            while(rs2.next()) {
                String subject = rs2.getString(1);
                int marks = rs2.getInt(2);

                out.println(subject + " : " + marks + "<br>");

                totalMarks += marks;
                subjectCount++;
            }

            double average = (subjectCount == 0) ? 0 : (totalMarks * 1.0 / subjectCount);

            String grade;
            if(average >= 90)
                grade = "A";
            else if(average >= 75)
                grade = "B";
            else if(average >= 50)
                grade = "C";
            else
                grade = "F";

            out.println("<br><b>Total Marks:</b> " + totalMarks);
            out.println("<br><b>Average:</b> " + average);
            out.println("<br><b>Grade:</b> " + grade);

            // ================= ATTENDANCE =================
            PreparedStatement ps3 = con.prepareStatement(
                "SELECT status FROM attendance WHERE student_id=?"
            );
            ps3.setInt(1, id);
            ResultSet rs3 = ps3.executeQuery();

            int present = 0;
            int totalDays = 0;

            while(rs3.next()) {
                totalDays++;

                String status = rs3.getString(1);

                if(status.equalsIgnoreCase("Present")) {
                    present++;
                }
            }

            double attendancePercent = 0;

            if(totalDays != 0) {
                attendancePercent = (present * 100.0) / totalDays;
            }

            String attGrade;

            if(attendancePercent >= 90)
                attGrade = "Excellent";
            else if(attendancePercent >= 75)
                attGrade = "Good";
            else if(attendancePercent >= 50)
                attGrade = "Average";
            else
                attGrade = "Poor";

            out.println("<h2>📅 Attendance Report</h2>");
            out.println("Total Days: " + totalDays + "<br>");
            out.println("Present Days: " + present + "<br>");
            out.println("Attendance %: " + attendancePercent + "%<br>");
            out.println("Attendance Grade: " + attGrade + "<br>");

            // ================= BUTTONS =================
            out.println("<br><br>");
            out.println("<a href='viewStudent'><button>⬅ Back</button></a>");
            out.println("<a href='index.html'><button>🏠 Home</button></a>");

        } catch(Exception e) {
            out.println("<h3>Error: " + e + "</h3>");
        }
    }
}