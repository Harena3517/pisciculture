<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Consultation des Bénéfices - Gestion Pisciculture</title>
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
            max-width: 900px;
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
        
        .form-section {
            background: #f8f9fa;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 30px;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            color: #2c3e50;
            font-weight: bold;
        }
        
        input[type="date"] {
            width: 100%;
            padding: 12px;
            border: 2px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
        }
        
        .btn-submit {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            color: white;
            padding: 15px 30px;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
            transition: transform 0.3s ease;
            width: 100%;
        }
        
        .btn-submit:hover {
            transform: translateY(-2px);
        }
        
        .results-section {
            display: none;
            animation: fadeIn 0.5s ease;
        }
        
        .results-section.show {
            display: block;
        }
        
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }
        
        .result-card {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            color: white;
            padding: 25px;
            border-radius: 15px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .result-card.positive {
            background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
        }
        
        .result-card.negative {
            background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
        }
        
        .result-title {
            font-size: 1.2em;
            margin-bottom: 10px;
            opacity: 0.9;
        }
        
        .result-value {
            font-size: 2.5em;
            font-weight: bold;
            margin-bottom: 5px;
        }
        
        .details-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 20px;
        }
        
        .detail-card {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            border-left: 4px solid #3498db;
        }
        
        .detail-title {
            color: #7f8c8d;
            font-size: 0.9em;
            margin-bottom: 5px;
        }
        
        .detail-value {
            color: #2c3e50;
            font-size: 1.5em;
            font-weight: bold;
        }
        
        .rentability-indicator {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            text-align: center;
            margin-top: 20px;
        }
        
        .rentability-bar {
            background: #ecf0f1;
            height: 30px;
            border-radius: 15px;
            overflow: hidden;
            margin: 15px 0;
        }
        
        .rentability-fill {
            height: 100%;
            background: linear-gradient(90deg, #43e97b 0%, #38f9d7 100%);
            transition: width 0.8s ease;
            border-radius: 15px;
        }
        
        .rentability-fill.negative {
            background: linear-gradient(90deg, #fa709a 0%, #fee140 100%);
        }
        
        .message {
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        
        .error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .date-display {
            text-align: center;
            color: #7f8c8d;
            margin-bottom: 20px;
            font-size: 1.1em;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <a href="<%=request.getContextPath()%>/" class="back-link">← Retour à l'accueil</a>
            <h1>💰 Consultation des Bénéfices</h1>
            <p>Analyse financière de votre pisciculture</p>
        </div>
        
        <c:if test="${not empty erreur}">
            <div class="message error">${erreur}</div>
        </c:if>
        
        <div class="form-section">
            <form method="post" action="<%=request.getContextPath()%>/benefice">
                <div class="form-group">
                    <label for="date">Date d'analyse:</label>
                    <input type="date" id="date" name="date" value="${dateOriginal}" required>
                </div>
                <button type="submit" class="btn-submit">Analyser les bénéfices</button>
            </form>
        </div>
        
        <c:if test="${calculEffectue}">
            <div class="results-section show">
                <div class="date-display">Analyse au ${date}</div>
                
                <div class="result-card ${benefice >= 0 ? 'positive' : 'negative'}">
                    <div class="result-title">BÉNÉFICE NET</div>
                    <div class="result-value">
                        <fmt:formatNumber value="${benefice}" pattern="#,##0.00" /> Ar
                    </div>
                    <div>
                        <c:choose>
                            <c:when test="${benefice >= 0}">
                                📈 Rentable
                            </c:when>
                            <c:otherwise>
                                📉 Déficit
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <div class="details-grid">
                    <div class="detail-card">
                        <div class="detail-title">Valeur des poissons</div>
                        <div class="detail-value">
                            <fmt:formatNumber value="${valeurPoissons}" pattern="#,##0.00" /> Ar
                        </div>
                    </div>
                    
                    <div class="detail-card">
                        <div class="detail-title">Coût d'achat poissons</div>
                        <div class="detail-value">
                            -<fmt:formatNumber value="${coutAchatPoissons}" pattern="#,##0.00" /> Ar
                        </div>
                    </div>
                    
                    <div class="detail-card">
                        <div class="detail-title">Coût des aliments</div>
                        <div class="detail-value">
                            -<fmt:formatNumber value="${coutAliments}" pattern="#,##0.00" /> Ar
                        </div>
                    </div>
                    
                    <div class="detail-card">
                        <div class="detail-title">Coût total</div>
                        <div class="detail-value">
                            <fmt:formatNumber value="${coutTotal}" pattern="#,##0.00" /> Ar
                        </div>
                    </div>
                </div>
                
                <div class="rentability-indicator">
                    <h3>Rentabilité</h3>
                    <div class="rentability-bar">
                        <div class="rentability-fill ${rentabilite < 0 ? 'negative' : ''}" 
                             style="width: ${Math.min(Math.abs(rentabilite), 100)}%"></div>
                    </div>
                    <div>
                        <strong>
                            <fmt:formatNumber value="${rentabilite}" pattern="#,##0.00" />%
                        </strong>
                        <c:choose>
                            <c:when test="${rentabilite > 0}">
                                de retour sur investissement
                            </c:when>
                            <c:when test="${rentabilite == 0}">
                                - Seuil de rentabilité atteint
                            </c:when>
                            <c:otherwise>
                                de perte sur investissement
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
    
    <script>
        // Animation de la barre de rentabilité
        document.addEventListener('DOMContentLoaded', function() {
            const rentabilityFill = document.querySelector('.rentability-fill');
            if (rentabilityFill) {
                setTimeout(() => {
                    rentabilityFill.style.width = rentabilityFill.style.width;
                }, 100);
            }
        });
    </script>
</body>
</html>
