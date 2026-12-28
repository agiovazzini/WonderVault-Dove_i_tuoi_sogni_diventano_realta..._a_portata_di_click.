<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WonderVault - Dove i tuoi sogni diventano realtà</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/home.css">
<<<<<<< HEAD
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/product-cards.css">
</head>
<body class="home-page">
    <c:set var="paginaAttiva" value="home" scope="request" />

    <!-- ================================================================
         CIELO NOTTURNO: NAVBAR + HERO + CARD CATEGORIE
         ================================================================ -->
    <div class="home-sky">

        <jsp:include page="/WEB-INF/view/header.jsp" />

        <header class="hero">
            <div class="hero-content">
                <p class="hero-kicker">C'era una volta un caveau incantato</p>
                <h1>
                    Dove i tuoi sogni
                    <span class="hero-highlight">diventano realtà</span>
                </h1>
                <p class="hero-subtitle">Merchandising ufficiale da collezione, a portata di click.</p>

                <div class="hero-actions">
                    <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero">
                        <span aria-hidden="true">✦</span> Esplora la magia
                    </a>
                    <a href="#piu-desiderati" class="btn-hero-outline">Le novità</a>
                </div>
            </div>

            <div class="hero-art" aria-hidden="true">
                <svg viewBox="0 0 620 540" role="img" aria-label="Castello incantato sotto un cielo stellato" xmlns="http://www.w3.org/2000/svg">
                    <defs>
                        <radialGradient id="cvHalo" cx="50%" cy="50%" r="50%">
                            <stop offset="0%" stop-color="#b79bff" stop-opacity="0.45"/>
                            <stop offset="60%" stop-color="#7c5be6" stop-opacity="0.16"/>
                            <stop offset="100%" stop-color="#7c5be6" stop-opacity="0"/>
                        </radialGradient>
                        <linearGradient id="cvWall" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#8b78e8"/>
                            <stop offset="45%" stop-color="#5440b8"/>
                            <stop offset="100%" stop-color="#2b1f7a"/>
                        </linearGradient>
                        <linearGradient id="cvWallDark" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#6a56cd"/>
                            <stop offset="100%" stop-color="#2a1e75"/>
                        </linearGradient>
                        <linearGradient id="cvRoof" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#a98cff"/>
                            <stop offset="55%" stop-color="#6a48de"/>
                            <stop offset="100%" stop-color="#3b2599"/>
                        </linearGradient>
                        <linearGradient id="cvGold" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#ffe9a8"/>
                            <stop offset="55%" stop-color="#f6c453"/>
                            <stop offset="100%" stop-color="#d9942a"/>
                        </linearGradient>
                        <linearGradient id="cvWindow" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff8d6"/>
                            <stop offset="100%" stop-color="#ffc94d"/>
                        </linearGradient>
                        <linearGradient id="cvGate" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff0b8"/>
                            <stop offset="100%" stop-color="#ee9f2f"/>
                        </linearGradient>
                        <linearGradient id="cvShoot" x1="0" y1="0" x2="1" y2="0">
                            <stop offset="0%" stop-color="#ffffff" stop-opacity="0"/>
                            <stop offset="70%" stop-color="#ffe6a3" stop-opacity="0.7"/>
                            <stop offset="100%" stop-color="#fff4d0"/>
                        </linearGradient>
                        <mask id="cvMoonMask">
                            <rect width="620" height="540" fill="#ffffff"/>
                            <circle cx="534" cy="72" r="38" fill="#000000"/>
                        </mask>
                        <filter id="cvGlow" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="4.5" result="blur"/>
                            <feMerge>
                                <feMergeNode in="blur"/>
                                <feMergeNode in="SourceGraphic"/>
                            </feMerge>
                        </filter>
                        <filter id="cvSoft" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="14"/>
                        </filter>
                        <path id="cvSpark" d="M0 -7 Q1.3 -1.3 7 0 Q1.3 1.3 0 7 Q-1.3 1.3 -7 0 Q-1.3 -1.3 0 -7 Z"/>
                        <g id="cvWin">
                            <path d="M-7 14 L-7 -3 Q-7 -14 0 -14 Q7 -14 7 -3 L7 14 Z" fill="url(#cvWindow)" stroke="#ffe9a8" stroke-width="1.2"/>
                            <path d="M0 -13 V14 M-7 1 H7" stroke="#8a5a1f" stroke-width="1" opacity="0.55" fill="none"/>
                        </g>
                    </defs>

                    <!-- Alone luminoso dietro il castello -->
                    <ellipse cx="300" cy="300" rx="250" ry="215" fill="url(#cvHalo)"/>

                    <!-- Luna crescente -->
                    <circle cx="506" cy="92" r="46" fill="#ffe08a" opacity="0.16"/>
                    <circle cx="506" cy="92" r="38" fill="#ffe6a3" mask="url(#cvMoonMask)"/>

                    <!-- Stella cadente -->
                    <path d="M44 46 Q130 62 208 112" fill="none" stroke="url(#cvShoot)" stroke-width="2.6" stroke-linecap="round"/>
                    <use href="#cvSpark" transform="translate(210 114) scale(1.25)" fill="#ffe6a3"/>
                    <use href="#cvSpark" transform="translate(154 80) scale(0.55)" fill="#fff4d0" opacity="0.8"/>
                    <use href="#cvSpark" transform="translate(108 66) scale(0.4)" fill="#fff4d0" opacity="0.6"/>

                    <!-- Stelle luminose -->
                    <g fill="#ffffff">
                        <use href="#cvSpark" transform="translate(60 132) scale(0.75)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(322 46) scale(0.65)" fill="#ffe6a3" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(396 82) scale(0.5)" opacity="0.8"/>
                        <use href="#cvSpark" transform="translate(575 190) scale(0.7)" opacity="0.85"/>
                        <use href="#cvSpark" transform="translate(30 268) scale(0.55)" opacity="0.7"/>
                        <use href="#cvSpark" transform="translate(590 356) scale(0.6)" fill="#ffe6a3" opacity="0.8"/>
                        <use href="#cvSpark" transform="translate(56 372) scale(0.5)" opacity="0.65"/>
                    </g>
                    <g fill="#ffffff">
                        <circle cx="162" cy="32" r="1.8" opacity="0.9"/>
                        <circle cx="88" cy="212" r="1.5" opacity="0.7"/>
                        <circle cx="262" cy="96" r="1.6" opacity="0.8"/>
                        <circle cx="420" cy="150" r="1.4" opacity="0.7"/>
                        <circle cx="555" cy="120" r="1.8" opacity="0.8"/>
                        <circle cx="36" cy="330" r="1.6" opacity="0.7"/>
                        <circle cx="602" cy="260" r="1.5" opacity="0.7"/>
                        <circle cx="140" cy="182" r="1.3" opacity="0.6"/>
                        <circle cx="480" cy="40" r="1.6" opacity="0.8"/>
                    </g>

                    <!-- Torri esterne -->
                    <rect x="93" y="336" width="50" height="132" fill="url(#cvWallDark)"/>
                    <rect x="93" y="336" width="12" height="132" fill="#ffffff" opacity="0.06"/>
                    <path d="M84 338 L118 250 L152 338 Z" fill="url(#cvRoof)"/>
                    <path d="M84 338 H152" stroke="url(#cvGold)" stroke-width="3"/>
                    <line x1="118" y1="250" x2="118" y2="224" stroke="#f6c453" stroke-width="2"/>
                    <path d="M118 224 L138 230 L118 236 Z" fill="url(#cvGold)"/>
                    <circle cx="118" cy="250" r="4" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(118 376) scale(0.8)" filter="url(#cvGlow)"/>

                    <rect x="457" y="336" width="50" height="132" fill="url(#cvWallDark)"/>
                    <rect x="457" y="336" width="12" height="132" fill="#ffffff" opacity="0.06"/>
                    <path d="M448 338 L482 250 L516 338 Z" fill="url(#cvRoof)"/>
                    <path d="M448 338 H516" stroke="url(#cvGold)" stroke-width="3"/>
                    <line x1="482" y1="250" x2="482" y2="224" stroke="#f6c453" stroke-width="2"/>
                    <path d="M482 224 L502 230 L482 236 Z" fill="url(#cvGold)"/>
                    <circle cx="482" cy="250" r="4" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(482 376) scale(0.8)" filter="url(#cvGlow)"/>

                    <!-- Corpo centrale (keep) -->
                    <rect x="214" y="256" width="172" height="212" fill="url(#cvWall)"/>
                    <rect x="214" y="256" width="172" height="10" fill="#ffffff" opacity="0.08"/>
                    <rect x="214" y="262" width="172" height="3" fill="#f6c453" opacity="0.35"/>
                    <g fill="url(#cvWall)">
                        <rect x="234" y="242" width="11" height="15"/>
                        <rect x="251" y="242" width="11" height="15"/>
                        <rect x="338" y="242" width="11" height="15"/>
                        <rect x="355" y="242" width="11" height="15"/>
                        <rect x="372" y="242" width="11" height="15"/>
                    </g>
                    <use href="#cvWin" transform="translate(246 322) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(246 392) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(354 322) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(354 392) scale(0.9)" filter="url(#cvGlow)"/>

                    <!-- Torri intermedie -->
                    <rect x="166" y="286" width="64" height="182" fill="url(#cvWall)"/>
                    <rect x="166" y="286" width="14" height="182" fill="#ffffff" opacity="0.07"/>
                    <path d="M156 288 L198 168 L240 288 Z" fill="url(#cvRoof)"/>
                    <path d="M156 288 H240" stroke="url(#cvGold)" stroke-width="3.2"/>
                    <circle cx="198" cy="168" r="5" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(198 332) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(198 396) scale(0.9)" filter="url(#cvGlow)"/>

                    <rect x="370" y="286" width="64" height="182" fill="url(#cvWall)"/>
                    <rect x="370" y="286" width="14" height="182" fill="#ffffff" opacity="0.07"/>
                    <path d="M360 288 L402 168 L444 288 Z" fill="url(#cvRoof)"/>
                    <path d="M360 288 H444" stroke="url(#cvGold)" stroke-width="3.2"/>
                    <circle cx="402" cy="168" r="5" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(402 332) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(402 396) scale(0.9)" filter="url(#cvGlow)"/>

                    <!-- Torre principale e guglia -->
                    <rect x="262" y="178" width="76" height="290" fill="url(#cvWall)"/>
                    <rect x="262" y="178" width="16" height="290" fill="#ffffff" opacity="0.07"/>
                    <rect x="262" y="180" width="76" height="5" fill="url(#cvGold)"/>
                    <path d="M250 178 L300 48 L350 178 Z" fill="url(#cvRoof)"/>
                    <path d="M300 48 L268 178 H300 Z" fill="#ffffff" opacity="0.09"/>
                    <path d="M300 48 L300 178 L350 178 Z" fill="#000000" opacity="0.08"/>
                    <path d="M250 178 H350" stroke="url(#cvGold)" stroke-width="3.6"/>
                    <line x1="300" y1="48" x2="300" y2="12" stroke="#f6c453" stroke-width="2.2"/>
                    <path d="M300 12 L328 20 L300 28 Z" fill="url(#cvGold)"/>
                    <circle cx="300" cy="48" r="5.5" fill="url(#cvGold)"/>

                    <!-- Rosone e finestre della torre principale -->
                    <g filter="url(#cvGlow)">
                        <circle cx="300" cy="222" r="10" fill="url(#cvWindow)" stroke="#ffe9a8" stroke-width="1.5"/>
                        <path d="M290 222 H310 M300 212 V232" stroke="#8a5a1f" stroke-width="1" opacity="0.55"/>
                    </g>
                    <use href="#cvWin" transform="translate(300 276) scale(0.95)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(300 344) scale(0.95)" filter="url(#cvGlow)"/>

                    <!-- Portone illuminato -->
                    <ellipse cx="300" cy="444" rx="42" ry="26" fill="#ffc94d" opacity="0.4" filter="url(#cvSoft)"/>
                    <path d="M274 468 L274 428 Q274 398 300 398 Q326 398 326 428 L326 468 Z" fill="url(#cvGate)" stroke="#ffe9a8" stroke-width="2.5"/>
                    <path d="M287 468 L287 432 Q287 412 300 412 Q313 412 313 432 L313 468 Z" fill="none" stroke="#9a5a16" stroke-width="2" opacity="0.6"/>
                    <path d="M300 412 V468" stroke="#9a5a16" stroke-width="2" opacity="0.45"/>

                    <!-- Gradini -->
                    <rect x="262" y="468" width="76" height="6" fill="#2a1f78"/>
                    <rect x="248" y="474" width="104" height="7" fill="#1f165e"/>

                    <!-- Collina in primo piano -->
                    <path d="M0 540 L0 494 Q150 464 310 472 Q470 464 620 494 L620 540 Z" fill="#140f46"/>
                    <path d="M0 494 Q150 464 310 472 Q470 464 620 494" fill="none" stroke="#8b78e8" stroke-width="1.5" opacity="0.35"/>

                    <!-- Scintille in primo piano -->
                    <g fill="#ffe6a3">
                        <use href="#cvSpark" transform="translate(74 500) scale(0.65)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(540 498) scale(0.75)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(150 486) scale(0.45)" opacity="0.7"/>
                        <use href="#cvSpark" transform="translate(470 488) scale(0.5)" opacity="0.75"/>
                    </g>
                </svg>
            </div>
        </header>

        <!-- Card categorie -->
        <section class="home-showcase" aria-label="Categorie in evidenza">
            <div class="showcase-cards">

                <a href="${pageContext.request.contextPath}/catalogo?categoria=abbigliamento" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg1" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#8a63ea"/>
                                    <stop offset="100%" stop-color="#d66aa8"/>
                                </linearGradient>
                                <linearGradient id="icDress" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#fff9ee"/>
                                    <stop offset="100%" stop-color="#ffd9e8"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg1)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M30 19 Q36 24.5 42 19 L49 23.5 L44 33 Q42.5 35.5 43.5 38.5 L52 55.5 Q36 61 20 55.5 L28.5 38.5 Q29.5 35.5 28 33 L23 23.5 Z" fill="url(#icDress)" stroke="#ffffff" stroke-opacity="0.65" stroke-width="1" stroke-linejoin="round"/>
                            <path d="M30.5 35.5 Q36 38 41.5 35.5" fill="none" stroke="#e8a93a" stroke-width="2.2" stroke-linecap="round"/>
                            <path d="M52 20 Q52.6 23.4 56 24 Q52.6 24.6 52 28 Q51.4 24.6 48 24 Q51.4 23.4 52 20 Z" fill="#ffe6a3"/>
                            <path d="M19 30 Q19.5 32.5 22 33 Q19.5 33.5 19 36 Q18.5 33.5 16 33 Q18.5 32.5 19 30 Z" fill="#ffe6a3" opacity="0.9"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Abbigliamento</h3>
                        <p>Indossa la magia</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

                <a href="${pageContext.request.contextPath}/catalogo?categoria=collezionismo" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg2" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#5f52d6"/>
                                    <stop offset="100%" stop-color="#a35fe0"/>
                                </linearGradient>
                                <linearGradient id="icGold" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#fff0b8"/>
                                    <stop offset="60%" stop-color="#f6c453"/>
                                    <stop offset="100%" stop-color="#d9942a"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg2)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M21 45 L17.5 27 L27.5 36.5 L36 22.5 L44.5 36.5 L54.5 27 L51 45 Z" fill="url(#icGold)" stroke="#fff3d0" stroke-width="1.4" stroke-linejoin="round"/>
                            <rect x="20" y="45" width="32" height="7.5" rx="3.5" fill="url(#icGold)" stroke="#fff3d0" stroke-width="1.2"/>
                            <circle cx="17.5" cy="26.5" r="2.6" fill="#fff0b8"/>
                            <circle cx="36" cy="21.5" r="3" fill="#fff0b8"/>
                            <circle cx="54.5" cy="26.5" r="2.6" fill="#fff0b8"/>
                            <circle cx="28" cy="48.7" r="1.8" fill="#7b4bd8"/>
                            <circle cx="36" cy="48.7" r="1.8" fill="#ff8fb3"/>
                            <circle cx="44" cy="48.7" r="1.8" fill="#7b4bd8"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Collezionismo</h3>
                        <p>Edizioni limitate</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

                <a href="${pageContext.request.contextPath}/catalogo?categoria=accessori" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg3" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#4f46c8"/>
                                    <stop offset="100%" stop-color="#b04bb5"/>
                                </linearGradient>
                                <linearGradient id="icGem" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#ffe6a3"/>
                                    <stop offset="100%" stop-color="#ff9fc4"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg3)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M19 20 Q20 40 36 45 Q52 40 53 20" fill="none" stroke="#ffe9b0" stroke-width="2.4" stroke-linecap="round"/>
                            <circle cx="19" cy="20" r="2.2" fill="#ffe9b0"/>
                            <circle cx="53" cy="20" r="2.2" fill="#ffe9b0"/>
                            <circle cx="36" cy="45" r="3" fill="none" stroke="#ffe9b0" stroke-width="2"/>
                            <path d="M36 47 L43 53 L36 63 L29 53 Z" fill="url(#icGem)" stroke="#fff3d6" stroke-width="1.4" stroke-linejoin="round"/>
                            <path d="M29 53 H43 M36 47 L33 53 L36 63 M36 47 L39 53 L36 63" fill="none" stroke="#ffffff" stroke-opacity="0.65" stroke-width="1.1" stroke-linejoin="round"/>
                            <path d="M54 33 Q54.6 36 57.5 36.6 Q54.6 37.2 54 40.2 Q53.4 37.2 50.5 36.6 Q53.4 36 54 33 Z" fill="#ffe6a3"/>
                            <path d="M17 31 Q17.5 33.4 20 34 Q17.5 34.6 17 37 Q16.5 34.6 14 34 Q16.5 33.4 17 31 Z" fill="#ffe6a3" opacity="0.9"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Accessori</h3>
                        <p>Un incanto con te</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

            </div>
        </section>

    </div>

    <!-- ================================================================
         I PIÙ DESIDERATI (prodotti dal database)
         ================================================================ -->
    <section class="section-home background-soft home-best" id="piu-desiderati">
        <h2 class="section-title">I Più Desiderati</h2>

        <div class="catalogo-grid">
            <c:forEach var="prodotto" items="${prodottiPiuVenduti}">
                <%@ include file="/WEB-INF/view/frammentoProdotto.jspf" %>
            </c:forEach>
        </div>

        <c:if test="${empty prodottiPiuVenduti}">
            <p class="home-empty">Il caveau si sta preparando... torna presto per scoprire le nostre magie!</p>
        </c:if>

        <div class="home-best-more">
            <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero-outline">Scopri tutto il catalogo <span aria-hidden="true">→</span></a>
=======
</head>
<body class="home-page">
    <c:set var="paginaAttiva" value="home" scope="request" />

    <!-- ================================================================
         CIELO NOTTURNO: NAVBAR + HERO + CARD CATEGORIE
         ================================================================ -->
    <div class="home-sky">

        <jsp:include page="/WEB-INF/view/header.jsp" />

        <header class="hero">
            <div class="hero-content">
                <p class="hero-kicker">C'era una volta un caveau incantato</p>
                <h1>
                    Dove i tuoi sogni
                    <span class="hero-highlight">diventano realtà</span>
                </h1>
                <p class="hero-subtitle">Merchandising ufficiale da collezione, a portata di click.</p>

                <div class="hero-actions">
                    <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero">
                        <span aria-hidden="true">✦</span> Esplora la magia
                    </a>
                    <a href="#piu-desiderati" class="btn-hero-outline">Le novità</a>
                </div>
            </div>

            <div class="hero-art" aria-hidden="true">
                <svg viewBox="0 0 620 540" role="img" aria-label="Castello incantato sotto un cielo stellato" xmlns="http://www.w3.org/2000/svg">
                    <defs>
                        <radialGradient id="cvHalo" cx="50%" cy="50%" r="50%">
                            <stop offset="0%" stop-color="#b79bff" stop-opacity="0.45"/>
                            <stop offset="60%" stop-color="#7c5be6" stop-opacity="0.16"/>
                            <stop offset="100%" stop-color="#7c5be6" stop-opacity="0"/>
                        </radialGradient>
                        <linearGradient id="cvWall" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#8b78e8"/>
                            <stop offset="45%" stop-color="#5440b8"/>
                            <stop offset="100%" stop-color="#2b1f7a"/>
                        </linearGradient>
                        <linearGradient id="cvWallDark" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#6a56cd"/>
                            <stop offset="100%" stop-color="#2a1e75"/>
                        </linearGradient>
                        <linearGradient id="cvRoof" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#a98cff"/>
                            <stop offset="55%" stop-color="#6a48de"/>
                            <stop offset="100%" stop-color="#3b2599"/>
                        </linearGradient>
                        <linearGradient id="cvGold" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#ffe9a8"/>
                            <stop offset="55%" stop-color="#f6c453"/>
                            <stop offset="100%" stop-color="#d9942a"/>
                        </linearGradient>
                        <linearGradient id="cvWindow" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff8d6"/>
                            <stop offset="100%" stop-color="#ffc94d"/>
                        </linearGradient>
                        <linearGradient id="cvGate" x1="0" y1="0" x2="0" y2="1">
                            <stop offset="0%" stop-color="#fff0b8"/>
                            <stop offset="100%" stop-color="#ee9f2f"/>
                        </linearGradient>
                        <linearGradient id="cvShoot" x1="0" y1="0" x2="1" y2="0">
                            <stop offset="0%" stop-color="#ffffff" stop-opacity="0"/>
                            <stop offset="70%" stop-color="#ffe6a3" stop-opacity="0.7"/>
                            <stop offset="100%" stop-color="#fff4d0"/>
                        </linearGradient>
                        <mask id="cvMoonMask">
                            <rect width="620" height="540" fill="#ffffff"/>
                            <circle cx="534" cy="72" r="38" fill="#000000"/>
                        </mask>
                        <filter id="cvGlow" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="4.5" result="blur"/>
                            <feMerge>
                                <feMergeNode in="blur"/>
                                <feMergeNode in="SourceGraphic"/>
                            </feMerge>
                        </filter>
                        <filter id="cvSoft" x="-80%" y="-80%" width="260%" height="260%">
                            <feGaussianBlur stdDeviation="14"/>
                        </filter>
                        <path id="cvSpark" d="M0 -7 Q1.3 -1.3 7 0 Q1.3 1.3 0 7 Q-1.3 1.3 -7 0 Q-1.3 -1.3 0 -7 Z"/>
                        <g id="cvWin">
                            <path d="M-7 14 L-7 -3 Q-7 -14 0 -14 Q7 -14 7 -3 L7 14 Z" fill="url(#cvWindow)" stroke="#ffe9a8" stroke-width="1.2"/>
                            <path d="M0 -13 V14 M-7 1 H7" stroke="#8a5a1f" stroke-width="1" opacity="0.55" fill="none"/>
                        </g>
                    </defs>

                    <!-- Alone luminoso dietro il castello -->
                    <ellipse cx="300" cy="300" rx="250" ry="215" fill="url(#cvHalo)"/>

                    <!-- Luna crescente -->
                    <circle cx="506" cy="92" r="46" fill="#ffe08a" opacity="0.16"/>
                    <circle cx="506" cy="92" r="38" fill="#ffe6a3" mask="url(#cvMoonMask)"/>

                    <!-- Stella cadente -->
                    <path d="M44 46 Q130 62 208 112" fill="none" stroke="url(#cvShoot)" stroke-width="2.6" stroke-linecap="round"/>
                    <use href="#cvSpark" transform="translate(210 114) scale(1.25)" fill="#ffe6a3"/>
                    <use href="#cvSpark" transform="translate(154 80) scale(0.55)" fill="#fff4d0" opacity="0.8"/>
                    <use href="#cvSpark" transform="translate(108 66) scale(0.4)" fill="#fff4d0" opacity="0.6"/>

                    <!-- Stelle luminose -->
                    <g fill="#ffffff">
                        <use href="#cvSpark" transform="translate(60 132) scale(0.75)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(322 46) scale(0.65)" fill="#ffe6a3" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(396 82) scale(0.5)" opacity="0.8"/>
                        <use href="#cvSpark" transform="translate(575 190) scale(0.7)" opacity="0.85"/>
                        <use href="#cvSpark" transform="translate(30 268) scale(0.55)" opacity="0.7"/>
                        <use href="#cvSpark" transform="translate(590 356) scale(0.6)" fill="#ffe6a3" opacity="0.8"/>
                        <use href="#cvSpark" transform="translate(56 372) scale(0.5)" opacity="0.65"/>
                    </g>
                    <g fill="#ffffff">
                        <circle cx="162" cy="32" r="1.8" opacity="0.9"/>
                        <circle cx="88" cy="212" r="1.5" opacity="0.7"/>
                        <circle cx="262" cy="96" r="1.6" opacity="0.8"/>
                        <circle cx="420" cy="150" r="1.4" opacity="0.7"/>
                        <circle cx="555" cy="120" r="1.8" opacity="0.8"/>
                        <circle cx="36" cy="330" r="1.6" opacity="0.7"/>
                        <circle cx="602" cy="260" r="1.5" opacity="0.7"/>
                        <circle cx="140" cy="182" r="1.3" opacity="0.6"/>
                        <circle cx="480" cy="40" r="1.6" opacity="0.8"/>
                    </g>

                    <!-- Torri esterne -->
                    <rect x="93" y="336" width="50" height="132" fill="url(#cvWallDark)"/>
                    <rect x="93" y="336" width="12" height="132" fill="#ffffff" opacity="0.06"/>
                    <path d="M84 338 L118 250 L152 338 Z" fill="url(#cvRoof)"/>
                    <path d="M84 338 H152" stroke="url(#cvGold)" stroke-width="3"/>
                    <line x1="118" y1="250" x2="118" y2="224" stroke="#f6c453" stroke-width="2"/>
                    <path d="M118 224 L138 230 L118 236 Z" fill="url(#cvGold)"/>
                    <circle cx="118" cy="250" r="4" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(118 376) scale(0.8)" filter="url(#cvGlow)"/>

                    <rect x="457" y="336" width="50" height="132" fill="url(#cvWallDark)"/>
                    <rect x="457" y="336" width="12" height="132" fill="#ffffff" opacity="0.06"/>
                    <path d="M448 338 L482 250 L516 338 Z" fill="url(#cvRoof)"/>
                    <path d="M448 338 H516" stroke="url(#cvGold)" stroke-width="3"/>
                    <line x1="482" y1="250" x2="482" y2="224" stroke="#f6c453" stroke-width="2"/>
                    <path d="M482 224 L502 230 L482 236 Z" fill="url(#cvGold)"/>
                    <circle cx="482" cy="250" r="4" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(482 376) scale(0.8)" filter="url(#cvGlow)"/>

                    <!-- Corpo centrale (keep) -->
                    <rect x="214" y="256" width="172" height="212" fill="url(#cvWall)"/>
                    <rect x="214" y="256" width="172" height="10" fill="#ffffff" opacity="0.08"/>
                    <rect x="214" y="262" width="172" height="3" fill="#f6c453" opacity="0.35"/>
                    <g fill="url(#cvWall)">
                        <rect x="234" y="242" width="11" height="15"/>
                        <rect x="251" y="242" width="11" height="15"/>
                        <rect x="338" y="242" width="11" height="15"/>
                        <rect x="355" y="242" width="11" height="15"/>
                        <rect x="372" y="242" width="11" height="15"/>
                    </g>
                    <use href="#cvWin" transform="translate(246 322) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(246 392) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(354 322) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(354 392) scale(0.9)" filter="url(#cvGlow)"/>

                    <!-- Torri intermedie -->
                    <rect x="166" y="286" width="64" height="182" fill="url(#cvWall)"/>
                    <rect x="166" y="286" width="14" height="182" fill="#ffffff" opacity="0.07"/>
                    <path d="M156 288 L198 168 L240 288 Z" fill="url(#cvRoof)"/>
                    <path d="M156 288 H240" stroke="url(#cvGold)" stroke-width="3.2"/>
                    <circle cx="198" cy="168" r="5" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(198 332) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(198 396) scale(0.9)" filter="url(#cvGlow)"/>

                    <rect x="370" y="286" width="64" height="182" fill="url(#cvWall)"/>
                    <rect x="370" y="286" width="14" height="182" fill="#ffffff" opacity="0.07"/>
                    <path d="M360 288 L402 168 L444 288 Z" fill="url(#cvRoof)"/>
                    <path d="M360 288 H444" stroke="url(#cvGold)" stroke-width="3.2"/>
                    <circle cx="402" cy="168" r="5" fill="url(#cvGold)"/>
                    <use href="#cvWin" transform="translate(402 332) scale(0.9)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(402 396) scale(0.9)" filter="url(#cvGlow)"/>

                    <!-- Torre principale e guglia -->
                    <rect x="262" y="178" width="76" height="290" fill="url(#cvWall)"/>
                    <rect x="262" y="178" width="16" height="290" fill="#ffffff" opacity="0.07"/>
                    <rect x="262" y="180" width="76" height="5" fill="url(#cvGold)"/>
                    <path d="M250 178 L300 48 L350 178 Z" fill="url(#cvRoof)"/>
                    <path d="M300 48 L268 178 H300 Z" fill="#ffffff" opacity="0.09"/>
                    <path d="M300 48 L300 178 L350 178 Z" fill="#000000" opacity="0.08"/>
                    <path d="M250 178 H350" stroke="url(#cvGold)" stroke-width="3.6"/>
                    <line x1="300" y1="48" x2="300" y2="12" stroke="#f6c453" stroke-width="2.2"/>
                    <path d="M300 12 L328 20 L300 28 Z" fill="url(#cvGold)"/>
                    <circle cx="300" cy="48" r="5.5" fill="url(#cvGold)"/>

                    <!-- Rosone e finestre della torre principale -->
                    <g filter="url(#cvGlow)">
                        <circle cx="300" cy="222" r="10" fill="url(#cvWindow)" stroke="#ffe9a8" stroke-width="1.5"/>
                        <path d="M290 222 H310 M300 212 V232" stroke="#8a5a1f" stroke-width="1" opacity="0.55"/>
                    </g>
                    <use href="#cvWin" transform="translate(300 276) scale(0.95)" filter="url(#cvGlow)"/>
                    <use href="#cvWin" transform="translate(300 344) scale(0.95)" filter="url(#cvGlow)"/>

                    <!-- Portone illuminato -->
                    <ellipse cx="300" cy="444" rx="42" ry="26" fill="#ffc94d" opacity="0.4" filter="url(#cvSoft)"/>
                    <path d="M274 468 L274 428 Q274 398 300 398 Q326 398 326 428 L326 468 Z" fill="url(#cvGate)" stroke="#ffe9a8" stroke-width="2.5"/>
                    <path d="M287 468 L287 432 Q287 412 300 412 Q313 412 313 432 L313 468 Z" fill="none" stroke="#9a5a16" stroke-width="2" opacity="0.6"/>
                    <path d="M300 412 V468" stroke="#9a5a16" stroke-width="2" opacity="0.45"/>

                    <!-- Gradini -->
                    <rect x="262" y="468" width="76" height="6" fill="#2a1f78"/>
                    <rect x="248" y="474" width="104" height="7" fill="#1f165e"/>

                    <!-- Collina in primo piano -->
                    <path d="M0 540 L0 494 Q150 464 310 472 Q470 464 620 494 L620 540 Z" fill="#140f46"/>
                    <path d="M0 494 Q150 464 310 472 Q470 464 620 494" fill="none" stroke="#8b78e8" stroke-width="1.5" opacity="0.35"/>

                    <!-- Scintille in primo piano -->
                    <g fill="#ffe6a3">
                        <use href="#cvSpark" transform="translate(74 500) scale(0.65)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(540 498) scale(0.75)" opacity="0.9"/>
                        <use href="#cvSpark" transform="translate(150 486) scale(0.45)" opacity="0.7"/>
                        <use href="#cvSpark" transform="translate(470 488) scale(0.5)" opacity="0.75"/>
                    </g>
                </svg>
            </div>
        </header>

        <!-- Card categorie -->
        <section class="home-showcase" aria-label="Categorie in evidenza">
            <div class="showcase-cards">

                <a href="${pageContext.request.contextPath}/catalogo?categoria=abbigliamento" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg1" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#8a63ea"/>
                                    <stop offset="100%" stop-color="#d66aa8"/>
                                </linearGradient>
                                <linearGradient id="icDress" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#fff9ee"/>
                                    <stop offset="100%" stop-color="#ffd9e8"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg1)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M30 19 Q36 24.5 42 19 L49 23.5 L44 33 Q42.5 35.5 43.5 38.5 L52 55.5 Q36 61 20 55.5 L28.5 38.5 Q29.5 35.5 28 33 L23 23.5 Z" fill="url(#icDress)" stroke="#ffffff" stroke-opacity="0.65" stroke-width="1" stroke-linejoin="round"/>
                            <path d="M30.5 35.5 Q36 38 41.5 35.5" fill="none" stroke="#e8a93a" stroke-width="2.2" stroke-linecap="round"/>
                            <path d="M52 20 Q52.6 23.4 56 24 Q52.6 24.6 52 28 Q51.4 24.6 48 24 Q51.4 23.4 52 20 Z" fill="#ffe6a3"/>
                            <path d="M19 30 Q19.5 32.5 22 33 Q19.5 33.5 19 36 Q18.5 33.5 16 33 Q18.5 32.5 19 30 Z" fill="#ffe6a3" opacity="0.9"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Abbigliamento</h3>
                        <p>Indossa la magia</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

                <a href="${pageContext.request.contextPath}/catalogo?categoria=collezionismo" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg2" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#5f52d6"/>
                                    <stop offset="100%" stop-color="#a35fe0"/>
                                </linearGradient>
                                <linearGradient id="icGold" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#fff0b8"/>
                                    <stop offset="60%" stop-color="#f6c453"/>
                                    <stop offset="100%" stop-color="#d9942a"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg2)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M21 45 L17.5 27 L27.5 36.5 L36 22.5 L44.5 36.5 L54.5 27 L51 45 Z" fill="url(#icGold)" stroke="#fff3d0" stroke-width="1.4" stroke-linejoin="round"/>
                            <rect x="20" y="45" width="32" height="7.5" rx="3.5" fill="url(#icGold)" stroke="#fff3d0" stroke-width="1.2"/>
                            <circle cx="17.5" cy="26.5" r="2.6" fill="#fff0b8"/>
                            <circle cx="36" cy="21.5" r="3" fill="#fff0b8"/>
                            <circle cx="54.5" cy="26.5" r="2.6" fill="#fff0b8"/>
                            <circle cx="28" cy="48.7" r="1.8" fill="#7b4bd8"/>
                            <circle cx="36" cy="48.7" r="1.8" fill="#ff8fb3"/>
                            <circle cx="44" cy="48.7" r="1.8" fill="#7b4bd8"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Collezionismo</h3>
                        <p>Edizioni limitate</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

                <a href="${pageContext.request.contextPath}/catalogo?categoria=accessori" class="showcase-card">
                    <div class="showcase-icon" aria-hidden="true">
                        <svg viewBox="0 0 72 72" role="img" xmlns="http://www.w3.org/2000/svg">
                            <defs>
                                <linearGradient id="icBg3" x1="0" y1="0" x2="1" y2="1">
                                    <stop offset="0%" stop-color="#4f46c8"/>
                                    <stop offset="100%" stop-color="#b04bb5"/>
                                </linearGradient>
                                <linearGradient id="icGem" x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stop-color="#ffe6a3"/>
                                    <stop offset="100%" stop-color="#ff9fc4"/>
                                </linearGradient>
                            </defs>
                            <rect x="4" y="4" width="64" height="64" rx="20" fill="url(#icBg3)"/>
                            <rect x="4.75" y="4.75" width="62.5" height="62.5" rx="19.25" fill="none" stroke="#ffffff" stroke-opacity="0.25" stroke-width="1.5"/>
                            <path d="M19 20 Q20 40 36 45 Q52 40 53 20" fill="none" stroke="#ffe9b0" stroke-width="2.4" stroke-linecap="round"/>
                            <circle cx="19" cy="20" r="2.2" fill="#ffe9b0"/>
                            <circle cx="53" cy="20" r="2.2" fill="#ffe9b0"/>
                            <circle cx="36" cy="45" r="3" fill="none" stroke="#ffe9b0" stroke-width="2"/>
                            <path d="M36 47 L43 53 L36 63 L29 53 Z" fill="url(#icGem)" stroke="#fff3d6" stroke-width="1.4" stroke-linejoin="round"/>
                            <path d="M29 53 H43 M36 47 L33 53 L36 63 M36 47 L39 53 L36 63" fill="none" stroke="#ffffff" stroke-opacity="0.65" stroke-width="1.1" stroke-linejoin="round"/>
                            <path d="M54 33 Q54.6 36 57.5 36.6 Q54.6 37.2 54 40.2 Q53.4 37.2 50.5 36.6 Q53.4 36 54 33 Z" fill="#ffe6a3"/>
                            <path d="M17 31 Q17.5 33.4 20 34 Q17.5 34.6 17 37 Q16.5 34.6 14 34 Q16.5 33.4 17 31 Z" fill="#ffe6a3" opacity="0.9"/>
                        </svg>
                    </div>
                    <div class="showcase-text">
                        <h3>Accessori</h3>
                        <p>Un incanto con te</p>
                        <span class="showcase-link">Scopri <span aria-hidden="true">→</span></span>
                    </div>
                </a>

            </div>
        </section>

    </div>

    <!-- ================================================================
         I PIÙ DESIDERATI (prodotti dal database)
         ================================================================ -->
    <section class="section-home background-soft home-best" id="piu-desiderati">
        <h2 class="section-title">I Più Desiderati</h2>

        <div class="products-grid-home">
            <c:forEach var="prodotto" items="${prodottiPiuVenduti}">
                <div class="product-card-home">
                    <div class="badge-promo">${not empty prodotto.badge ? prodotto.badge : 'Novità'}</div>

                    <img src="${pageContext.request.contextPath}/${not empty prodotto.immagineUrl ? prodotto.immagineUrl : 'images/default.png'}"
                         onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/default.png';"
                         alt="${prodotto.nome}"
                         class="img-catalogo">

                    <h3>${prodotto.nome}</h3>
                    <p class="price">${prodotto.prezzoFormattato} €</p>

                    <a href="${pageContext.request.contextPath}/AggiungiAlCarrello?id=${prodotto.id}" class="btn-add-cart">Aggiungi al carrello</a>
                </div>
            </c:forEach>
        </div>

        <c:if test="${empty prodottiPiuVenduti}">
            <p class="home-empty">Il caveau si sta preparando... torna presto per scoprire le nostre magie!</p>
        </c:if>

        <div class="home-best-more">
            <a href="${pageContext.request.contextPath}/catalogo" class="btn-hero-outline">Scopri tutto il catalogo <span aria-hidden="true">→</span></a>
        </div>
    </section>

    <!-- ================================================================
         CREA IL TUO OGGETTO MAGICO (richiesta personalizzata)
         ================================================================ -->
    <section class="custom-furniture-section home-atelier">
        <div class="custom-furniture-wrapper">
            <div class="custom-furniture-icon" aria-hidden="true">🪄✨</div>

            <h2 class="custom-furniture-title">
                Crea il tuo Oggetto Magico
            </h2>

            <p class="custom-furniture-description">
                Vuoi un pezzo unico da collezione o un gadget personalizzato?
                Raccontaci la tua idea (Orecchie di Topolino custom, statue 3D, accessori su misura) e i nostri esperti lo realizzeranno per te.
            </p>

            <a href="${pageContext.request.contextPath}/invia-richiesta" class="cta-preventivo-btn">
                Richiedi una Creazione
            </a>

            <p class="custom-furniture-note">
                * Progetti personalizzati approvati ufficialmente.
            </p>
>>>>>>> refs/remotes/origin/main
        </div>
    </section>

    <jsp:include page="/WEB-INF/view/footer.jsp" />

</body>
</html>
