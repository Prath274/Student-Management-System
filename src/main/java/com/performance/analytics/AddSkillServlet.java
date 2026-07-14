package com.performance.analytics;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/addSkill")
public class AddSkillServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            String[] subjects = request.getParameterValues("subject");
            String[] marks = request.getParameterValues("marks");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO marks VALUES(?,?,?)"
            );

            int total = 0;
            int count = 0;

            for(int i=0;i<subjects.length;i++) {

                int m = Integer.parseInt(marks[i]);

                ps.setInt(1, id);
                ps.setString(2, subjects[i]);
                ps.setInt(3, m);
                ps.executeUpdate();

                total += m;
                count++;
            }

            int avg = (count == 0) ? 0 : total / count;

            String grade;

            if(avg >= 90)
                grade = "A";
            else if(avg >= 75)
                grade = "B";
            else if(avg >= 50)
                grade = "C";
            else
                grade = "F";

            out.println("<h2>Marks Added Successfully</h2>");
            out.println("<h3>Total: " + total + "</h3>");
            out.println("<h3>Average: " + avg + "</h3>");
            out.println("<h3>Grade: " + grade + "</h3>");

            out.println("<a href='index.html'><button>Home</button></a>");
            out.println("<a href='marks.html'><button>Add Again</button></a>");

        } catch(Exception e) {
            out.println(e);
        }
    }
}