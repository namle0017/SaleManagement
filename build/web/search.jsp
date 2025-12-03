<%-- 
    Document   : search
    Created on : Jun 19, 2025, 6:35:46 PM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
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


        <form action="MainController" method="post">
            <input type="text" name="txtsearch" size="40" value="${sessionScope.SEARCHVALUE}"/>
            <input type="submit" value="Search" name="action" />
        </form>

        <p></p>
        <p style="text-align: right; width: 480px">
            <c:url var="addNew" value="MainController">
                <c:param name="action" value="Addnew"/>
            </c:url>
            <a href="${addNew}">Add New</a>
        </p>

        <table border='1'>   

            <tr>
                <th>No</th>
                <th>Invoice ID</th>
                <th>Invoice Date</th>
                <th>Customer</th>
                <th>User ID</th>
                <th>Delete</th>
                <th>Update</th>
                <th>View Detail</th>
            </tr>
            <c:forEach var="x" varStatus="counter" items="${sessionScope.LISTINVOICE}">
                <tr>
                    <td>
                        ${counter.count}
                    </td>
                    <td>
                        ${x.getInvID()}
                    </td>
                    <td>
                        ${x.getInvDate()}
                    </td>
                    <td>
                        ${x.getCustomer()}
                    </td>
                    <td>
                        ${x.getUserID()}
                    </td>
                    <td>
                        <c:url var="delete" value="MainController">
                            <c:param name="action" value="Delete"/>
                            <c:param name="invID" value="${x.getInvID()}"/>
                        </c:url>
                        <a href="${delete}">Delete</a>
                    </td>
                    <td>
                        <c:url var="update" value="MainController">
                            <c:param name="action" value="UpdateInv"/>
                            <c:param name="invID" value="${x.getInvID()}"/>
                            <c:param name="invDate" value="${x.getInvDate()}"/>
                            <c:param name="customer" value="${x.getCustomer()}"/>
                            <c:param name="userID" value="${x.getUserID()}"/>
                        </c:url>
                        <a href="${update}">Update</a>
                    </td>
                    <td>
                        <c:url var="viewDetail" value="MainController">
                            <c:param name="action" value="ViewDetailInv"/>
                            <c:param name="invID" value="${x.getInvID()}"/>
                        </c:url>
                        <a href="${viewDetail}">View Detail</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
        <p></p>
        
        <c:set var="invErr" value="${sessionScope.INV_ERROR}" />    
        <p>Total amount: ${sessionScope.TOTALAMOUNT} VND</p>
        <span style="color: #ff3333">${invErr.getInvDeleteErr()}</span>
        <span style="color: #ff3333">${invErr.getViewDetailErr()}</span>
        <p>
            <c:url var="logOut" value="MainController">
                <c:param name="action" value="Logout"/>
            </c:url>
            <a href="${logOut}">Log out</a>
        </p>
        <c:remove var="INV_ERROR" scope="session" />
    </body>
</html>
