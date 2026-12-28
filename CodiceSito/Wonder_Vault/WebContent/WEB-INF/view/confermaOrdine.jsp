<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<<<<<<< HEAD
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Ordine Confermato</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="carrello-premium-container">
        <div class="vuoto-premium-box conferma-ordine-box">
            <div class="vuoto-art ordine-successo-icon">✨</div>
            <h3>Acquisto Completato!</h3>
            <p>${messaggioSuccesso}</p>
            <c:if test="${not empty ordine}">
                <p class="conferma-ordine-sottotesto">Numero ordine: <strong>#${ordine.numero}</strong> | Totale: <strong><fmt:formatNumber value="${ordine.totale}" pattern="#,##0.00" /> €</strong> | Stato: <strong>${ordine.stato}</strong></p>
                <p class="conferma-ordine-sottotesto">Pagamento: ${ordine.pagamento.idTransazione} (${ordine.pagamento.metodo})</p>
                <c:if test="${not empty ordine.spedizione.trackingNumber}">
                    <p class="conferma-ordine-sottotesto">Tracking: ${ordine.spedizione.trackingNumber}</p>
                </c:if>
            </c:if>
            <p class="conferma-ordine-sottotesto">Riceverai a breve un'email con i dettagli per tracciare la spedizione.</p>
            <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero btn-conferma-shopping">Continua lo Shopping</a>
        </div>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
=======
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Ordine Confermato</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="carrello-premium-container">
        <div class="vuoto-premium-box conferma-ordine-box">
            <div class="vuoto-art ordine-successo-icon">✨</div>
            <h3>Acquisto Completato!</h3>
            <p>${messaggioSuccesso}</p>
            <p class="conferma-ordine-sottotesto">Riceverai a breve un'email con i dettagli per tracciare la spedizione del tuo prodotto Disney.</p>
            <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero btn-conferma-shopping">Continua lo Shopping</a>
        </div>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
>>>>>>> refs/remotes/origin/main
