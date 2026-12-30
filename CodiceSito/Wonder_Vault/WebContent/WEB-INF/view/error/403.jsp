<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Accesso negato - WonderVault</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css?v=20261230">
</head>
<body>
    <jsp:include page="/WEB-INF/view/header.jsp" />
    <main class="carrello-premium-container">
        <div class="vuoto-premium-box">
            <div class="vuoto-art">🚫</div>
            <h3>Accesso negato</h3>
            <p>Non hai i permessi per accedere a questa pagina.</p>
            <a href="${pageContext.request.contextPath}/home" class="btn-hero">Torna alla Home</a>
        </div>
    </main>
    <jsp:include page="/WEB-INF/view/footer.jsp" />
</body>
</html>
