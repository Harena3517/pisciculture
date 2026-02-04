<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Système de Gestion de Pisciculture</title>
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
            display: flex;
            justify-content: center;
            align-items: center;
        }
        
        .container {
            background: white;
            border-radius: 20px;
            padding: 40px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            max-width: 800px;
            width: 90%;
        }
        
        h1 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 10px;
            font-size: 2.5em;
        }
        
        .subtitle {
            text-align: center;
            color: #7f8c8d;
            margin-bottom: 40px;
            font-size: 1.1em;
        }
        
        .options {
            display: grid;
            gap: 20px;
            margin-top: 30px;
        }
        
        .option-card {
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            border-radius: 15px;
            padding: 30px;
            color: white;
            cursor: pointer;
            transition: all 0.3s ease;
            text-decoration: none;
            display: block;
        }
        
        .option-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.2);
        }
        
        .option-card:nth-child(2) {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
        }
        
        .option-card:nth-child(3) {
            background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
        }
        
        .option-icon {
            font-size: 3em;
            margin-bottom: 15px;
            display: block;
        }
        
        .option-title {
            font-size: 1.5em;
            font-weight: bold;
            margin-bottom: 10px;
        }
        
        .option-description {
            font-size: 1em;
            opacity: 0.9;
            line-height: 1.4;
        }
        
        .footer {
            text-align: center;
            margin-top: 40px;
            color: #7f8c8d;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🐟 Gestion Pisciculture</h1>
        <p class="subtitle">Système de gestion et suivi de pisciculture</p>
        
        <div class="options">
            <a href="distribution" class="option-card">
                <span class="option-icon">🍽️</span>
                <div class="option-title">Distribution des Plats</div>
                <div class="option-description">
                    Choisissez les plats à distribuer aux poissons, spécifiez les quantités 
                    et sélectionnez la date et l'étang pour la distribution.
                </div>
            </a>
            
            <a href="benefice" class="option-card">
                <span class="option-icon">💰</span>
                <div class="option-title">Consultation des Bénéfices</div>
                <div class="option-description">
                    Visualisez les bénéfices, les prix d'achat et de vente, 
                    ainsi que la rentabilité pour une date spécifique.
                </div>
            </a>
            
            <a href="situation" class="option-card">
                <span class="option-icon">📊</span>
                <div class="option-title">Situation des Poissons</div>
                <div class="option-description">
                    Suivez l'évolution du poids des poissons dans un étang 
                    et consultez leur croissance au fil du temps.
                </div>
            </a>
        </div>
        
        <div class="footer">
            <p>&copy; 2026 Système de Gestion de Pisciculture - Version 1.0</p>
        </div>
    </div>
</body>
</html>
