package com.txt;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class two extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        String name = request.getParameter("name");

        pw.println("<html><body>");
        pw.println("<h2>Hello " + name + "</h2>");

        pw.println("<form action='three' method='get'>");
        pw.println("<input type='hidden' name='name' value='" + name + "'>");
        pw.println("City: <input type='text' name='city'><br><br>");
        pw.println("<input type='submit' value='Next'>");
        pw.println("</form>");

        pw.println("</body></html>");
        pw.close();
    }
}