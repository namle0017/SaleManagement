<%-- 
    Document   : updateInvoice
    Created on : Jun 19, 2025, 6:36:01 PM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Update Invoice</title>
        <style>
            div{
                width: 600px;
                height:40px;
            }

            div label{
                width: 100px;
                display:inline-block;
            }

            a{
                text-decoration: none;
                color:#333333;
            }

            span{
                color: #ff3333;
            }
        </style>
    </head>
    <body>
        <form action="MainController">
            <h2>Update invoice information</h2>
            <c:set var="invErr" value="${sessionScope.INV_ERROR}" />
            <div>
                <label>Invoice ID</label><input type="text" name="invID" value="${empty param.hinvID ? param.invID : param.hinvID}" disabled="true">
                <input type="hidden" name="hinvID" value="${empty param.hinvID ? param.invID : param.hinvID}"/>
            </div>

            <div>
                <label>Invoice Date</label><input type="text" name="invDate" value="${param.invDate}"/>
                <span>${invErr.getInvDateErr()}</span>
            </div>
            <div>
                <label>Customer</label><input type="text" name="customer" value="${param.customer}"/>
                <span>${invErr.getCustomerErr()}</span>
            </div>
            <div>
                <label>User ID</label><input type="text" name="userID" value="${param.userID}"/>
                <span>${invErr.getUserIDErr()}</span>
            </div>
            <div>
                <input type="submit" name="action" value="Update"/>
                <c:remove var="INV_ERROR" scope="session" />
                <button>
                    <c:url var="cancel" value="MainController">
                        <c:param name="action" value="Cancel"/>
                    </c:url>
                    <a href="${cancel}" target="_blank">Cancel</a>
                </button>
            </div>
        </form>
    </body>
</html>
