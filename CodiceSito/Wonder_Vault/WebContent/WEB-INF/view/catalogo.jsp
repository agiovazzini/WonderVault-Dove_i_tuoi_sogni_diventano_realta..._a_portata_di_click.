<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Catalogo Prodotti</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/catalog.css">
<<<<<<< HEAD
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/product-cards.css">
</head>
<body class="catalog-page">
<c:set var="paginaAttiva" value="catalogo" scope="request" />

<%-- ============================================================
     URL DEI FILTRI (mantengono gli altri filtri attivi)
     ============================================================ --%>
<c:url var="urlTutti" value="/catalogo">
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlAbbigliamento" value="/catalogo">
    <c:param name="categoria" value="abbigliamento"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlCollezionismo" value="/catalogo">
    <c:param name="categoria" value="collezionismo"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlAccessori" value="/catalogo">
    <c:param name="categoria" value="accessori"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlPeluche" value="/catalogo">
    <c:param name="categoria" value="peluche"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>

<c:url var="urlFranchiseTutte" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>

<c:url var="urlPrezzoDefault" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
</c:url>
<c:url var="urlPrezzoAsc" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:param name="prezzo" value="asc"/>
</c:url>
<c:url var="urlPrezzoDesc" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:param name="prezzo" value="desc"/>
</c:url>

