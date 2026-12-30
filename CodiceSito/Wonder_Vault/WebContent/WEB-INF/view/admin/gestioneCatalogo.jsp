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
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css?v=20261230">
</head>
<body class="admin-body admin-catalogo">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="admin-layout-split">
        
        <div class="admin-form-panel">
            
            <c:if test="${not empty sessionScope.messaggioCarrello}">
                <div class="admin-alert-success">
                    ✔ ${sessionScope.messaggioCarrello}
                </div>
                <c:remove var="messaggioCarrello" scope="session" />
            </c:if>
            <c:if test="${not empty sessionScope.erroreCarrello}">
                <div class="admin-alert-error">
                    ✖ ${sessionScope.erroreCarrello}
                </div>
                <c:remove var="erroreCarrello" scope="session" />
            </c:if>

            <h3 class="admin-panel-title">
                <c:choose>
                    <c:when test="${not empty prodottoSelezionato}">✏️ Modifica Prodotto #${prodottoSelezionato.sku}</c:when>
                    <c:otherwise>➕ Aggiungi Nuovo Prodotto</c:otherwise>
                </c:choose>
            </h3>
            
            <form action="${pageContext.request.contextPath}/admin/catalogo" method="POST" enctype="multipart/form-data" class="admin-form">
                <input type="hidden" name="azione" value="${not empty prodottoSelezionato ? 'modifica' : 'crea'}">
                <input type="hidden" name="sku" value="${prodottoSelezionato.sku}">
                
                <label class="admin-form-label">SKU:</label>
                <input type="text" name="sku" value="${prodottoSelezionato.sku}" required class="admin-form-input" ${not empty prodottoSelezionato ? 'readonly' : ''}>
                
                <label class="admin-form-label">Titolo:</label>
                <input type="text" name="titolo" value="${prodottoSelezionato.titolo}" required class="admin-form-input">
                
                <label class="admin-form-label">Descrizione:</label>
                <textarea name="descrizione" rows="4" required class="admin-form-input">${prodottoSelezionato.descrizione}</textarea>
                
                <label class="admin-form-label">Prezzo (€):</label>
                <input type="number" step="0.01" name="prezzo" value="${prodottoSelezionato.prezzo}" required class="admin-form-input">
                
                <label class="admin-form-label">Categoria:</label>
                <select name="idCategoria" class="admin-form-input">
                    <c:forEach var="cat" items="${categorie}">
                        <option value="${cat.id}" ${prodottoSelezionato.categoria != null && prodottoSelezionato.categoria.id == cat.id ? 'selected' : ''}>${cat.nome}</option>
                    </c:forEach>
                </select>
                
                <label class="admin-form-label">Franchise:</label>
                <select name="idFranchise" class="admin-form-input">
                    <option value="">Nessuna</option>
                    <c:forEach var="fr" items="${franchise}">
                        <option value="${fr.id}" ${prodottoSelezionato.franchise != null && prodottoSelezionato.franchise.id == fr.id ? 'selected' : ''}>${fr.nome}</option>
                    </c:forEach>
                </select>
                
                <label class="admin-form-label">Quantità Iniziale Magazzino:</label>
                <input type="number" name="quantitaIniziale" value="${prodottoSelezionato.giacenza.quantitaDisp}" min="0" step="1" required class="admin-form-input">
                
                <label class="admin-form-label">URL Immagine Principale:</label>
                <input type="text" name="immagineUrl" value="${prodottoSelezionato.immaginePrincipaleUrl}" required class="admin-form-input">
                
                <button type="submit" class="btn-admin-submit">
                    Salva Prodotto
                </button>
                <c:if test="${not empty prodottoSelezionato}">
                    <a href="${pageContext.request.contextPath}/admin/catalogo" class="btn-admin-cancel">Annulla Modifica</a>
                </c:if>
            </form>
        </div>

        <div class="admin-table-panel">
            <h3 class="admin-panel-title">📦 Lista Prodotti in Catalogo</h3>
            
            <table class="admin-table">
                <thead>
                    <tr>
                        <th>SKU</th>
                        <th>Titolo</th>
                        <th>Categoria</th>
                        <th>Franchise</th>
                        <th class="text-right">Prezzo</th>
                        <th class="text-center">Giacenza</th>
                        <th class="text-center">Stato</th>
                        <th class="text-center">Azioni</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${prodotti}">
                        <tr>
                            <td class="text-bold">${p.sku}</td>
                            <td class="text-bold">${p.titolo}</td>
                            <td>${p.categoria.nome}</td>
                            <td>${p.franchise.nome}</td>
                            <td class="text-right">${p.prezzo} €</td>
                            <td class="text-center">${p.giacenza.quantitaDisp}</td>
                            <td class="text-center">
                                <span class="admin-status-badge ${p.attivo ? 'badge-success' : 'badge-danger'}">
                                    ${p.attivo ? 'Attivo' : 'Eliminato'}
                                </span>
                            </td>
                            <td class="text-center">
                                <c:if test="${p.attivo}">
                                    <a href="${pageContext.request.contextPath}/admin/catalogo?azione=disattiva&sku=${p.sku}" class="btn-admin-delete" onclick="return confirm('Eliminare questo prodotto?')">Elimina</a>
                                </c:if>
                                <c:if test="${not p.attivo}">
                                    <span class="admin-status-badge badge-warning">Già eliminato</span>
                                </c:if>
                                <a href="${pageContext.request.contextPath}/admin/catalogo?azione=modifica&sku=${p.sku}" class="btn-admin-edit">Modifica</a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty prodotti}">
                        <tr>
                            <td colspan="8" class="admin-table-empty">Nessun prodotto in catalogo.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
