<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Il tuo Carrello</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body>
    <c:set var="paginaAttiva" value="carrello" scope="request" />

    <jsp:include page="/WEB-INF/view/header.jsp" />

    <main class="carrello-premium-container">
        
        <c:choose>
            <%-- SCENARIO A: Il carrello è vuoto o non ci sono elementi --%>
<<<<<<< HEAD
            <c:when test="${empty sessionScope.carrello || sessionScope.carrello.size == 0}">
                <div class="vuoto-premium-box">
                    <div class="vuoto-art">🛒</div>
                    <h3>Il tuo carrello è vuoto.</h3>
                    <p>Sembra che tu non abbia ancora scelto il tuo prossimo tesoro Disney.</p>
                    <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero">Torna al Catalogo</a>
                </div>
            </c:when>

            <%-- SCENARIO B: Ci sono prodotti nel carrello --%>
            <c:otherwise>
                <div class="carrello-header-flex">
                    <h2 class="titolo-premium">Il tuo Ordine</h2>
                    <span class="conteggio-articoli">(${sessionScope.carrello.size} articoli)</span>
                </div>
                
                <div class="layout-split-moderno">
                    
                    <div class="elenco-prodotti-moderno">
                        <c:forEach var="item" items="${sessionScope.carrello.righeList}">
                            <div class="cart-item-card-horizontal">
                                
                                <div class="item-img-container">
                                    <img src="${pageContext.request.contextPath}/${not empty item.prodotto.immaginePrincipaleUrl ? item.prodotto.immaginePrincipaleUrl : 'images/default.png'}" 
                                         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/default.png';" 
                                         alt="${item.prodotto.titolo}" 
                                         class="img-carrello-dinamica">
                                </div>

                                <div class="item-dettagli">
                                    <div class="dettagli-sopra">
                                        <c:if test="${not empty item.prodotto.categoria}">
                                            <small class="item-categoria">${item.prodotto.categoria.nome}</small>
                                        </c:if>
                                        <h4>${item.prodotto.titolo}</h4>
                                    </div>
                                    <div class="dettagli-sotto">
                                        <a href="${pageContext.request.contextPath}/RimuoviDalCarrello?id=${item.prodotto.id}" class="btn-icon-rimuovi">✕ Rimuovi</a>
                                    </div>
                                </div>

                                <div class="item-prezzi-quantita">
                                    <div class="item-quantita-display quantita-flex">
                                        <label class="quantita-label">Qta:</label>
                                        
                                        <a href="${pageContext.request.contextPath}/AggiornaQuantita?id=${item.prodotto.id}&quantita=${item.quantita - 1}" 
                                           class="btn-quantita-modifica" aria-label="Diminuisci quantità">-</a>
                                        
                                        <span class="quantita-valore">${item.quantita}</span>
                                        
                                        <c:choose>
                                            <c:when test="${item.quantita < item.prodotto.quantitaDisponibile}">
                                                <a href="${pageContext.request.contextPath}/AggiornaQuantita?id=${item.prodotto.id}&quantita=${item.quantita + 1}" 
                                                   class="btn-quantita-modifica" aria-label="Aumenta quantità">+</a>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="btn-quantita-modifica btn-quantita-disabled" aria-disabled="true" title="Quantità massima disponibile raggiunta">+</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                    <small class="item-disponibilita">
                                        Disponibile: ${item.prodotto.quantitaDisponibile}
                                    </small>
                                    
                                    <div class="subtotale-box">
                                        <small class="subtotale-label">subtotale:</small>
                                        <span class="prezzo-finale"><fmt:formatNumber value="${item.importo}" pattern="#,##0.00" /> €</span>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <aside class="sidebar-riepilogo-moderna">
                        <div class="riepilogo-card-premium">
                            <h3>Riepilogo</h3>
                            
                            <c:set var="totaleEuro" value="0" />
                            <c:forEach var="item" items="${sessionScope.carrello.righeList}">
                                <c:set var="totaleEuro" value="${totaleEuro + item.importo}" />
                            </c:forEach>
                            
                            <div class="riga-info">
                                <span>Spedizione stimata</span>
                                <span class="spedizione-gratis">${spedizione} €</span>
                            </div>
                            
                            <hr class="divider-elegante">
                            
                            <div class="riga-totale-premium">
                                <span>Totale Finale</span>
                                <span class="prezzo-totale-bello"><fmt:formatNumber value="${totale}" pattern="#,##0.00" /> €</span>
                            </div>
                            
                            <form action="${pageContext.request.contextPath}/ApplicaCodiceSconto" method="POST" class="codice-sconto-form" style="margin-top:1rem;display:flex;gap:0.5rem;">
                                <input type="text" name="codice" placeholder="Codice sconto" class="checkout-input" style="width:140px;" />
                                <button type="submit" class="btn-procedi-checkout-bello" style="padding:0.4rem 0.9rem;">Applica</button>
                            </form>
                            <c:choose>
                                <c:when test="${not empty sessionScope.utenteLoggato}">
                                    <a href="${pageContext.request.contextPath}/checkout" class="btn-procedi-checkout-bello">Procedi all'Acquisto</a>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/login" class="btn-procedi-checkout-bello">Accedi per Acquistare</a>
                                </c:otherwise>
                            </c:choose>
                            
                            <a href="${pageContext.request.contextPath}/SvuotaCarrello" class="btn-svuota-premium">
                                🗑️ Svuota Carrello
                            </a>
                        </div>
                    </aside>
                    
                </div>
            </c:otherwise>
        </c:choose>
        
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
=======
            <c:when test="${empty sessionScope.carrello || empty sessionScope.carrello.items}">
                <div class="vuoto-premium-box">
                    <div class="vuoto-art">🛒</div>
                    <h3>Il tuo carrello è vuoto.</h3>
                    <p>Sembra che tu non abbia ancora scelto il tuo prossimo tesoro Disney.</p>
                    <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero">Torna al Catalogo</a>
                </div>
            </c:when>

            <%-- SCENARIO B: Ci sono prodotti nel carrello --%>
            <c:otherwise>
                <div class="carrello-header-flex">
                    <h2 class="titolo-premium">Il tuo Ordine</h2>
                    <span class="conteggio-articoli">(${sessionScope.carrello.quantitaTotale} articoli)</span>
                </div>
                
                <div class="layout-split-moderno">
                    
                    <div class="elenco-prodotti-moderno">
                        <c:forEach var="item" items="${sessionScope.carrello.items}">
                   			<div class="cart-item-card-horizontal">
                                
                                <div class="item-img-container">
								    <img src="${pageContext.request.contextPath}/${not empty item.prodotto.immagineUrl ? item.prodotto.immagineUrl : 'images/default.png'}" 
								         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/default.png';" 
								         alt="${item.prodotto.nome}" 
								         class="img-carrello-dinamica">
								</div>

                                <div class="item-dettagli">
                                    <div class="dettagli-sopra">
                                        <small class="item-categoria">${item.prodotto.categoria}</small>
                                        <h4>${item.prodotto.nome}</h4>
                                    </div>
                                    <div class="dettagli-sotto">
                                        <a href="${pageContext.request.contextPath}/RimuoviDalCarrello?id=${item.prodotto.id}" class="btn-icon-rimuovi">✕ Rimuovi</a>
                                    </div>
                                </div>

                                <div class="item-prezzi-quantita">
                                    <div class="item-quantita-display quantita-flex">
                                        <label class="quantita-label">Qta:</label>
                                        
                                        <a href="${pageContext.request.contextPath}/AggiornaQuantita?id=${item.prodotto.id}&quantita=${item.quantita - 1}" 
                                           class="btn-quantita-modifica">-</a>
                                        
                                        <span class="quantita-valore">${item.quantita}</span>
                                        
                                        <a href="${pageContext.request.contextPath}/AggiornaQuantita?id=${item.prodotto.id}&quantita=${item.quantita + 1}" 
                                           class="btn-quantita-modifica">+</a>
                                    </div>
                                    
                                    <div class="subtotale-box">
                                        <small class="subtotale-label">subtotale:</small>
                                        <span class="prezzo-finale">
                                            <fmt:formatNumber value="${item.prodotto.prezzo * item.quantita}" pattern="#,##0.00" /> €
                                        </span>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <aside class="sidebar-riepilogo-moderna">
                        <div class="riepilogo-card-premium">
                            <h3>Riepilogo</h3>
                            
                            <c:set var="totaleEuro" value="0" />
                            <c:forEach var="item" items="${sessionScope.carrello.items}">
                                <c:set var="totaleEuro" value="${totaleEuro + (item.prodotto.prezzo * item.quantita)}" />
                            </c:forEach>
                            
                            <div class="riga-info">
                                <span>Spedizione stimata</span>
                                <span class="spedizione-gratis">Gratuita</span>
                            </div>
                            
                            <hr class="divider-elegante">
                            
                            <div class="riga-totale-premium">
                                <span>Totale Finale</span>
                                <span class="prezzo-totale-bello"><fmt:formatNumber value="${totaleEuro}" pattern="#,##0.00" /> €</span>
                            </div>
                            
                            <a href="${pageContext.request.contextPath}/checkout" class="btn-procedi-checkout-bello">Procedi all'Acquisto</a>
                            
                            <a href="${pageContext.request.contextPath}/SvuotaCarrello" class="btn-svuota-premium">
                                🗑️ Svuota Carrello
                            </a>
                        </div>
                    </aside>
                    
                </div>
            </c:otherwise>
        </c:choose>
        
    </main>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
>>>>>>> refs/remotes/origin/main
