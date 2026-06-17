<%-- 
    Document   : login
    Created on : Jun 12, 2026, 10:44:30 AM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <h1>Prijava na sistem</h1>
        <c:if test="${not empty error}">
            <p style="color:red">${error}</p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <label for="username">Username:
                <input type="text" name="username" required>
            </label>
            <br><br>
            <label for="password">Password
                <input type="password" name="password" required>
            </label>
            <br><br>
            <button type="submit">Login</button>
        </form>

    </body>
</html>