<div class="catalog-sky">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="catalogo-main">

        <%-- ============================================================
             TITOLO + SCIA DELLA STELLA CADENTE
             ============================================================ --%>
        <header class="catalogo-hero">
            <div class="catalogo-trail" aria-hidden="true">
                <svg viewBox="0 0 460 190" xmlns="http://www.w3.org/2000/svg">
                    <defs>
                        <linearGradient id="trailGrad" x1="0" y1="1" x2="1" y2="0">
                            <stop offset="0%" stop-color="#ffe6a3" stop-opacity="0"/>
                            <stop offset="35%" stop-color="#ffe6a3" stop-opacity="0.45"/>
                            <stop offset="100%" stop-color="#ffe6a3" stop-opacity="1"/>
                        </linearGradient>
                        <linearGradient id="trailStar" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff6cf"/>
                            <stop offset="55%" stop-color="#f6c453"/>
                            <stop offset="100%" stop-color="#e09a2c"/>
                        </linearGradient>
                        <filter id="trailGlow" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="3.5" result="b"/>
                            <feMerge><feMergeNode in="b"/><feMergeNode in="SourceGraphic"/></feMerge>
                        </filter>
                        <path id="trailSpark" d="M0 -9 Q1.3 -1.3 9 0 Q1.3 1.3 0 9 Q-1.3 1.3 -9 0 Q-1.3 -1.3 0 -9 Z"/>
                    </defs>
                    <path d="M8 172 C 96 150, 150 118, 226 92 C 290 70, 340 52, 402 34" fill="none" stroke="url(#trailGrad)" stroke-width="2.6" stroke-linecap="round"/>
                    <path d="M60 162 C 140 138, 190 112, 258 86 C 312 66, 352 52, 402 34" fill="none" stroke="url(#trailGrad)" stroke-width="1.2" stroke-opacity="0.5"/>
                    <g filter="url(#trailGlow)">
                        <path d="M404 6 Q409 28 430 34 Q409 40 404 62 Q399 40 378 34 Q399 28 404 6 Z" fill="url(#trailStar)"/>
                        <use href="#trailSpark" transform="translate(330 54) scale(0.62)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(268 76) scale(0.5)" fill="#fff1b8"/>
                        <use href="#trailSpark" transform="translate(204 102) scale(0.72)" fill="#f6c453"/>
                        <use href="#trailSpark" transform="translate(148 122) scale(0.4)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(96 144) scale(0.55)" fill="#fff1b8"/>
                        <use href="#trailSpark" transform="translate(48 156) scale(0.35)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(246 68) scale(0.32)" fill="#ffffff" opacity="0.85"/>
                        <use href="#trailSpark" transform="translate(178 112) scale(0.3)" fill="#ffffff" opacity="0.8"/>
                    </g>
                    <g fill="#ffe6a3">
                        <circle cx="356" cy="42" r="1.8" opacity="0.9"/>
                        <circle cx="300" cy="62" r="1.5" opacity="0.75"/>
                        <circle cx="228" cy="86" r="1.6" opacity="0.8"/>
                        <circle cx="164" cy="108" r="1.4" opacity="0.7"/>
                        <circle cx="118" cy="128" r="1.5" opacity="0.65"/>
                        <circle cx="70" cy="148" r="1.2" opacity="0.6"/>
                    </g>
                </svg>
            </div>

            <h1 class="catalogo-titolo">Il catalogo dei tesori</h1>
            <p class="catalogo-sottotitolo">Scegli il tuo pezzo di magia</p>

            <span class="catalogo-sparkle sparkle-a" aria-hidden="true">✦</span>
            <span class="catalogo-sparkle sparkle-b" aria-hidden="true">✦</span>
            <span class="catalogo-sparkle sparkle-c" aria-hidden="true">✦</span>
        </header>

        <%-- ============================================================
             FILTRI: CATEGORIE + FRANCHISE + PREZZO
             ============================================================ --%>
        <section class="filtri-container" aria-label="Filtra i prodotti">
            <div class="bottoni-filtro">
                <a href="${urlTutti}" class="btn-filtro ${categoriaAttiva eq 'tutti' ? 'active' : ''}">Tutti</a>
                <a href="${urlAbbigliamento}" class="btn-filtro ${categoriaAttiva eq 'abbigliamento' ? 'active' : ''}">Abbigliamento</a>
                <a href="${urlCollezionismo}" class="btn-filtro ${categoriaAttiva eq 'collezionismo' ? 'active' : ''}">Collezionismo</a>
                <a href="${urlAccessori}" class="btn-filtro ${categoriaAttiva eq 'accessori' ? 'active' : ''}">Accessori</a>
                <a href="${urlPeluche}" class="btn-filtro ${categoriaAttiva eq 'peluche' ? 'active' : ''}">Peluche</a>

                <details class="filter-dropdown ${not empty franchiseAttiva ? 'attivo' : ''}" id="filtro-franchise">
                    <summary>
                        <c:choose>
                            <c:when test="${empty franchiseAttiva}">Franchise</c:when>
                            <c:otherwise>${franchiseAttiva}</c:otherwise>
                        </c:choose>
                        <span class="filter-caret" aria-hidden="true">▾</span>
                    </summary>
                    <div class="filter-menu">
                        <a href="${urlFranchiseTutte}" class="${empty franchiseAttiva ? 'selezionato' : ''}">Tutte le franchise</a>
                        <c:forEach var="fr" items="${franchigie}">
                            <c:url var="urlFranchise" value="/catalogo">
                                <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
                                <c:param name="franchise" value="${fr}"/>
                                <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
                            </c:url>
                            <a href="${urlFranchise}" class="${franchiseAttiva eq fr ? 'selezionato' : ''}">${fr}</a>
                        </c:forEach>
                    </div>
                </details>

                <details class="filter-dropdown ${not empty prezzoAttivo ? 'attivo' : ''}" id="filtro-prezzo">
                    <summary>
                        <c:choose>
                            <c:when test="${prezzoAttivo eq 'asc'}">Prezzo <span class="filter-arrow" aria-hidden="true">↑</span></c:when>
                            <c:when test="${prezzoAttivo eq 'desc'}">Prezzo <span class="filter-arrow" aria-hidden="true">↓</span></c:when>
                            <c:otherwise>Prezzo</c:otherwise>
                        </c:choose>
                        <span class="filter-caret" aria-hidden="true">▾</span>
                    </summary>
                    <div class="filter-menu">
                        <a href="${urlPrezzoDefault}" class="${empty prezzoAttivo ? 'selezionato' : ''}">Consigliato</a>
                        <a href="${urlPrezzoAsc}" class="${prezzoAttivo eq 'asc' ? 'selezionato' : ''}">Prezzo crescente</a>
                        <a href="${urlPrezzoDesc}" class="${prezzoAttivo eq 'desc' ? 'selezionato' : ''}">Prezzo decrescente</a>
                    </div>
                </details>
            </div>
        </section>

        <%-- ============================================================
             GRIGLIA PRODOTTI
             ============================================================ --%>
        <section class="griglia-catalogo-container" aria-label="Prodotti del catalogo">
            <div class="catalogo-grid">
                <c:choose>
                    <%-- SCENARIO A: nessun prodotto per i filtri selezionati --%>
                    <c:when test="${empty prodotti}">
                        <div class="catalogo-vuoto">
                            <span class="catalogo-vuoto-star" aria-hidden="true">✦</span>
                            <p class="no-prodotti">Nessun tesoro trovato con questi filtri.</p>
                            <a href="${pageContext.request.contextPath}/catalogo" class="catalogo-vuoto-btn">Mostra tutti i tesori</a>
                        </div>
                    </c:when>

                    <%-- SCENARIO B: prodotti trovati --%>
                    <c:otherwise>
                        <c:forEach var="prodotto" items="${prodotti}">
                            <%@ include file="/WEB-INF/view/frammentoProdotto.jspf" %>
