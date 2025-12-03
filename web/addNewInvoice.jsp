<%-- 
    Document   : addNewInvoice
    Created on : Jun 19, 2025, 6:36:11 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add New Invoice</title>
        <style>
            .box{
                width: 650px;
                height: 40px;
            }

            .box label{
                width: 120px;
                display: inline-block;
            }

            .lebutton{
                margin-left: 150px;
            }

            .box span{
                color: #ff3333;
            }
        </style>
    </head>
    <body>
        <form action="MainController">
            <h2>Add New invoice information</h2>
            <c:set var="invErr" value="${sessionScope.INV_ERROR}" />
            <div class="box">
                <label>Invoice ID</label><input type="text" name="invID" required="true"/>
                <span>${invErr.getInvIdErr()}</span>
            </div>
            <div class="box">
                <label>Invoice Date</label><input type="text" name="invDate" required="true"/>
                <span>${invErr.getInvDateErr()}</span>
            </div>
            <div class="box">
                <label>Customer:</label><input type="text" name="customer" required="true"/>
                <span>${invErr.getCustomerErr()}</span>
            </div>

            <div class="box lebutton">
                <input type="submit" name="action" value="Save">
                <button>
                    <c:url var="cancel" value="MainController">
                        <c:param name="action" value="Cancel"/>
                    </c:url>
                    <a href="${cancel}" target="_blank">Cancel</a>
                </button>
            </div>

            <c:remove var="INV_ERROR" scope="session" />
        </form>
    </body>
</html>
