<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Spedizione e Pagamento</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="carrello-premium-container checkout-main-box">
<<<<<<< HEAD
        <h2 class="titolo-premium checkout-titolo">Dettagli di Spedizione e Pagamento</h2>

        <c:if test="${not empty erroreCheckout}">
            <p class="checkout-errore-messaggio">${erroreCheckout}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/checkout" method="POST" class="checkout-form">
            
            <!-- Indirizzo di spedizione (dalla rubrica del cliente) -->
            <div class="checkout-form-group">
                <label class="checkout-label">Indirizzo di Spedizione</label>
                <select name="idIndirizzo" class="checkout-input checkout-select">
                    <c:forEach var="ind" items="${indirizzi}">
                        <option value="${ind.id}">${ind.destinatario}, ${ind.via} ${ind.civico}, ${ind.cap} ${ind.citta} ${ind.provincia} - ${ind.nazione}</option>
                    </c:forEach>
                    <option value="">Altro indirizzo (inserisci sotto)</option>
                </select>
            </div>

            <div class="checkout-grid-row" id="indirizzoManuale" style="display:none;">
                <div class="checkout-form-group">
                    <label class="checkout-label">Destinatario</label>
                    <input type="text" name="destinatario" placeholder="Mario Rossi" class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Via</label>
                    <input type="text" name="via" placeholder="Via Roma" class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Civico</label>
                    <input type="text" name="civico" placeholder="10" class="checkout-input">
                </div>
            </div>
            <div class="checkout-grid-row" id="indirizzoManuale2" style="display:none;">
                <div class="checkout-form-group">
                    <label class="checkout-label">CAP</label>
                    <input type="text" name="cap" placeholder="84084" pattern="[0-9]{5}" class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Città</label>
                    <input type="text" name="citta" placeholder="Fisciano" class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Provincia</label>
                    <input type="text" name="provincia" placeholder="SA" maxlength="2" class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Nazione</label>
                    <input type="text" name="nazione" placeholder="Italia" class="checkout-input">
                </div>
            </div>

            <hr class="divider-elegante checkout-divider">

            <div class="checkout-form-group checkout-select-space">
                <label class="checkout-label">Metodo di Pagamento</label>
                <select name="metodoPagamento" required class="checkout-input checkout-select">
                    <option value="CARTA_DI_CREDITO">Carta di Credito</option>
                    <option value="CARTA_PREPAGATA">Carta Prepagata</option>
                </select>
            </div>

            <div class="checkout-form-group">
                <label class="checkout-label">Numero Carta (16 cifre)</label>
                <input type="text" name="numeroCarta" placeholder="4111111111111111" maxlength="16" class="checkout-input" required>
            </div>
            <div class="checkout-grid-row">
                <div class="checkout-form-group">
                    <label class="checkout-label">Intestatario</label>
                    <input type="text" name="intestatario" placeholder="Mario Rossi" class="checkout-input" required>
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">Scadenza MM/AA</label>
                    <input type="text" name="scadenza" placeholder="12/29" maxlength="5" class="checkout-input" required>
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">CVV</label>
                    <input type="text" name="cvv" placeholder="123" maxlength="3" class="checkout-input" required>
                </div>
            </div>

            <hr class="divider-elegante checkout-divider">

            <div class="checkout-form-group">
                <label class="checkout-label">Riepilogo</label>
                <p style="margin:0;">Subtotale: <strong><fmt:formatNumber value="${subtotale}" pattern="#,##0.00" /> €</strong></p>
                <p style="margin:0;">Spedizione: <strong><fmt:formatNumber value="${spedizione}" pattern="#,##0.00" /> €</strong></p>
                <p style="margin:0;"><strong>Totale: <fmt:formatNumber value="${totale}" pattern="#,##0.00" /> €</strong></p>
            </div>

            <button type="submit" class="btn-procedi-checkout-bello btn-checkout-submit">
                Conferma e Invia Ordine
            </button>
        </form>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
=======
        <h2 class="titolo-premium checkout-titolo">Dettagli di Spedizione</h2>
        
        <c:if test="${not empty erroreCheckout}">
            <p class="checkout-errore-messaggio">${erroreCheckout}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/checkout" method="POST" class="checkout-form">
            
            <div class="checkout-form-group">
                <label class="checkout-label">Indirizzo di Spedizione</label>
                <input type="text" name="indirizzo" placeholder="Via/Piazza e Numero Civico" required class="checkout-input">
            </div>

            <div class="checkout-grid-row">
                <div class="checkout-form-group">
                    <label class="checkout-label">Città</label>
                    <input type="text" name="citta" placeholder="Milano, Roma..." required class="checkout-input">
                </div>
                <div class="checkout-form-group">
                    <label class="checkout-label">CAP</label>
                    <input type="text" name="cap" placeholder="20100" pattern="[0-9]{5}" required class="checkout-input">
                </div>
            </div>

            <div class="checkout-form-group checkout-select-space">
                <label class="checkout-label">Metodo di Pagamento</label>
                <select name="metodoPagamento" required class="checkout-input checkout-select">
                    <option value="Carta di Credito / Debito">Carta di Credito / Debito</option>
                    <option value="PayPal">PayPal</option>
                    <option value="Bonifico Bancario">Bonifico Bancario anticipato</option>
                    <option value="Contrassegno">Alla Consegna (+5,00 €)</option>
                </select>
            </div>

            <hr class="divider-elegante checkout-divider">

            <button type="submit" class="btn-procedi-checkout-bello btn-checkout-submit">
                Conferma e Invia Ordine
            </button>
        </form>
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
>>>>>>> refs/remotes/origin/main
