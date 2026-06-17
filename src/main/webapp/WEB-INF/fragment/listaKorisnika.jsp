<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<hr>
<h2>Korisnici sistema</h2>
<table border="1" cellpadding="5">
    <thead>
        <tr>
            <th>Korisnik</th>
            <th>Status</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="k" items="${applicationScope.allowedUsers}">
            <tr>
                <td>${k.username}</td>
                <td>
                    <c:choose>
                        <c:when test="${applicationScope.onlineUsers.contains(k.username)}">
                            <span style="color:green">online</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color:red">offline</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
