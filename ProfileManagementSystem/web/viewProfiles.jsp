<%-- 
    Document   : viewProfiles
    Created on : Dec 5, 2026, 2:29:34 PM
    Author     : HP
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="com.profile.ProfileBean"%>
<%@page import="com.profile.ProfileDB"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    ProfileDB db = new ProfileDB();
    ArrayList<ProfileBean> profileList = db.getAllProfiles();
%>

<!DOCTYPE html>
<html>
    <head>
        <title>All Student Profiles</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="style.css">
    </head>

    <body>
        <div class="container table-page">

            <h1>All Student Profiles</h1>
            <p class="subtitle">List of profiles stored in the database.</p>

            <!-- Search Button -->
            <p>
                <a href="searchProfiles.jsp" class="back-button">
                    Search Profile
                </a>
            </p>

            <% if (profileList.isEmpty()) { %>

                <p>No profiles found.</p>

            <% } else { %>

                <div class="table-container">

                    <table>
                        <tr>
                            <th>Student ID</th>
                            <th>Name</th>
                            <th>Programme</th>
                            <th>Email</th>
                            <th>Hobbies</th>
                            <th>Introduction</th>
                            <th>Action</th>
                        </tr>

                        <% for (ProfileBean profile : profileList) { %>

                        <tr>
                            <td><%= profile.getStudentID() %></td>
                            <td><%= profile.getName() %></td>
                            <td><%= profile.getProgramme() %></td>
                            <td><%= profile.getEmail() %></td>
                            <td><%= profile.getHobbies() %></td>
                            <td><%= profile.getIntroduction() %></td>

                            <td>
                                <!-- Edit Button -->
                                <form action="ProfileServlet" method="get">
                                    <input type="hidden" name="action" value="edit">
                                    <input type="hidden" name="studentID"
                                           value="<%= profile.getStudentID() %>">
                                    <button type="submit">Edit</button>
                                </form>

                                <br>

                                <!-- Delete Button -->
                                <form action="ProfileServlet" method="get">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="studentID"
                                           value="<%= profile.getStudentID() %>">
                                    <button type="submit">Delete</button>
                                </form>
                            </td>
                        </tr>

                        <% } %>

                    </table>

                </div>

            <% } %>

            <br>
            <a href="index.html" class="back-button">Back to Form</a>

        </div>
    </body>
</html>
