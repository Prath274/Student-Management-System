package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/viewStudent")
public class ViewStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");

        // ===== CSS =====
        out.println("<style>");
        out.println("body { font-family: Arial; background:#f4f6f9; }");
        out.println(".container { width:85%; margin:30px auto; background:white; padding:20px; border-radius:10px; box-shadow:0 0 10px #ccc; }");
        out.println("h2 { text-align:center; }");

        out.println("table { width:100%; border-collapse: collapse; margin-top:20px; }");
        out.println("th, td { padding:10px; text-align:center; border-bottom:1px solid #ddd; }");
        out.println("th { background:#4e54c8; color:white; }");

        out.println(".btn { padding:6px 12px; border:none; border-radius:5px; cursor:pointer; color:white; margin:2px; }");

        // BUTTON COLORS
        out.println(".attendance { background:#17a2b8; }");
        out.println(".marks { background:#ff9800; }");
        out.println(".view { background:#28a745; }");
        out.println(".edit { background:#007bff; }");
        out.println(".delete { background:#dc3545; }");

        out.println("</style>");
        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<h2>Student List</h2>");

        // TOP BUTTONS
        out.println("<a href='index.html'><button class='btn edit'>🏠 Home</button></a>");
        out.println("<a href='addStudent.html'><button class='btn edit'>+ Add Student</button></a>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            out.println("<table>");
            out.println("<tr><th>ID</th><th>Name</th><th>Course</th><th>Actions</th></tr>");

            while (rs.next()) {

                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");

                out.println("<td>");

                // ATTENDANCE
                out.println("<a href='AttendanceFormServlet?id=" + id + "'>");
                out.println("<button class='btn attendance'>Attendance</button></a>");

                // MARKS
                out.println("<a href='MarksFormServlet?id=" + id + "'>");
                out.println("<button class='btn marks'>Marks</button></a>");

                // VIEW
                out.println("<a href='studentDetails?id=" + id + "'>");
                out.println("<button class='btn view'>View</button></a>");

                // EDIT
                out.println("<a href='EditServlet?id=" + id + "'>");
                out.println("<button class='btn edit'>Edit</button></a>");

                // DELETE
                out.println("<a href='DeleteStudentServlet?id=" + id + "' onclick='return confirm(\"Are you sure?\")'>");
                out.println("<button class='btn delete'>Delete</button></a>");

                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }

        out.println("</div>");
        out.println("</body></html>");
    }
}