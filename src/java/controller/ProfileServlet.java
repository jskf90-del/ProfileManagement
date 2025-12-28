package controller;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import model.ProfileBean;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

    String studentId = request.getParameter("studentId");
    String name = request.getParameter("name");
    String programme = request.getParameter("programme");
    String hobby = request.getParameter("hobby");
    String email = request.getParameter("email");

    ProfileBean p = new ProfileBean();
    p.setStudentId(studentId);
    p.setName(name);
    p.setProgramme(programme);
    p.setHobby(hobby);
    p.setEmail(email);

    try {
        Class.forName("org.apache.derby.jdbc.ClientDriver");

        Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/student_profiles",
            "app",
            "app"
        );

        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO profiles (studentId,name,programme,hobby,email) VALUES (?,?,?,?,?)"
        );
        ps.setString(1, studentId);
        ps.setString(2, name);
        ps.setString(3, programme);
        ps.setString(4, hobby);
        ps.setString(5, email);

        ps.executeUpdate();
        conn.close();

        request.setAttribute("profile", p);
        request.getRequestDispatcher("profile.jsp").forward(request, response);

    } catch (Exception e) {
        response.getWriter().println(e);
    }
}
}
