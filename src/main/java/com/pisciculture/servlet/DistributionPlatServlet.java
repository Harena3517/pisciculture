package com.pisciculture.servlet;

import com.pisciculture.dao.AlimentDAO;
import com.pisciculture.dao.EtangDAO;
import com.pisciculture.dao.PlatDAO;
import com.pisciculture.model.Aliment;
import com.pisciculture.model.Etang;
import com.pisciculture.model.Plat;
import com.pisciculture.service.CroissanceService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class DistributionPlatServlet extends HttpServlet {
    private AlimentDAO alimentDAO;
    private PlatDAO platDAO;
    private EtangDAO etangDAO;
    private CroissanceService croissanceService;

    @Override
    public void init() throws ServletException {
        alimentDAO = new AlimentDAO();
        platDAO = new PlatDAO();
        etangDAO = new EtangDAO();
        croissanceService = new CroissanceService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Récupérer la liste des aliments disponibles
            List<Aliment> aliments = alimentDAO.findAll();
            request.setAttribute("aliments", aliments);
            
            // Récupérer la liste des étangs
            List<Etang> etangs = etangDAO.findAll();
            request.setAttribute("etangs", etangs);
            
            // Définir la date du jour comme date par défaut
            request.setAttribute("dateDuJour", LocalDate.now().toString());
            
            request.getRequestDispatcher("/WEB-INF/jsp/distribution.jsp").forward(request, response);
            
        } catch (SQLException e) {
            request.setAttribute("erreur", "Erreur lors du chargement des données: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/erreur.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Récupérer les paramètres du formulaire
            String dateStr = request.getParameter("date");
            String idEtangStr = request.getParameter("idEtang");
            
            if (dateStr == null || dateStr.isEmpty() || idEtangStr == null || idEtangStr.isEmpty()) {
                request.setAttribute("erreur", "Veuillez remplir tous les champs obligatoires");
                doGet(request, response);
                return;
            }
            
            LocalDate date = LocalDate.parse(dateStr);
            int idEtang = Integer.parseInt(idEtangStr);
            
            // Parcourir les plats sélectionnés
            String[] idsAliments = request.getParameterValues("idAliment");
            String[] quantites = request.getParameterValues("quantite");
            
            if (idsAliments == null || quantites == null) {
                request.setAttribute("erreur", "Veuillez sélectionner au moins un plat");
                doGet(request, response);
                return;
            }
            
            int platsDistribues = 0;
            StringBuilder erreursStock = new StringBuilder();
            
            for (int i = 0; i < idsAliments.length; i++) {
                if (quantites[i] != null && !quantites[i].isEmpty()) {
                    int idAliment = Integer.parseInt(idsAliments[i]);
                    double quantite = Double.parseDouble(quantites[i]);
                    
                    if (quantite > 0) {
                        // Vérifier le poids disponible dans t_plat
                        double poidsDisponible = platDAO.getPoidsTotalDisponible(idAliment);
                        
                        if (poidsDisponible >= quantite) {
                            // Créer le plat
                            Plat plat = new Plat();
                            plat.setIdAliment(idAliment);
                            plat.setPoids(quantite);
                            
                            // Insérer le plat dans la base de données
                            platDAO.insert(plat);
                            
                            // Associer le plat à l'étang et à la date
                            platDAO.insertPlatDonne(plat.getId(), date, idEtang);
                            
                            // Consommer le poids du stock existant
                            platDAO.consommerPoids(idAliment, quantite);
                            
                            platsDistribues++;
                        } else {
                            Aliment aliment = alimentDAO.findById(idAliment);
                            if (erreursStock.length() > 0) {
                                erreursStock.append(", ");
                            }
                            erreursStock.append(aliment.getNom())
                                       .append(" (demandé: ")
                                       .append(quantite)
                                       .append("g, disponible: ")
                                       .append(poidsDisponible)
                                       .append("g)");
                        }
                    }
                }
            }
            
            if (platsDistribues > 0) {
                // Calculer l'évolution des poissons après la distribution
                try {
                    croissanceService.calculerEvolutionEtang(idEtang, date);
                    String messageBase = "Distribution réussie: " + platsDistribues + " plat(s) distribué(s) et évolution calculée";
                    
                    if (erreursStock.length() > 0) {
                        request.setAttribute("message", messageBase + ". Poids insuffisant pour: " + erreursStock.toString());
                    } else {
                        request.setAttribute("message", messageBase);
                    }
                } catch (SQLException e) {
                    String messageBase = "Distribution réussie: " + platsDistribues + " plat(s) distribué(s)";
                    if (erreursStock.length() > 0) {
                        messageBase += ". Poids insuffisant pour: " + erreursStock.toString();
                    }
                    request.setAttribute("message", messageBase + ". Attention: erreur lors du calcul de l'évolution: " + e.getMessage());
                }
            } else if (erreursStock.length() > 0) {
                request.setAttribute("erreur", "Aucun plat distribué. Poids insuffisant pour: " + erreursStock.toString());
            } else {
                request.setAttribute("erreur", "Aucun plat n'a été distribué (quantités invalides)");
            }
            
            // Recharger les données pour le formulaire
            doGet(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "Format de nombre invalide");
            doGet(request, response);
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors de la distribution: " + e.getMessage());
            doGet(request, response);
        }
    }
}
