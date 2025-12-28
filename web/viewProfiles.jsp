<%@ page import="java.sql.*" %>

<h2>All Profiles</h2>

<form method="get">
<input name="keyword" placeholder="Search by ID or Name">
<button type="submit">Search</button>
</form>

<br>

<table border="1" cellpadding="6">
<tr>
<th>ID</th><th>Student ID</th><th>Name</th>
<th>Programme</th><th>Hobby</th><th>Email</th>
<th>Action</th>
</tr>

<%
String keyword = request.getParameter("keyword");

Class.forName("org.apache.derby.jdbc.ClientDriver");
Connection conn = DriverManager.getConnection(
    "jdbc:derby://localhost:1527/student_profiles",
    "app",
    "app"
);

PreparedStatement ps;
if (keyword != null && !keyword.isEmpty()) {
    ps = conn.prepareStatement(
        "SELECT * FROM profiles WHERE studentId LIKE ? OR name LIKE ?"
    );
    ps.setString(1, "%" + keyword + "%");
    ps.setString(2, "%" + keyword + "%");
} else {
    ps = conn.prepareStatement("SELECT * FROM profiles");
}

ResultSet rs = ps.executeQuery();
while (rs.next()) {
%>
<tr>
<td><%= rs.getInt("id") %></td>
<td><%= rs.getString("studentId") %></td>
<td><%= rs.getString("name") %></td>
<td><%= rs.getString("programme") %></td>
<td><%= rs.getString("hobby") %></td>
<td><%= rs.getString("email") %></td>
<td>
<a href="DeleteProfileServlet?id=<%= rs.getInt("id") %>"
onclick="return confirm('Delete?')">Delete</a>
</td>
</tr>
<% } conn.close(); %>
</table>

<br>
<a href="index.html">Back</a>

