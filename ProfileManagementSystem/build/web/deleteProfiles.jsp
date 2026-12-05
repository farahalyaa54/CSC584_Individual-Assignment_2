<%-- 
    Document   : deleteProfiles
    Created on : Dec 5, 2026, 3:54:51 PM
    Author     : HP
--%>

<%@page import="com.profile.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    ProfileBean profile = (ProfileBean) request.getAttribute("profile");
%>

<!DOCTYPE html>
<html>
    <head>
        <title>Delete Student Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="style.css">
    </head>

    <body>
        <div class="container">

            <h1>Delete Student Profile</h1>
            <p class="subtitle">Confirm the profile you want to delete.</p>

            <% if (profile != null) { %>

                <div class="profile-details">
                    <p><strong>Student ID:</strong> <%= profile.getStudentID() %></p>
                    <p><strong>Name:</strong> <%= profile.getName() %></p>
                    <p><strong>Programme:</strong> <%= profile.getProgramme() %></p>
                    <p><strong>Email:</strong> <%= profile.getEmail() %></p>
                </div>

                <p>Are you sure you want to delete this profile?</p>

                <form action="ProfileServlet" method="post">
                    <input type="hidden" name="action" value="confirmDelete">
                    <input type="hidden" name="studentID"
                           value="<%= profile.getStudentID() %>">

                    <button type="submit">Confirm Delete</button>
                </form>

            <% } else { %>

                <p>Profile not found.</p>

            <% } %>

            <br>
            <a href="viewProfiles.jsp" class="back-button">Cancel</a>

        </div>
    </body>
</html>

