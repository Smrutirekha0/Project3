package com.txt;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class one extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        pw.println("<html><body>");
        pw.println("<h2>Enter Your Name</h2>");

        pw.println("<form action='two' method='get'>");
        pw.println("Name: <input type='text' name='name'><br><br>");
        pw.println("<input type='submit' value='Next'>");
        pw.println("</form>");

        pw.println("</body></html>");
        pw.close();
    }
}