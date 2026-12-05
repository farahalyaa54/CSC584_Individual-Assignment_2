<%-- 
    Document   : profile
    Created on : Nov 12, 2026, 8:03:54 PM
    Author     : HP
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>My Personal Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <div class="container">
        <h1>My Personal Profile</h1>

        <% if 
                (request.getAttribute("errorMessage") != null) { 
        %>
            
        <p style="color:red;">
            <%= 
                request.getAttribute("errorMessage") 
            %>
        </p>
        <% } else { %>

            <p>Your submitted information is displayed below.</p>

            <div class="profile-details">
                <p><strong>Name:</strong> ${requestScope.profile.name}</p>

                <p><strong>Student ID:</strong>
                    ${requestScope.profile.studentID}</p>

                <p><strong>Programme:</strong>
                    ${requestScope.profile.programme}</p>

                <p><strong>Email:</strong>
                    ${requestScope.profile.email}</p>

                <p><strong>Hobbies:</strong>
                    ${requestScope.profile.hobbies}</p>

                <p><strong>Short Self-Introduction:</strong></p>
                <p>${requestScope.profile.introduction}</p>
            </div>

        <% } %>

        <a href="index.html" class="back-button">Back to Form</a>
        <br><br>
        <a href="viewProfiles.jsp">View All Profiles</a>

        </div>
    </body>
</html>
