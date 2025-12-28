<%@ page import="model.ProfileBean" %>

<%
ProfileBean p = (ProfileBean) request.getAttribute("profile");
%>

<h2>Profile Saved</h2>

Student ID: <%= p.getStudentId() %><br>
Name: <%= p.getName() %><br>
Programme: <%= p.getProgramme() %><br>
Hobby: <%= p.getHobby() %><br>
Email: <%= p.getEmail() %><br>

<br>
<a href="index.html">Add New</a> |
<a href="viewProfiles.jsp">View All</a>
