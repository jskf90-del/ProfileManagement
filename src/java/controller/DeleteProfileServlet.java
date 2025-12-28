package controller;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/DeleteProfileServlet")
public class DeleteProfileServlet extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));

    try {
        Class.forName("org.apache.derby.jdbc.ClientDriver");

        Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/student_profiles",
            "app",
            "app"
        );

        PreparedStatement ps =
            conn.prepareStatement("DELETE FROM profiles WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        conn.close();

        response.sendRedirect("viewProfiles.jsp");

    } catch (Exception e) {
        response.getWriter().println(e);
    }
}
}

