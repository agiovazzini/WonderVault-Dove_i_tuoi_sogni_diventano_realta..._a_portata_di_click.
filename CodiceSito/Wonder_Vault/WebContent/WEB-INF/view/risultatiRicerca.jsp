<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Risultati Ricerca</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/product-cards.css?v=20261230">
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="section-home">
        <h2 class="section-title">Risultati per: "<c:out value="${queryRicerca}" />"</h2>

        <c:choose>
            <%-- Scenario A: Nessun elemento trovato nel DB --%>
            <c:when test="${empty risultatiRicerca}">
                <div class="ricerca-vuota-box">
                    <p class="ricerca-vuota-messaggio">
                        Spiacenti, nessun prodotto Disney corrisponde ai criteri cercati.
                    </p>
                    <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero">Esplora l'intero Catalogo</a>
                </div>
            </c:when>

            <%-- Scenario B: Ci sono dei prodotti da mostrare --%>
            <c:otherwise>
                <div class="catalogo-grid">
                    <c:forEach var="prodotto" items="${risultatiRicerca}">
                        <%@ include file="/WEB-INF/view/frammentoProdotto.jspf" %>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
