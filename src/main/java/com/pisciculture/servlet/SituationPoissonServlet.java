package com.pisciculture.servlet;

import com.pisciculture.dao.EtangDAO;
import com.pisciculture.dao.EvolutionPoidsDAO;
import com.pisciculture.model.Etang;
import com.pisciculture.model.EvolutionPoids;
import com.pisciculture.model.Poisson;
import com.pisciculture.service.PoissonService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SituationPoissonServlet extends HttpServlet {
    private EtangDAO etangDAO;
    private PoissonService poissonService;
    private EvolutionPoidsDAO evolutionPoidsDAO;

    @Override
    public void init() throws ServletException {
        etangDAO = new EtangDAO();
        poissonService = new PoissonService();
        evolutionPoidsDAO = new EvolutionPoidsDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Récupérer la liste des étangs
            List<Etang> etangs = etangDAO.findAll();
            request.setAttribute("etangs", etangs);
            
            request.getRequestDispatcher("/WEB-INF/jsp/situation.jsp").forward(request, response);
            
        } catch (SQLException e) {
            request.setAttribute("erreur", "Erreur lors du chargement des étangs: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/jsp/erreur.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String idEtangStr = request.getParameter("idEtang");
            
            if (idEtangStr == null || idEtangStr.isEmpty()) {
                request.setAttribute("erreur", "Veuillez sélectionner un étang");
                doGet(request, response);
                return;
            }
            
            int idEtang = Integer.parseInt(idEtangStr);
            Etang etang = etangDAO.findById(idEtang);
            
            if (etang == null) {
                request.setAttribute("erreur", "Étang non trouvé");
                doGet(request, response);
                return;
            }
            
            // Récupérer l'évolution des poids pour cet étang
            List<EvolutionPoids> evolutions = evolutionPoidsDAO.findByEtang(idEtang);
            
            // Grouper les évolutions par poisson et par date
            List<SituationPoissonDTO> situations = new ArrayList<>();
            
            for (EvolutionPoids evolution : evolutions) {
                Poisson poisson = evolution.getPoisson();
                if (poisson != null) {
                    SituationPoissonDTO situation = new SituationPoissonDTO();
                    situation.setNomPoisson(poisson.getNom());
                    situation.setRace(poisson.getRace().getNom());
                    situation.setDate(evolution.getDateEvolution());
                    situation.setPoids(evolution.getPoids());
                    situations.add(situation);
                }
            }
            
            // Trier par poisson puis par date
            situations.sort((a, b) -> {
                int compareNom = a.getNomPoisson().compareTo(b.getNomPoisson());
                if (compareNom != 0) return compareNom;
                return a.getDate().compareTo(b.getDate());
            });
            
            // Formatter la date du jour
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
            
            request.setAttribute("etang", etang);
            request.setAttribute("situations", situations);
            request.setAttribute("dateDuJour", LocalDate.now().format(formatter));
            request.setAttribute("situationAffichee", true);
            
            // Recharger la liste des étangs pour le formulaire
            List<Etang> etangs = etangDAO.findAll();
            request.setAttribute("etangs", etangs);
            
            request.getRequestDispatcher("/WEB-INF/jsp/situation.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "Format d'identifiant d'étang invalide");
            doGet(request, response);
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors de l'affichage de la situation: " + e.getMessage());
            doGet(request, response);
        }
    }
    
    // Classe interne pour transporter les données à la JSP
    public static class SituationPoissonDTO {
        private String nomPoisson;
        private String race;
        private LocalDate date;
        private double poids;
        
        // Getters et Setters
        public String getNomPoisson() { return nomPoisson; }
        public void setNomPoisson(String nomPoisson) { this.nomPoisson = nomPoisson; }
        
        public String getRace() { return race; }
        public void setRace(String race) { this.race = race; }
        
        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }
        
        public double getPoids() { return poids; }
        public void setPoids(double poids) { this.poids = poids; }
        
        public String getDateFormatee() {
            if (date != null) {
                return date.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));
            }
            return "";
        }
    }
}
