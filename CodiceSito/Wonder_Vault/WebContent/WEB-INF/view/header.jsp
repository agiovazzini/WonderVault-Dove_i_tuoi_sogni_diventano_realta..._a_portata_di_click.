<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<nav class="navbar" aria-label="Navigazione principale">
    <div class="nav-logo">
        <a href="${pageContext.request.contextPath}/home">
            <span class="logo-sparkle" aria-hidden="true">✦</span>WonderVault
        </a>
    </div>

    <button class="hamburger-menu" id="hamburger-btn" aria-label="Apri menu">
        <span></span>
        <span></span>
        <span></span>
    </button>

    <c:set var="paginaAttiva" value="${requestScope.paginaAttiva}" />
    <ul class="nav-links">
        <li><a href="${pageContext.request.contextPath}/home" class="${paginaAttiva eq 'home' ? 'active' : ''}">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/catalogo" class="${paginaAttiva eq 'catalogo' ? 'active' : ''}">Catalogo</a></li>
        <li class="nav-link-cart-text"><a href="${pageContext.request.contextPath}/carrello" class="${paginaAttiva eq 'carrello' ? 'active' : ''}">Carrello</a></li>
    </ul>

    <div class="search-container">
        <form action="${pageContext.request.contextPath}/CercaProdottiServlet" method="GET">
            <button type="submit" class="search-icon-btn" aria-label="Cerca">
                <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" aria-hidden="true" focusable="false">
                    <circle cx="11" cy="11" r="7"/>
                    <line x1="16.5" y1="16.5" x2="21" y2="21"/>
                </svg>
            </button>
            <input type="text" name="query" placeholder="Cerca un tesoro..." required>
        </form>
    </div>

    <div class="nav-actions">
        <a href="${pageContext.request.contextPath}/carrello" class="nav-cart-pill" aria-label="Vai al carrello">
<<<<<<< HEAD
            Carrello <span class="cart-dot">·</span> <span class="cart-count">${not empty sessionScope.carrello ? sessionScope.carrello.size : 0}</span>
        </a>

        <c:choose>
            <c:when test="${not empty sessionScope.utenteLoggato}">
                <span class="nav-welcome-user">Ciao, ${sessionScope.utenteLoggato.nome}!</span>
                <a href="${pageContext.request.contextPath}/area-personale" class="nav-account-btn">👤 Profilo</a>

                <c:if test="${sessionScope.ruolo eq 'AMMINISTRATORE' or sessionScope.ruoloString eq 'amministratore'}">
=======
            Carrello <span class="cart-dot">·</span> <span class="cart-count">${not empty sessionScope.carrello ? sessionScope.carrello.quantitaTotale : 0}</span>
        </a>

        <c:choose>
            <c:when test="${not empty sessionScope.utenteLoggato}">
                <span class="nav-welcome-user">Ciao, ${sessionScope.utenteLoggato.nome}!</span>
                <a href="${pageContext.request.contextPath}/area-personale" class="nav-account-btn">👤 Profilo</a>

                <c:if test="${sessionScope.ruolo eq 'admin' || sessionScope.ruolo eq 'ADMIN' || sessionScope.utenteLoggato.ruolo eq 'admin' || sessionScope.utenteLoggato.ruolo eq 'ADMIN'}">
>>>>>>> refs/remotes/origin/main
                    <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn-nav-admin">🛠️ Admin</a>
                </c:if>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login" class="nav-login-btn">Accedi</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>

<script src="${pageContext.request.contextPath}/scripts/navbar.js"></script>
