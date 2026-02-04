<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Distribution des Plats - Gestion Pisciculture</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        
        .container {
            background: white;
            border-radius: 20px;
            padding: 40px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            max-width: 1000px;
            margin: 0 auto;
        }
        
        .header {
            text-align: center;
            margin-bottom: 30px;
        }
        
        h1 {
            color: #2c3e50;
            margin-bottom: 10px;
            font-size: 2.2em;
        }
        
        .back-link {
            display: inline-block;
            background: #3498db;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 5px;
            margin-bottom: 20px;
            transition: background 0.3s ease;
        }
        
        .back-link:hover {
            background: #2980b9;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 5px;
            color: #2c3e50;
            font-weight: bold;
        }
        
        input[type="date"], select {
            width: 100%;
            padding: 12px;
            border: 2px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
        }
        
        .plats-section {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin: 20px 0;
        }
        
        .plat-item {
            background: white;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 8px;
            border-left: 4px solid #3498db;
            display: flex;
            align-items: center;
            gap: 15px;
        }
        
        .plat-info {
            flex: 1;
        }
        
        .plat-nom {
            font-weight: bold;
            color: #2c3e50;
            margin-bottom: 5px;
        }
        
        .plat-details {
            font-size: 0.9em;
            color: #7f8c8d;
        }
        
        .plat-quantite {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        input[type="number"] {
            width: 120px;
            padding: 8px;
            border: 2px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }
        
        .btn-submit {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            color: white;
            padding: 15px 30px;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
            transition: transform 0.3s ease;
            width: 100%;
            margin-top: 20px;
        }
        
        .btn-submit:hover {
            transform: translateY(-2px);
        }
        
        .message {
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        
        .success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        
        .error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .checkbox-wrapper {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        input[type="checkbox"] {
            width: 20px;
            height: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <a href="<%=request.getContextPath()%>/" class="back-link">← Retour à l'accueil</a>
            <h1>🍽️ Distribution des Plats</h1>
            <p>Sélectionnez les plats à distribuer aux poissons</p>
        </div>
        
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>
        
        <c:if test="${not empty erreur}">
            <div class="message error">${erreur}</div>
        </c:if>
        
        <form method="post" action="<%=request.getContextPath()%>/distribution">
            <div class="form-group">
                <label for="date">Date de distribution:</label>
                <input type="date" id="date" name="date" value="${dateDuJour}" required>
            </div>
            
            <div class="form-group">
                <label for="idEtang">Étang:</label>
                <select id="idEtang" name="idEtang" required>
                    <option value="">-- Sélectionnez un étang --</option>
                    <c:forEach items="${etangs}" var="etang">
                        <option value="${etang.id}">${etang.nom} (Capacité: ${etang.capacite})</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="plats-section">
                <h3>Plats disponibles</h3>
                <p>Cochez les plats à distribuer et spécifiez les quantités (en grammes)</p>
                
                <c:forEach items="${aliments}" var="aliment">
                    <div class="plat-item">
                        <div class="checkbox-wrapper">
                            <input type="checkbox" id="plat_${aliment.id}" name="idAliment" value="${aliment.id}">
                        </div>
                        <div class="plat-info">
                            <div class="plat-nom">${aliment.nom}</div>
                            <div class="plat-details">
                                Protéines: ${aliment.pourcentApportProteine}% | 
                                Glucides: ${aliment.pourcentApportGlucide}% | 
                                Prix: ${aliment.prixAchat} Ar/kg
                            </div>
                        </div>
                        <div class="plat-quantite">
                            <input type="number" 
                                   id="quantite_${aliment.id}" 
                                   name="quantite" 
                                   placeholder="Quantité (g)" 
                                   min="0" 
                                   step="0.1">
                            <span>grammes</span>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
            <button type="submit" class="btn-submit">Distribuer les plats</button>
        </form>
    </div>
    
    <script>
        // Cocher/décocher automatiquement la quantité quand on coche un plat
        document.querySelectorAll('input[name="idAliment"]').forEach(function(checkbox) {
            checkbox.addEventListener('change', function() {
                const alimentId = this.value;
                const quantiteInput = document.getElementById('quantite_' + alimentId);
                
                if (this.checked && quantiteInput.value === '') {
                    quantiteInput.focus();
                }
            });
        });
        
        // Validation du formulaire
        document.querySelector('form').addEventListener('submit', function(e) {
            const checkedPlats = document.querySelectorAll('input[name="idAliment"]:checked');
            if (checkedPlats.length === 0) {
                e.preventDefault();
                alert('Veuillez sélectionner au moins un plat à distribuer');
                return;
            }
            
            let hasValidQuantity = false;
            checkedPlats.forEach(function(checkbox) {
                const alimentId = checkbox.value;
                const quantiteInput = document.getElementById('quantite_' + alimentId);
                if (quantiteInput.value && parseFloat(quantiteInput.value) > 0) {
                    hasValidQuantity = true;
                }
            });
            
            if (!hasValidQuantity) {
                e.preventDefault();
                alert('Veuillez spécifier une quantité valide pour au moins un plat');
            }
        });
    </script>
</body>
</html>
