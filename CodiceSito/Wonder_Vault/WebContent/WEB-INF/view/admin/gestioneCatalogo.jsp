<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Gestione Catalogo</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body class="admin-body admin-catalogo">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="admin-layout-split">
        
        <div class="admin-form-panel">
            
            <c:if test="${not empty sessionScope.messaggioSuccesso}">
                <div class="admin-alert-success">
                    ✔ ${sessionScope.messaggioSuccesso}
                </div>
                <%-- Pulizia del messaggio dalla sessione dopo averlo mostrato --%>
                <c:remove var="messaggioSuccesso" scope="session" />
            </c:if>

            <h3 class="admin-panel-title">
                <c:choose>
                    <c:when test="${not empty prodottoSelezionato}">✏️ Modifica Prodotto ID #${prodottoSelezionato.id}</c:when>
                    <c:otherwise>➕ Aggiungi Nuovo Prodotto</c:otherwise>
                </c:choose>
            </h3>
            
            <form action="${pageContext.request.contextPath}/admin/catalogo" method="POST" enctype="multipart/form-data" class="admin-form">
                <input type="hidden" name="id" value="${prodottoSelezionato.id}">
                
                <label class="admin-form-label">Nome Prodotto:</label>
                <input type="text" name="nome" value="${prodottoSelezionato.nome}" required class="admin-form-input">
                
                <label class="admin-form-label">Categoria:</label>
                <select name="categoria" class="admin-form-input">
                    <option value="Abbigliamento" ${prodottoSelezionato.categoria == 'Abbigliamento' ? 'selected' : ''}>Abbigliamento</option>
                    <option value="Collezionismo" ${prodottoSelezionato.categoria == 'Collezionismo' ? 'selected' : ''}>Collezionismo</option>
                    <option value="Accessori" ${prodottoSelezionato.categoria == 'Accessori' ? 'selected' : ''}>Accessori</option>
                    <option value="Peluche" ${prodottoSelezionato.categoria == 'Peluche' ? 'selected' : ''}>Peluche</option>
                </select>

                <label class="admin-form-label">Franchise:</label>
                <input type="text" name="franchise" list="franchise-list" value="${empty prodottoSelezionato.franchise ? 'Disney' : prodottoSelezionato.franchise}" required class="admin-form-input">
                <datalist id="franchise-list">
                    <option value="Disney"></option>
                    <option value="Marvel"></option>
                    <option value="Star Wars"></option>
                    <option value="Pixar"></option>
                </datalist>

                <label class="admin-form-label">Badge (facoltativo):</label>
                <input type="text" name="badge" value="${prodottoSelezionato.badge}" placeholder="es. Novità, Esclusiva, Edizione limitata" maxlength="50" class="admin-form-input">

                <label class="admin-form-label">Prezzo (€):</label>
                <input type="number" step="0.01" name="prezzo" value="${prodottoSelezionato.prezzo}" required class="admin-form-input">

                <label class="admin-form-label">Quantità Magazzino:</label>
<<<<<<< HEAD
                <input type="number" name="quantita" value="${prodottoSelezionato.quantitaMagazzino}" min="0" step="1" required class="admin-form-input">
=======
                <input type="number" name="quantita" value="${prodottoSelezionato.quantitaMagazzino}" required class="admin-form-input">
>>>>>>> refs/remotes/origin/main

                <label class="admin-form-label">Immagine del Prodotto:</label>
                <c:if test="${not empty prodottoSelezionato.immagineUrl}">
                    <span class="admin-form-hint">Immagine attuale: ${prodottoSelezionato.immagineUrl}</span>
                    <input type="hidden" name="vecchiaImmagine" value="${prodottoSelezionato.immagineUrl}">
                </c:if>
                <input type="file" name="immagine" accept="image/*" class="admin-form-input" ${empty prodottoSelezionato ? 'required' : ''}>

                <label class="admin-form-label">Descrizione:</label>
                <textarea name="descrizione" rows="4" required class="admin-form-input">${prodottoSelezionato.description}</textarea>

                <button type="submit" class="btn-admin-submit">
                    Salva Prodotto
                </button>
                <c:if test="${not empty prodottoSelezionato}">
                    <a href="${pageContext.request.contextPath}/admin/catalogo" class="btn-admin-cancel">Annulla Modifica</a>
                </c:if>
            </form>
        </div>

        <div class="admin-table-panel">
            <h3 class="admin-panel-title">📦 Lista Prodotti Disney in Catalogo</h3>
            
            <table class="admin-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Categoria</th>
                        <th>Franchise</th>
                        <th>Prezzo</th>
                        <th class="text-center">Qta</th>
                        <th class="text-center">Azioni</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="prod" items="${prodotti}">
                        <tr>
                            <td>#${prod.id}</td>
                            <td class="td-name">${prod.nome}</td>
                            <td class="td-muted">${prod.categoria}</td>
                            <td class="td-muted">${prod.franchise}</td>
                            <td class="td-price">${prod.prezzoFormattato} €</td>
                            <td class="text-center ${prod.quantitaMagazzino <= 2 ? 'qta-low' : 'qta-ok'}">
                                ${prod.quantitaMagazzino}
                            </td>
                            <td class="admin-table-actions">
                                <a href="${pageContext.request.contextPath}/admin/catalogo?idModifica=${prod.id}" class="btn-admin-edit">Modifica</a>
                                <a href="${pageContext.request.contextPath}/admin/catalogo?action=delete&id=${prod.id}" class="btn-admin-delete">Elimina</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>