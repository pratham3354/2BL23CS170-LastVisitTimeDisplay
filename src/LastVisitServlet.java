import java.io.*;
import java.util.Date;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LastVisitServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String lastVisit = null;

        // Read cookies
        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName().equals("lastVisit")) {
                    lastVisit = c.getValue().replace("_", " ");
                    break;
                }
            }
        }

        // Current time
        String currentTime = new Date().toString();

        // Create/update cookie
        Cookie cookie = new Cookie("lastVisit",
                currentTime.replace(" ", "_"));

        cookie.setMaxAge(30 * 86400);

        response.addCookie(cookie);

        // Output UI
        out.println("<html>");
        out.println("<head><title>Last Visit</title></head>");

        out.println("<body style='font-family:Arial;background:#f2f2f2;'>");

        out.println("<div style='width:450px;margin:100px auto;padding:25px;"
                + "background:white;border-radius:10px;"
                + "box-shadow:0 0 10px gray;text-align:center;'>");

        out.println("<h2 style='color:#333;'>Last Visit Tracker</h2>");

        if (lastVisit == null) {

            out.println("<h3 style='color:green;'>Welcome! First time visitor.</h3>");

        } else {

            out.println("<h3 style='color:blue;'>Your Last Visit:</h3>");
            out.println("<p>" + lastVisit + "</p>");
        }

        out.println("<br>");
        out.println("<a href='index.html'>Go Back</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}