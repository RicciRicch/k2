<%-- 
    Document   : obrisi
    Created on : Jun 12, 2026, 11:09:55 AM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Potvrda Brisanja Page</title>
    </head>
    <body>
        <h1>Potvrda brisanja troska</h1>

        <p>Da li želite da obrišete sledeći trošak?</p>

        <table border="1" cellpadding="5">
            <tr>
                <th>Naziv</th>
                <td>${requestScope.trosak.naziv}</td>
            </tr>
            <tr>
                <th>Iznos</th>
                <td>${requestScope.trosak.iznos} RSD</td>
            </tr>
            <tr>
                <th>Status</th>
                <td>${requestScope.trosak.status}</td>
            </tr>
        </table>

        <br>

        <%-- DA → POST na obrisi → stvarno obrisi --%>
        <form method="post" action="${pageContext.request.contextPath}/troskovi/obrisi">
            <input type="hidden" name="id" value="${requestScope.trosak.id}">
            <button type="submit">Da, obriši trošak</button>
        </form>

        <br>

        <%-- NE → link nazad na listu → odustani --%>
        <a href="${pageContext.request.contextPath}/troskovi">Ne, odustani</a>
    </body>
</html>
