<%-- 
    Document   : potvrda
    Created on : Jun 12, 2026, 11:07:21 AM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Potvrda Page</title>
    </head>
    <body>
        <h1>Potvrda dodavanja troska</h1>

        <p>Da li želite da dodate sledeći trošak?</p>

        <table border="1" cellpadding="5">
            <tr>
                <th>Naziv</th>
                <td>${requestScope.naziv}</td>
            </tr>
            <tr>
                <th>Iznos</th>
                <td>${requestScope.iznos} RSD</td>
            </tr>
            <tr>
                <th>Status</th>
                <td>Planiran</td>
            </tr>
        </table>

        <br>

        <%-- DA → POST na potvrda → stvarno dodaj --%>
        <form method="post" action="${pageContext.request.contextPath}/troskovi/potvrda">
            <button type="submit">Da, dodaj trošak</button>
        </form>

        <br>

        <%-- NE → link nazad na listu → odustani --%>
        <a href="${pageContext.request.contextPath}/troskovi">Ne, odustani</a>
    </body>
</html>
