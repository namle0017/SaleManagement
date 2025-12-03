<%-- 
    Document   : search
    Created on : Jun 19, 2025, 6:35:46 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search Page</title>
    </head>
    <body>
        <h1>
            Welcome, ${sessionScope.FULLNAME}
        </h1>

        <p></p>

        <table border='1'>   

            <tr>
                <th>No</th>
                <th>Invoice ID</th>
                <th>Product ID</th>
                <th>Quantity</th>
                <th>Price</th>
            </tr>
            <c:forEach var="x" varStatus="counter" items="${sessionScope.DETAILLIST}">

                <tr>
                    <td>
                        ${counter.count}
                    </td>
                    <td>
                        ${x.getInvID()}
                    </td>
                    <td>
                        ${x.getProID()}
                    </td>
                    <td>
                        ${x.getQuantity()}
                    </td>
                    <td>
                        ${x.getPrice()}
                    </td>
                </tr>
            </c:forEach>
        </table>
        <p></p>
        <div>
            <c:url var="cancel" value="MainController">
                <c:param name="action" value="Cancel"/>
            </c:url>
            <button><a href="${cancel}" target="_blank">Cancel</a> </button>
        </div>

    </body>
</html>
