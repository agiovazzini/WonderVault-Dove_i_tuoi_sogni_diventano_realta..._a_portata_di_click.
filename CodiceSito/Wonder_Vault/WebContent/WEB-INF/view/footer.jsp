<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<<<<<<< HEAD
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<footer>
    <div class="footer-container">
        <div class="footer-col">
            <h4>Contatti WonderVault</h4>
            <p>📧 info@wondervault.it</p>
            <p>📞 +39 0123 456789</p>
            <p>📍 Via della Magia, 7 - Disney World</p>
        </div>
        <div class="footer-col">
            <h4>Servizio Clienti</h4>
            <ul>
                <li><a href="#">Spedizioni e Consegne</a></li>
                <li><a href="#">Resi e Rimborsi</a></li>
                <li><a href="#">FAQ / Domande Frequenti</a></li>
            </ul>
        </div>
        <div class="footer-col">
            <h4>Note Legali</h4>
            <ul>
                <li><a href="#">Privacy Policy</a></li>
                <li><a href="#">Termini e Condizioni</a></li>
            </ul>
        </div>
    </div>
    
    <hr class="footer-divider">
    
    <div class="footer-bottom">
        <p>&copy; 2026 WonderVault S.r.l. - Tutti i diritti riservati</p>
        <div class="payment-badges">
            💳 Visa / Mastercard | 🅿️ PayPal | 🍏 Apple Pay
        </div>
    </div>
    
    <script src="${pageContext.request.contextPath}/scripts/mantieniScroll.js"></script>	
</footer>

<c:if test="${not empty sessionScope.erroreCarrello}">
    <div class="wv-flash wv-flash-error" role="alert">
        <span class="wv-flash-icon" aria-hidden="true">⚠</span>
        <span><c:out value="${sessionScope.erroreCarrello}" /></span>
    </div>
    <c:remove var="erroreCarrello" scope="session" />
</c:if>

<c:if test="${not empty sessionScope.messaggioCarrello}">
    <div class="wv-flash wv-flash-success" role="status">
        <span class="wv-flash-icon" aria-hidden="true">✦</span>
        <span><c:out value="${sessionScope.messaggioCarrello}" /></span>
    </div>
    <c:remove var="messaggioCarrello" scope="session" />
</c:if>
=======
<footer>
    <div class="footer-container">
        <div class="footer-col">
            <h4>Contatti WonderVault</h4>
            <p>📧 info@wondervault.it</p>
            <p>📞 +39 0123 456789</p>
            <p>📍 Via della Magia, 7 - Disney World</p>
        </div>
        <div class="footer-col">
            <h4>Servizio Clienti</h4>
            <ul>
                <li><a href="#">Spedizioni e Consegne</a></li>
                <li><a href="#">Resi e Rimborsi</a></li>
                <li><a href="#">FAQ / Domande Frequenti</a></li>
            </ul>
        </div>
        <div class="footer-col">
            <h4>Note Legali</h4>
            <ul>
                <li><a href="#">Privacy Policy</a></li>
                <li><a href="#">Termini e Condizioni</a></li>
            </ul>
        </div>
    </div>
    
    <hr class="footer-divider">
    
    <div class="footer-bottom">
        <p>&copy; 2026 WonderVault S.r.l. - Tutti i diritti riservati</p>
        <div class="payment-badges">
            💳 Visa / Mastercard | 🅿️ PayPal | 🍏 Apple Pay
        </div>
    </div>
    
    <script src="${pageContext.request.contextPath}/scripts/mantieniScroll.js"></script>	
</footer>
>>>>>>> refs/remotes/origin/main
