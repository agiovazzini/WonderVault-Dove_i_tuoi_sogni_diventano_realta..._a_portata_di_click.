<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Monitoraggio Ordini</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css?v=20261230">
</head>
<body class="admin-body admin-ordini">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="admin-container">
        <h2 class="admin-title">📜 Ordini da Evadere</h2>
        
        <form action="${pageContext.request.contextPath}/admin/ordini" method="POST" class="admin-filter-form">
            <input type="hidden" name="azione" value="spedisci">
            <div>
                <label class="admin-filter-label">Numero Ordine:</label>
                <input type="number" name="numero" placeholder="Es: 1001" class="admin-filter-input input-small">
            </div>
            <div>
                <label class="admin-filter-label">Tracking Number:</label>
                <input type="text" name="tracking" placeholder="Es: IT1234567890" class="admin-filter-input">
            </div>
            <button type="submit" class="btn-admin-filter">Segna come Spedito</button>
            <a href="${pageContext.request.contextPath}/admin/ordini" class="admin-filter-reset">Resetta</a>
        </form>

        <div class="admin-table-panel">
            <table class="admin-table">
                <thead>
                    <tr>
                        <th>Num Ordine</th>
                        <th>Data</th>
                        <th>Cliente (ID)</th>
                        <th>Indirizzo Consegna</th>
                        <th class="text-right">Totale</th>
                        <th class="text-center">Stato</th>
                        <th class="text-center">Azioni</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="ord" items="${ordiniDaEvadere}">
                        <tr>
                            <td class="text-bold">#${ord.numero}</td>
                            <td>${ord.dataOrdineFormatted}</td>
                            <td class="text-muted">${ord.idUtente}</td>
                            <td class="text-small">${ord.spedizione.indirizzo}</td>
                            <td class="text-right text-bold"><fmt:formatNumber value="${ord.totale}" pattern="#,##0.00" /> €</td>
                            <td class="text-center">
                                <span class="admin-status-badge badge-warning">${ord.stato}</span>
                            </td>
                            <td class="text-center">
                                <form action="${pageContext.request.contextPath}/admin/ordini" method="POST" style="display:inline;">
                                    <input type="hidden" name="azione" value="spedisci">
                                    <input type="hidden" name="numero" value="${ord.numero}">
                                    <input type="text" name="tracking" placeholder="Tracking" class="admin-filter-input input-small" required>
                                    <button type="submit" class="btn-admin-edit">Spedisci</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty ordiniDaEvadere}">
                        <tr>
                            <td colspan="7" class="admin-table-empty">Nessun ordine da evadere.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
