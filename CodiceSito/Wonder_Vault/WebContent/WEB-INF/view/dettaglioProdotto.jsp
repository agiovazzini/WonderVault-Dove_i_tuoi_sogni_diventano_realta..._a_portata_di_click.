<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:out value="${prodotto.titolo}" /> - WonderVault</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/product-detail.css?v=20261230">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/product-cards.css?v=20261230">
</head>
<body class="product-detail-page">
<c:set var="paginaAttiva" value="catalogo" scope="request" />

<c:url var="urlCatalogo" value="/catalogo" />
<c:url var="urlCategoria" value="/catalogo">
    <c:if test="${not empty prodotto.categoria}">
        <c:param name="categoria" value="${prodotto.categoria.nome}" />
    </c:if>
</c:url>
<c:url var="urlFranchise" value="/catalogo">
    <c:if test="${not empty prodotto.franchise}">
        <c:param name="franchise" value="${prodotto.franchise.nome}" />
    </c:if>
</c:url>

<div class="detail-sky">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="detail-main">

        <nav class="detail-breadcrumb" aria-label="Percorso di navigazione">
            <a href="${pageContext.request.contextPath}/home">Home</a>
            <span aria-hidden="true">&#10022;</span>
            <a href="${urlCatalogo}">Catalogo</a>
            <c:if test="${not empty prodotto.categoria}">
                <span aria-hidden="true">&#10022;</span>
                <a href="${urlCategoria}"><c:out value="${prodotto.categoria.nome}" /></a>
            </c:if>
            <span aria-hidden="true">&#10022;</span>
            <span class="detail-breadcrumb-current"><c:out value="${prodotto.titolo}" /></span>
        </nav>

        <article class="detail-card">

            <div class="detail-gallery">
                <div class="detail-art">
                    <img id="detail-main-image"
                         src="${pageContext.request.contextPath}/${prodotto.immaginePrincipaleUrl}"
                         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/default.png';"
                         alt="${prodotto.titolo}"
                         class="detail-img">
                    <c:if test="${not empty prodotto.categoria}">
                        <span class="catalogo-badge detail-badge"><c:out value="${prodotto.categoria.nome}" /></span>
                    </c:if>
                </div>

                <c:if test="${not empty prodotto.immagini && prodotto.immagini.size() > 1}">
                    <ul class="detail-thumbs" aria-label="Immagini del prodotto">
                        <c:forEach var="immagine" items="${prodotto.immagini}">
                            <li>
                                <button type="button"
                                        class="detail-thumb${immagine.principale ? ' active' : ''}"
                                        data-src="${pageContext.request.contextPath}/${immagine.url}"
                                        aria-label="Mostra immagine">
                                    <img src="${pageContext.request.contextPath}/${immagine.url}" alt="">
                                </button>
                            </li>
                        </c:forEach>
                    </ul>
                </c:if>
            </div>

            <div class="detail-info">
                <div class="detail-chips">
                    <c:if test="${not empty prodotto.categoria}">
                        <a href="${urlCategoria}" class="detail-chip detail-chip-cat">
                            <c:out value="${prodotto.categoria.nome}" />
                        </a>
                    </c:if>
                    <c:if test="${not empty prodotto.franchise}">
                        <a href="${urlFranchise}" class="detail-chip detail-chip-franchise">
                            <c:out value="${prodotto.franchise.nome}" />
                        </a>
                    </c:if>
                </div>

                <h1 class="detail-title"><c:out value="${prodotto.titolo}" /></h1>
                <p class="detail-sku">SKU <span><c:out value="${prodotto.sku}" /></span></p>
                <p class="detail-price">${prodotto.prezzo} &#8364;</p>

                <c:choose>
                    <c:when test="${not empty prodotto.descrizione}">
                        <p class="detail-description"><c:out value="${prodotto.descrizione}" /></p>
                    </c:when>
                    <c:otherwise>
                        <p class="detail-description">Un tesoro esclusivo del caveau WonderVault, pronto a rendere magica la tua collezione.</p>
                    </c:otherwise>
                </c:choose>

                <div class="detail-stock">
                    <c:choose>
                        <c:when test="${prodotto.quantitaDisponibile > 3}">
                            <span class="stock-dot stock-dot-ok" aria-hidden="true"></span>
                            <span>Disponibile in magazzino: <strong>${prodotto.quantitaDisponibile}</strong> pezzi</span>
                        </c:when>
                        <c:when test="${prodotto.quantitaDisponibile > 0}">
                            <span class="stock-dot stock-dot-low" aria-hidden="true"></span>
                            <span>Ultimi pezzi disponibili: <strong>${prodotto.quantitaDisponibile}</strong></span>
                        </c:when>
                        <c:otherwise>
                            <span class="stock-dot stock-dot-out" aria-hidden="true"></span>
                            <span>Esaurito &mdash; torna presto a trovarci</span>
                        </c:otherwise>
                    </c:choose>
                </div>

                <c:choose>
                    <c:when test="${prodotto.quantitaDisponibile > 0}">
                        <form action="${pageContext.request.contextPath}/AggiungiAlCarrello" method="POST" class="detail-add-form">
                            <input type="hidden" name="id" value="${prodotto.id}">
                            <label for="quantita" class="detail-qty-label">Quantit&agrave;</label>
                            <div class="detail-qty-box">
                                <input type="number"
                                       id="quantita"
                                       name="quantita"
                                       min="1"
                                       max="${prodotto.quantitaDisponibile}"
                                       value="1"
                                       class="detail-qty-input"
                                       required>
                                <button type="submit" class="detail-add-btn">
                                    <span aria-hidden="true">&#10022;</span> Aggiungi al carrello
                                </button>
                            </div>
                        </form>
                    </c:when>
                    <c:otherwise>
                        <div class="detail-add-form">
                            <button type="button" class="detail-add-btn" disabled>Esaurito</button>
                        </div>
                    </c:otherwise>
                </c:choose>

                <a href="${urlCatalogo}" class="detail-back-link">
                    <span aria-hidden="true">&#8592;</span> Torna al catalogo
                </a>

                <dl class="detail-meta">
                    <div>
                        <dt>Categoria</dt>
                        <dd>
                            <c:choose>
                                <c:when test="${not empty prodotto.categoria}"><c:out value="${prodotto.categoria.nome}" /></c:when>
                                <c:otherwise>&mdash;</c:otherwise>
                            </c:choose>
                        </dd>
                    </div>
                    <div>
                        <dt>Franchise</dt>
                        <dd>
                            <c:choose>
                                <c:when test="${not empty prodotto.franchise}"><c:out value="${prodotto.franchise.nome}" /></c:when>
                                <c:otherwise>&mdash;</c:otherwise>
                            </c:choose>
                        </dd>
                    </div>
                    <div>
                        <dt>Codice prodotto</dt>
                        <dd><c:out value="${prodotto.sku}" /></dd>
                    </div>
                    <div>
                        <dt>Disponibilit&agrave;</dt>
                        <dd>
                            <c:choose>
                                <c:when test="${prodotto.quantitaDisponibile > 0}">${prodotto.quantitaDisponibile} pezzi</c:when>
                                <c:otherwise>Esaurito</c:otherwise>
                            </c:choose>
                        </dd>
                    </div>
                </dl>
            </div>

        </article>

        <c:if test="${not empty prodottiCorrelati}">
            <section class="detail-related" aria-label="Prodotti correlati">
                <h2 class="detail-related-title">Potrebbe piacerti anche</h2>
                <div class="catalogo-grid">
                    <c:forEach var="prodotto" items="${prodottiCorrelati}">
                        <%@ include file="/WEB-INF/view/frammentoProdotto.jspf" %>
                    </c:forEach>
                </div>
            </section>
        </c:if>

    </main>

</div>

<jsp:include page="/WEB-INF/view/footer.jsp" />

<script src="${pageContext.request.contextPath}/scripts/dettaglioProdotto.js"></script>

</body>
</html>
