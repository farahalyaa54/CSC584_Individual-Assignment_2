<%-- 
    Document   : updateProfiles
    Created on : Dec 5, 2026, 3:54:41 PM
    Author     : HP
--%>
<%@page import="com.profile.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    ProfileBean profile = (ProfileBean) request.getAttribute("profile");

    String oldStudentID = (String) request.getAttribute("oldStudentID");

    if (profile != null && oldStudentID == null) {
        oldStudentID = profile.getStudentID();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <title>Edit Student Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="style.css">
    </head>

    <body>
        <div class="container">

            <h1>Edit Student Profile</h1>
            <p class="subtitle">Update the student's information below.</p>

            <% if (profile != null) { %>

            <% if (request.getAttribute("errorMessage") != null) { %>
                <p class="error-message">
                    <%= request.getAttribute("errorMessage") %>
                </p>
            <% } %>

            <form action="ProfileServlet" method="post">

                <input type="hidden" name="action" value="update">

                <label>Student ID</label>
                <input type="hidden" name="oldStudentID"
                       value="<%= oldStudentID %>">

                <input type="text" name="studentID"
                       value="<%= profile.getStudentID() %>" required>

                <label>Name</label>
                <input type="text" name="name"
                       value="<%= profile.getName() %>" required>

                <label>Programme</label>
                <input type="text" name="programme"
                       value="<%= profile.getProgramme() %>" required>

                <label>Email</label>
                <input type="email" name="email"
                       value="<%= profile.getEmail() %>" required>

                <label>Hobbies</label>
                <input type="text" name="hobbies"
                       value="<%= profile.getHobbies() %>">

                <label>Short Self-Introduction</label>
                <textarea name="introduction" rows="5"><%= profile.getIntroduction() %></textarea>

                <button type="submit">Update Profile</button>

            </form>

            <% } else { %>

                <p>Profile not found.</p>

            <% } %>

            <br>
            <a href="viewProfiles.jsp" class="back-button">Back to Profiles</a>

        </div>
    </body>
</html>