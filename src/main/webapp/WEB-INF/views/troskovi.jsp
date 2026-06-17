<%-- 
    Document   : troskovi
    Created on : Jun 12, 2026, 10:58:39 AM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Troskovi Page</title>
    </head>
    <body>
        <h1>Moji troskovi:</h1>
        <p>Prijavljeni korisnik:
            <strong>${sessionScope.korisnik}</strong> | 
            <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
        </p>

        <hr>
        <h2>Dodaj novi trosak</h2>
        <form method="post" action="${pageContext.request.contextPath}/troskovi">
            <label>Naziv:
                <input type="text" name="naziv" required>
            </label>
            <br><br>
            <label>Iznos:
                <input type="number" step="0.01" name="iznos" required>
            </label>
            <br><br>
            <button type="submit">Dodaj</button>
        </form>

        <hr>
        <h2>Ukupno realizovano: ${ukupnoRealizovano} RSD</h2>

        <h2>Lista troskova</h2>
        <table border="1" cellpadding="5" cellspacing="0">
            <thead>
                <tr>
                    <th>Naziv</th>
                    <th>Iznos</th>
                    <th>Status</th>
                    <th>Akcije</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="t" items="${requestScope.troskovi}">
                    <tr>
                        <td>${t.naziv}</td>
                        <td>${t.iznos} RSD</td>
                        <td>
                            <c:choose>
                                <c:when test="${t.planiran}">
                                    <span style="color:orange">Planiran</span>
                                </c:when>
                                <c:otherwise>
                                    <span style="color:green">Realizovan</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <%-- promena statusa --%>
                            <form method="post" 
                                  action="${pageContext.request.contextPath}/troskovi/status" 
                                  style="display:inline">
                                <input type="hidden" name="id" value="${t.id}">
                                <button type="submit">
                                    <c:choose>
                                        <c:when test="${t.planiran}">Realizuj</c:when>
                                        <c:otherwise>Vrati na planirano</c:otherwise>
                                    </c:choose>
                                </button>
                            </form>

                            <%-- brisanje --%>
                            <a href="${pageContext.request.contextPath}/troskovi/obrisi?id=${t.id}">
                                Obriši
                            </a>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty troskovi}">
                    <tr>
                        <td colspan="4">Nemate nijedan trošak.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        
        <jsp:include page="../fragment/listaKorisnika.jsp" flush="true"></jsp:include>
    </body>
</html>
