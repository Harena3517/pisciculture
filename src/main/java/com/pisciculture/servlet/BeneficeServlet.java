package com.pisciculture.servlet;

import com.pisciculture.service.BilanService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BeneficeServlet extends HttpServlet {
    private BilanService bilanService;

    @Override
    public void init() throws ServletException {
        bilanService = new BilanService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Définir la date du jour comme date par défaut
        request.setAttribute("dateDuJour", LocalDate.now().toString());
        request.getRequestDispatcher("/WEB-INF/jsp/benefice.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String dateStr = request.getParameter("date");
            
            if (dateStr == null || dateStr.isEmpty()) {
                request.setAttribute("erreur", "Veuillez sélectionner une date");
                doGet(request, response);
                return;
            }
            
            LocalDate date = LocalDate.parse(dateStr);
            
            // Calculer les différentes valeurs financières
            double valeurPoissons = bilanService.calculerValeurPoissons(date);
            double coutAchatPoissons = bilanService.calculerCoutAchatPoissons(date);
            double coutAliments = bilanService.calculerCoutAliments(date);
            double benefice = bilanService.calculerBenefice(date);
            
            // Calculer la rentabilité
            double coutTotal = coutAchatPoissons + coutAliments;
            double rentabilite = 0;
            if (coutTotal > 0) {
                rentabilite = (benefice / coutTotal) * 100;
            }
            
            // Formatter la date pour l'affichage
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
            String dateFormatee = date.format(formatter);
            
            // Passer les résultats à la JSP
            request.setAttribute("date", dateFormatee);
            request.setAttribute("dateOriginal", dateStr);
            request.setAttribute("valeurPoissons", valeurPoissons);
            request.setAttribute("coutAchatPoissons", coutAchatPoissons);
            request.setAttribute("coutAliments", coutAliments);
            request.setAttribute("coutTotal", coutTotal);
            request.setAttribute("benefice", benefice);
            request.setAttribute("rentabilite", rentabilite);
            request.setAttribute("calculEffectue", true);
            
            request.getRequestDispatcher("/WEB-INF/jsp/benefice.jsp").forward(request, response);
            
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors du calcul des bénéfices: " + e.getMessage());
            doGet(request, response);
        }
    }
}
