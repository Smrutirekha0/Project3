package com.txt;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class three extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        String name = request.getParameter("name");
        String city = request.getParameter("city");

        // Create session
        HttpSession session = request.getSession();
        session.setAttribute("name", name);
        session.setAttribute("city", city);

        pw.println("<html><body>");

        pw.println("<h2>Data Saved</h2>");
        pw.println("Name: " + name + "<br>");
        pw.println("City: " + city + "<br><br>");

        pw.println("<form action='index.html'>");
        pw.println("<input type='submit' value='OK'>");
        pw.println("</form>");

        pw.println("</body></html>");

        pw.close();
    }
}