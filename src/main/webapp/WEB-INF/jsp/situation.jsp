<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Situation des Poissons - Gestion Pisciculture</title>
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
            max-width: 1200px;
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
        
        select {
            width: 100%;
            padding: 12px;
            border: 2px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
        }
        
        .btn-submit {
            background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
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
        
        .etang-info {
            background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
            color: white;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 20px;
            text-align: center;
        }
        
        .etang-name {
            font-size: 1.5em;
            font-weight: bold;
            margin-bottom: 5px;
        }
        
        .poisson-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background: white;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .poisson-table th {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: 600;
            font-size: 0.9em;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }
        
        .poisson-table td {
            padding: 12px 15px;
            border-bottom: 1px solid #f0f0f0;
            vertical-align: middle;
        }
        
        .poisson-table tr:hover {
            background-color: #f8f9fa;
            transform: scale(1.01);
            transition: all 0.2s ease;
        }
        
        .poisson-table tr:last-child td {
            border-bottom: none;
        }
        
        .poisson-name {
            font-weight: 600;
            color: #2c3e50;
            font-size: 1.1em;
        }
        
        .poisson-race {
            color: #7f8c8d;
            font-size: 0.9em;
            font-style: italic;
        }
        
        .poids-value {
            font-weight: 600;
            color: #2c3e50;
            font-size: 1.1em;
        }
        
        .poids-evolution {
            display: flex;
            align-items: center;
            gap: 8px;
        }
        
        .evolution-arrow {
            font-size: 1.2em;
            font-weight: bold;
            width: 30px;
            height: 30px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        
        .evolution-up {
            background: #d4edda;
            color: #155724;
        }
        
        .evolution-down {
            background: #f8d7da;
            color: #721c24;
        }
        
        .evolution-same {
            background: #fff3cd;
            color: #856404;
        }
        
        .evolution-up span {
            color: #155724;
            font-weight: 600;
        }
        
        .evolution-down span {
            color: #721c24;
            font-weight: 600;
        }
        
        .evolution-same span {
            color: #856404;
            font-weight: 600;
        }
        
        .filter-input {
            width: 100%;
            padding: 10px;
            border: 2px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
            margin-bottom: 10px;
        }
        
        .stats-cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 20px;
        }
        
        .stat-card {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            text-align: center;
            border-left: 4px solid #3498db;
        }
        
        .stat-value {
            font-size: 2em;
            font-weight: bold;
            color: #2c3e50;
        }
        
        .stat-label {
            color: #7f8c8d;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <a href="<%=request.getContextPath()%>/" class="back-link">← Retour à l'accueil</a>
            <h1>📊 Situation des Poissons</h1>
            <p>Suivez l'évolution du poids des poissons dans les étangs</p>
        </div>
        
        <c:if test="${not empty erreur}">
            <div class="message error">${erreur}</div>
        </c:if>
        
        <div class="form-section">
            <form method="post" action="<%=request.getContextPath()%>/situation">
                <div class="form-group">
                    <label for="idEtang">Sélectionnez un étang:</label>
                    <select id="idEtang" name="idEtang" required>
                        <option value="">-- Choisissez un étang --</option>
                        <c:forEach items="${etangs}" var="etang">
                            <option value="${etang.id}" ${etang.id == param.idEtang ? 'selected' : ''}>
                                ${etang.nom} (Capacité: ${etang.capacite})
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <button type="submit" class="btn-submit">Afficher la situation</button>
            </form>
        </div>
        
        <c:if test="${situationAffichee}">
            <div class="results-section show">
                <div class="etang-info">
                    <div class="etang-name">${etang.nom}</div>
                    <div>Capacité: ${etang.capacite} poissons</div>
                </div>
                
                <c:choose>
                    <c:when test="${empty situations}">
                        <div class="no-data">
                            <p>🐟 Aucune donnée d'évolution disponible pour cet étang</p>
                            <p>Les poissons n'ont pas encore été pesés ou l'étang est vide.</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="filter-section">
                            <input type="text" 
                                   id="filterInput" 
                                   class="filter-input" 
                                   placeholder="🔍 Rechercher un poisson par nom...">
                        </div>
                        
                        <div class="stats-cards">
                            <div class="stat-card">
                                <div class="stat-value">${situations.size()}</div>
                                <div class="stat-label">Enregistrements</div>
                            </div>
                            <div class="stat-card">
                                <div class="stat-value">
                                    <c:set var="poissonsUniquesCount" value="0"/>
                                    <c:set var="nomsPoissonsVus" value=""/>
                                    <c:forEach items="${situations}" var="situation">
                                        <c:if test="${not fn:contains(nomsPoissonsVus, situation.nomPoisson)}">
                                            <c:set var="poissonsUniquesCount" value="${poissonsUniquesCount + 1}"/>
                                            <c:set var="nomsPoissonsVus" value="${nomsPoissonsVus},${situation.nomPoisson}"/>
                                        </c:if>
                                    </c:forEach>
                                    ${poissonsUniquesCount}
                                </div>
                                <div class="stat-label">Poissons différents</div>
                            </div>
                            <div class="stat-card">
                                <div class="stat-value">
                                    <c:set var="poidsTotal" value="0"/>
                                    <c:set var="poidsMoyen" value="0"/>
                                    <c:forEach items="${situations}" var="situation">
                                        <c:set var="poidsTotal" value="${poidsTotal + situation.poids}"/>
                                    </c:forEach>
                                    <c:if test="${situations.size() > 0}">
                                        <c:set var="poidsMoyen" value="${poidsTotal / situations.size()}"/>
                                    </c:if>
                                    <fmt:formatNumber value="${poidsMoyen}" pattern="#,##0.0" />g
                                </div>
                                <div class="stat-label">Poids moyen</div>
                            </div>
                            <div class="stat-card">
                                <div class="stat-value">
                                    <c:set var="poidsMax" value="0"/>
                                    <c:forEach items="${situations}" var="situation">
                                        <c:if test="${situation.poids > poidsMax}">
                                            <c:set var="poidsMax" value="${situation.poids}"/>
                                        </c:if>
                                    </c:forEach>
                                    <fmt:formatNumber value="${poidsMax}" pattern="#,##0.0" />g
                                </div>
                                <div class="stat-label">Poids max</div>
                            </div>
                        </div>
                        
                        <table class="poisson-table">
                            <thead>
                                <tr>
                                    <th>Poisson</th>
                                    <th>Race</th>
                                    <th>Date</th>
                                    <th>Poids</th>
                                    <th>Évolution</th>
                                </tr>
                            </thead>
                            <tbody id="poissonTableBody">
                                <c:forEach items="${situations}" var="situation" varStatus="status">
                                    <c:set var="previousPoids" value="0"/>
                                    <c:if test="${status.index > 0}">
                                        <c:set var="previousSituation" value="${situations[status.index - 1]}"/>
                                        <c:if test="${previousSituation.nomPoisson == situation.nomPoisson}">
                                            <c:set var="previousPoids" value="${previousSituation.poids}"/>
                                        </c:if>
                                    </c:if>
                                    
                                    <tr class="poisson-row" data-poisson="${situation.nomPoisson.toLowerCase()}">
                                        <td>
                                            <div class="poisson-name">${situation.nomPoisson}</div>
                                        </td>
                                        <td>
                                            <div class="poisson-race">${situation.race}</div>
                                        </td>
                                        <td>${situation.dateFormatee}</td>
                                        <td>
                                            <div class="poids-value">
                                                <fmt:formatNumber value="${situation.poids}" pattern="#,##0.0" /> g
                                            </div>
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${previousPoids > 0}">
                                                    <div class="poids-evolution">
                                                        <c:set var="difference" value="${situation.poids - previousPoids}"/>
                                                        <c:choose>
                                                            <c:when test="${difference > 0}">
                                                                <span class="evolution-arrow evolution-up">↑</span>
                                                                <span class="evolution-up">
                                                                    +<fmt:formatNumber value="${difference}" pattern="#,##0.0" /> g
                                                                </span>
                                                            </c:when>
                                                            <c:when test="${difference < 0}">
                                                                <span class="evolution-arrow evolution-down">↓</span>
                                                                <span class="evolution-down">
                                                                    <fmt:formatNumber value="${difference}" pattern="#,##0.0" /> g
                                                                </span>
                                                            </c:when>
                                                            <c:otherwise>
                                                                <span class="evolution-arrow evolution-same">→</span>
                                                                <span class="evolution-same">Stable</span>
                                                            </c:otherwise>
                                                        </c:choose>
                                                    </div>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="evolution-same">Première mesure</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>
    </div>
    
    <script>
        // Filtrage des poissons
        document.getElementById('filterInput')?.addEventListener('input', function() {
            const filterValue = this.value.toLowerCase();
            const rows = document.querySelectorAll('.poisson-row');
            
            rows.forEach(row => {
                const poissonName = row.getAttribute('data-poisson');
                if (poissonName.includes(filterValue)) {
                    row.style.display = '';
                } else {
                    row.style.display = 'none';
                }
            });
        });
        
        // Animation au chargement
        document.addEventListener('DOMContentLoaded', function() {
            const rows = document.querySelectorAll('.poisson-row');
            rows.forEach((row, index) => {
                row.style.animation = `fadeIn 0.5s ease ${index * 0.05}s`;
            });
        });
    </script>
</body>
</html>
