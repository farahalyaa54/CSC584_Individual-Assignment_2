<%-- 
    Document   : searchProfiles
    Created on : Dec 5, 2026, 3:54:24 PM
    Author     : HP
--%>


<%@page import="java.util.ArrayList"%>
<%@page import="com.profile.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <title>Search Student Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="style.css">
    </head>

    <body>
        <div class="container">

            <h1>Search Student Profile</h1>
            <p class="subtitle">Search by Student ID or Name.</p>

            <form action="ProfileServlet" method="get">

                <input type="hidden" name="action" value="search">

                <label>Student ID or Name</label>
                <input type="text" name="keyword"
                       placeholder="Enter Student ID or Name"
                       value="<%= request.getAttribute("keyword") != null ? request.getAttribute("keyword") : "" %>"
                       required>

                <button type="submit">Search</button>

            </form>

            <%
                ArrayList<ProfileBean> profileList =
                    (ArrayList<ProfileBean>) request.getAttribute("profileList");

                if (profileList != null) {
            %>

                <h2>Search Results</h2>

                <% if (profileList.isEmpty()) { %>

                    <p>No matching profiles found.</p>

                <% } else { %>

                    <div class="table-container">
                        <table>
                            <tr>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Programme</th>
                                <th>Email</th>
                            </tr>

                            <% for (ProfileBean profile : profileList) { %>

                            <tr>
                                <td><%= profile.getStudentID() %></td>
                                <td><%= profile.getName() %></td>
                                <td><%= profile.getProgramme() %></td>
                                <td><%= profile.getEmail() %></td>
                            </tr>

                            <% } %>
                        </table>
                    </div>

                <% } %>

            <% } %>

            <br>
            <a href="viewProfiles.jsp" class="back-button">View All Profiles</a>

        </div>
    </body>
</html>
