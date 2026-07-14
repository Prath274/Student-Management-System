package com.performance.analytics;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/MarksFormServlet")
public class MarksFormServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        String id = req.getParameter("id");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><body>");
        out.println("<h2>Add Multiple Subjects</h2>");

        out.println("<form action='AddMarksServlet' method='post'>");
        out.println("<input type='hidden' name='student_id' value='" + id + "'>");

        out.println("<div id='subjects'>");

        // first row
        out.println("Subject: <input name='subject'> ");
        out.println("Marks: <input name='marks' type='number'><br><br>");

        out.println("</div>");

        // button to add more
        out.println("<button type='button' onclick='addField()'>+ Add More</button><br><br>");

        out.println("<button type='submit'>Submit</button>");

        // JS
        out.println("<script>");
        out.println("function addField(){");
        out.println("var div = document.getElementById('subjects');");
        out.println("div.innerHTML += \"Subject: <input name='subject'> Marks: <input name='marks' type='number'><br><br>\";");
        out.println("}");
        out.println("</script>");

        out.println("</form>");

        out.println("</body></html>");
    }
}