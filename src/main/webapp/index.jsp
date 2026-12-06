<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.Task" %>

<!DOCTYPE html>
<html>

<head>
    <title>To-Do List</title>
</head>

<body>

<h1>My Docker To-Do List</h1>
<p><strong>Application Version 2.0</strong></p>

<p>
    <a href="<%= request.getContextPath() %>/todo?action=addPage">
        Add To-Do Item
    </a>
</p>

<p>
    <a href="<%= request.getContextPath() %>/todo?action=deletePage">
        Delete To-Do Item
    </a>
</p>

<%
    List<Task> tasks =
            (List<Task>) request.getAttribute("tasks");

    if (tasks == null || tasks.isEmpty()) {
%>

<p>No tasks found.</p>

<%
} else {
%>

<table border="1" cellpadding="8">

    <tr>
        <th>ID</th>
        <th>Description</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <%
        for (Task task : tasks) {
    %>

    <tr>
        <td><%= task.getId() %></td>
        <td><%= task.getDescription() %></td>

        <td>
            <%= task.isCompleted() ? "Completed" : "Not Completed" %>
        </td>

        <td>
            <% if (!task.isCompleted()) { %>
            <a href="<%= request.getContextPath() %>/todo?action=complete&id=<%= task.getId() %>">
                Mark Complete
            </a>
            <% } else { %>
            <a href="<%= request.getContextPath() %>/todo?action=reopen&id=<%= task.getId() %>">
                Reopen Task
            </a>
            <% } %>
        </td>
    </tr>

    <%
        }
    %>

</table>

<%
    }
%>

</body>
</html>