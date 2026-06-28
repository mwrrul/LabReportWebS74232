<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Date"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Greeting Page</title>
    </head>
    <body>
        <%
            // Step 4: Ensure the page refreshes automatically every 5 seconds
            response.setIntHeader("Refresh", 5);
            
            // Retrieve the name passed from the Servlet
            String name = (String) request.getAttribute("user");
            
            // Create a Date object for the current time
            Date currentDate = new Date();
        %>

        <%-- Display the greeting message --%>
        <h1>Hello, <%= name %>!</h1>
        
        <%-- Display the current date and time --%>
        <p>Current date and time is: <strong><%= currentDate.toString() %></strong></p>
        
        <p><small>This page is set to auto-refresh every 5 seconds.</small></p>
    </body>
</html>