=======
</head>
<body class="catalog-page">
<c:set var="paginaAttiva" value="catalogo" scope="request" />

<%-- ============================================================
     URL DEI FILTRI (mantengono gli altri filtri attivi)
     ============================================================ --%>
<c:url var="urlTutti" value="/catalogo">
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlAbbigliamento" value="/catalogo">
    <c:param name="categoria" value="abbigliamento"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlCollezionismo" value="/catalogo">
    <c:param name="categoria" value="collezionismo"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlAccessori" value="/catalogo">
    <c:param name="categoria" value="accessori"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>
<c:url var="urlPeluche" value="/catalogo">
    <c:param name="categoria" value="peluche"/>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>

<c:url var="urlFranchiseTutte" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
</c:url>

<c:url var="urlPrezzoDefault" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
</c:url>
<c:url var="urlPrezzoAsc" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:param name="prezzo" value="asc"/>
</c:url>
<c:url var="urlPrezzoDesc" value="/catalogo">
    <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
    <c:if test="${not empty franchiseAttiva}"><c:param name="franchise" value="${franchiseAttiva}"/></c:if>
    <c:param name="prezzo" value="desc"/>
</c:url>

<div class="catalog-sky">

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="catalogo-main">

        <%-- ============================================================
             TITOLO + SCIA DELLA STELLA CADENTE
             ============================================================ --%>
        <header class="catalogo-hero">
            <div class="catalogo-trail" aria-hidden="true">
                <svg viewBox="0 0 460 190" xmlns="http://www.w3.org/2000/svg">
                    <defs>
                        <linearGradient id="trailGrad" x1="0" y1="1" x2="1" y2="0">
                            <stop offset="0%" stop-color="#ffe6a3" stop-opacity="0"/>
                            <stop offset="35%" stop-color="#ffe6a3" stop-opacity="0.45"/>
                            <stop offset="100%" stop-color="#ffe6a3" stop-opacity="1"/>
                        </linearGradient>
                        <linearGradient id="trailStar" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff6cf"/>
                            <stop offset="55%" stop-color="#f6c453"/>
                            <stop offset="100%" stop-color="#e09a2c"/>
                        </linearGradient>
                        <filter id="trailGlow" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="3.5" result="b"/>
                            <feMerge><feMergeNode in="b"/><feMergeNode in="SourceGraphic"/></feMerge>
                        </filter>
                        <path id="trailSpark" d="M0 -9 Q1.3 -1.3 9 0 Q1.3 1.3 0 9 Q-1.3 1.3 -9 0 Q-1.3 -1.3 0 -9 Z"/>
                    </defs>
                    <path d="M8 172 C 96 150, 150 118, 226 92 C 290 70, 340 52, 402 34" fill="none" stroke="url(#trailGrad)" stroke-width="2.6" stroke-linecap="round"/>
                    <path d="M60 162 C 140 138, 190 112, 258 86 C 312 66, 352 52, 402 34" fill="none" stroke="url(#trailGrad)" stroke-width="1.2" stroke-opacity="0.5"/>
                    <g filter="url(#trailGlow)">
                        <path d="M404 6 Q409 28 430 34 Q409 40 404 62 Q399 40 378 34 Q399 28 404 6 Z" fill="url(#trailStar)"/>
                        <use href="#trailSpark" transform="translate(330 54) scale(0.62)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(268 76) scale(0.5)" fill="#fff1b8"/>
                        <use href="#trailSpark" transform="translate(204 102) scale(0.72)" fill="#f6c453"/>
                        <use href="#trailSpark" transform="translate(148 122) scale(0.4)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(96 144) scale(0.55)" fill="#fff1b8"/>
                        <use href="#trailSpark" transform="translate(48 156) scale(0.35)" fill="#ffe6a3"/>
                        <use href="#trailSpark" transform="translate(246 68) scale(0.32)" fill="#ffffff" opacity="0.85"/>
                        <use href="#trailSpark" transform="translate(178 112) scale(0.3)" fill="#ffffff" opacity="0.8"/>
                    </g>
                    <g fill="#ffe6a3">
                        <circle cx="356" cy="42" r="1.8" opacity="0.9"/>
                        <circle cx="300" cy="62" r="1.5" opacity="0.75"/>
                        <circle cx="228" cy="86" r="1.6" opacity="0.8"/>
                        <circle cx="164" cy="108" r="1.4" opacity="0.7"/>
                        <circle cx="118" cy="128" r="1.5" opacity="0.65"/>
                        <circle cx="70" cy="148" r="1.2" opacity="0.6"/>
                    </g>
                </svg>
            </div>

            <h1 class="catalogo-titolo">Il catalogo dei tesori</h1>
            <p class="catalogo-sottotitolo">Scegli il tuo pezzo di magia</p>

            <span class="catalogo-sparkle sparkle-a" aria-hidden="true">✦</span>
            <span class="catalogo-sparkle sparkle-b" aria-hidden="true">✦</span>
            <span class="catalogo-sparkle sparkle-c" aria-hidden="true">✦</span>
        </header>

        <%-- ============================================================
             FILTRI: CATEGORIE + FRANCHISE + PREZZO
             ============================================================ --%>
        <section class="filtri-container" aria-label="Filtra i prodotti">
            <div class="bottoni-filtro">
                <a href="${urlTutti}" class="btn-filtro ${categoriaAttiva eq 'tutti' ? 'active' : ''}">Tutti</a>
                <a href="${urlAbbigliamento}" class="btn-filtro ${categoriaAttiva eq 'abbigliamento' ? 'active' : ''}">Abbigliamento</a>
                <a href="${urlCollezionismo}" class="btn-filtro ${categoriaAttiva eq 'collezionismo' ? 'active' : ''}">Collezionismo</a>
                <a href="${urlAccessori}" class="btn-filtro ${categoriaAttiva eq 'accessori' ? 'active' : ''}">Accessori</a>
                <a href="${urlPeluche}" class="btn-filtro ${categoriaAttiva eq 'peluche' ? 'active' : ''}">Peluche</a>

                <details class="filter-dropdown ${not empty franchiseAttiva ? 'attivo' : ''}" id="filtro-franchise">
                    <summary>
                        <c:choose>
                            <c:when test="${empty franchiseAttiva}">Franchise</c:when>
                            <c:otherwise>${franchiseAttiva}</c:otherwise>
                        </c:choose>
                        <span class="filter-caret" aria-hidden="true">▾</span>
                    </summary>
                    <div class="filter-menu">
                        <a href="${urlFranchiseTutte}" class="${empty franchiseAttiva ? 'selezionato' : ''}">Tutte le franchise</a>
                        <c:forEach var="fr" items="${franchigie}">
                            <c:url var="urlFranchise" value="/catalogo">
                                <c:if test="${categoriaAttiva ne 'tutti'}"><c:param name="categoria" value="${categoriaAttiva}"/></c:if>
                                <c:param name="franchise" value="${fr}"/>
                                <c:if test="${not empty prezzoAttivo}"><c:param name="prezzo" value="${prezzoAttivo}"/></c:if>
                            </c:url>
                            <a href="${urlFranchise}" class="${franchiseAttiva eq fr ? 'selezionato' : ''}">${fr}</a>
                        </c:forEach>
                    </div>
                </details>

                <details class="filter-dropdown ${not empty prezzoAttivo ? 'attivo' : ''}" id="filtro-prezzo">
                    <summary>
                        <c:choose>
                            <c:when test="${prezzoAttivo eq 'asc'}">Prezzo <span class="filter-arrow" aria-hidden="true">↑</span></c:when>
                            <c:when test="${prezzoAttivo eq 'desc'}">Prezzo <span class="filter-arrow" aria-hidden="true">↓</span></c:when>
                            <c:otherwise>Prezzo</c:otherwise>
                        </c:choose>
                        <span class="filter-caret" aria-hidden="true">▾</span>
                    </summary>
                    <div class="filter-menu">
                        <a href="${urlPrezzoDefault}" class="${empty prezzoAttivo ? 'selezionato' : ''}">Consigliato</a>
                        <a href="${urlPrezzoAsc}" class="${prezzoAttivo eq 'asc' ? 'selezionato' : ''}">Prezzo crescente</a>
                        <a href="${urlPrezzoDesc}" class="${prezzoAttivo eq 'desc' ? 'selezionato' : ''}">Prezzo decrescente</a>
                    </div>
                </details>
            </div>
        </section>

        <%-- ============================================================
             GRIGLIA PRODOTTI
             ============================================================ --%>
        <section class="griglia-catalogo-container" aria-label="Prodotti del catalogo">
            <div class="catalogo-grid">
                <c:choose>
                    <%-- SCENARIO A: nessun prodotto per i filtri selezionati --%>
                    <c:when test="${empty prodotti}">
                        <div class="catalogo-vuoto">
                            <span class="catalogo-vuoto-star" aria-hidden="true">✦</span>
                            <p class="no-prodotti">Nessun tesoro trovato con questi filtri.</p>
                            <a href="${pageContext.request.contextPath}/catalogo" class="catalogo-vuoto-btn">Mostra tutti i tesori</a>
                        </div>
                    </c:when>

                    <%-- SCENARIO B: prodotti trovati --%>
                    <c:otherwise>
                        <c:forEach var="p" items="${prodotti}">
                            <article class="catalogo-card">
                                <div class="catalogo-card-art">
                                    <img src="${pageContext.request.contextPath}/${not empty p.immagineUrl ? p.immagineUrl : 'images/default.png'}"
                                         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/default.png';"
                                         alt="${p.nome}"
                                         class="img-catalogo"
                                         loading="lazy">

                                    <c:if test="${not empty p.badge}">
                                        <span class="catalogo-badge">${p.badge}</span>
                                    </c:if>
                                </div>

                                <p class="catalogo-categoria">${p.categoria}</p>
                                <h3>${p.nome}</h3>
                                <p class="price">${p.prezzoFormattato} €</p>

                                <%-- Form per l'aggiunta sicura in POST alla Servlet dedicata del carrello --%>
                                <form action="${pageContext.request.contextPath}/AggiungiAlCarrello" method="POST" class="catalogo-add-form">
                                    <input type="hidden" name="id" value="${p.id}">
                                    <button type="submit" class="catalogo-add-btn">
                                        <span aria-hidden="true">✦</span> Aggiungi
                                    </button>
                                </form>
                            </article>
>>>>>>> refs/remotes/origin/main
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </section>

    </main>

</div>

<jsp:include page="/WEB-INF/view/footer.jsp" />

<script src="${pageContext.request.contextPath}/scripts/catalogo.js"></script>

</body>
</html>
