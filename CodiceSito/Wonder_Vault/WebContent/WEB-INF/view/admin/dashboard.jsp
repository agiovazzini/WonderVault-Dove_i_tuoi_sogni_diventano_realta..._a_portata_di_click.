<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Pannello Admin</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css?v=20261230">
</head>
<body class="admin-body">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="admin-container">
        <h1 class="admin-title">Pannello di Controllo Amministratore</h1>
        <p class="admin-subtitle">Benvenuto nel back-office di WonderVault. Scegli una delle sezioni per gestire l'e-commerce:</p>

        <div class="admin-dashboard-grid">
            
            <div class="admin-card">
                <h3 class="admin-card-title">📦 Gestione Catalogo</h3>
                <p class="admin-card-text">Inserisci nuovi prodotti, modifica i dettagli degli articoli esistenti o eliminali.</p>
                <a href="${pageContext.request.contextPath}/admin/catalogo" class="btn-admin-action">Gestisci Prodotti</a>
            </div>

            <div class="admin-card">
                <h3 class="admin-card-title">📜 Monitoraggio Ordini</h3>
                <p class="admin-card-text">Visualizza l'elenco degli ordini in lavorazione e spediscili con tracking number.</p>
                <a href="${pageContext.request.contextPath}/admin/ordini" class="btn-admin-action">Vedi Ordini</a>
            </div>

        </div>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
