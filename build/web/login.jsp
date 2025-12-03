<%-- 
    Document   : login
    Created on : Jun 19, 2025, 6:35:36 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <h1>${sessionScope.mess}</h1>
        <form action="MainController" method="post">
            <p>
                username <input type="text" name="userID"/>
            </p>
            <p>
                password <input type="password" name="password"/>
            </p>

            <p>
                <input type="submit" value="Login" name="action"/>
                <input type="reset" value="Reset"/>
            </p>
        </form>
    </body>
</html>
