<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Personalizza il Tuo Gadget | WonderVault</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:ital,wght@0,600;0,700;0,800;1,600;1,700&display=swap" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/style.css?v=7">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/styles/theme.css">
</head>
<body>

    <jsp:include page="/WEB-INF/view/header.jsp" />
	
    <div class="preventivo-container">
        <h2>🪄 Progetta la tua creazione magica</h2>
        <p class="form-description">Condividi la tua idea per un prodotto unico. I nostri maghi della personalizzazione elaboreranno un bozzetto e un preventivo per te.</p>

        <form action="${pageContext.request.contextPath}/invia-richiesta" method="POST">
            
            <div class="form-grid-top">
                <div class="form-group">
                    <label for="tipoProdotto">Tipologia di Prodotto</label>
                    <input type="text" id="tipoProdotto" name="tipoProdotto" class="form-control" placeholder="Es. Orecchie Mickey, Mantello, Action Figure..." required>
                </div>

                <div class="form-group">
                    <label for="materiale">Tema o Materiale</label>
                    <select id="materiale" name="materiale" class="form-control" required>
                        <option value="">Scegli il tema...</option>
                        <option value="Classico Disney">Classico Disney (Topolino e Amici)</option>
                        <option value="Marvel Universe">Marvel Universe</option>
                        <option value="Star Wars">Star Wars</option>
                        <option value="Principesse">Principesse Disney</option>
                        <option value="Pixar">Mondo Pixar</option>
                    </select>
                </div>
            </div>

            <div class="form-group">
                <label>Dimensioni Desiderate (cm)</label>
                <div class="misure-grid">
                    <div class="misure-input-wrapper">
                        <input type="number" name="larghezzaCm" class="form-control" placeholder="Larghezza" required min="1">
                    </div>
                    <div class="misure-input-wrapper">
                        <input type="number" name="altezzaCm" class="form-control" placeholder="Altezza" required min="1">
                    </div>
                    <div class="misure-input-wrapper">
                        <input type="number" name="profonditaCm" class="form-control" placeholder="Profondità" required min="1">
                    </div>
                </div>
            </div>

            <div class="form-group">
                <label for="noteCliente">Note e Dettagli della tua Idea</label>
                <textarea id="noteCliente" name="noteCliente" class="form-control" rows="5" placeholder="Descrivi qui la tua creazione Disney dei sogni (personaggio, colori, dedica...)..."></textarea>
            </div>

            <button type="submit" class="btn-submit">Invia la tua idea ai nostri esperti</button>
        </form>
    </div>

    <jsp:include page="/WEB-INF/view/footer.jsp" />
    
</body>
</html>