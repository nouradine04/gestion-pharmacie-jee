package com.nrd.jee;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.entities.Vente;
import com.nrd.jee.entities.MouvementStock;
import com.nrd.jee.services.MedicamentService;
import com.nrd.jee.services.VenteService;
import com.nrd.jee.services.MouvementStockService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Date;

@WebServlet(name = "VenteServlet", urlPatterns = {"/vente"})
public class VenteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        try {
            String medicamentIdStr = request.getParameter("medicament");
            String quantiteStr = request.getParameter("quantite");
            String paiement = request.getParameter("paiement");

            if (medicamentIdStr == null || medicamentIdStr.trim().isEmpty()) {
                request.getSession().setAttribute("alerteStock", "Veuillez sélectionner un médicament.");
                response.sendRedirect("ventes.jsp");
                return;
            }

            if (quantiteStr == null || quantiteStr.trim().isEmpty()) {
                request.getSession().setAttribute("alerteStock", "Veuillez saisir une quantité.");
                response.sendRedirect("ventes.jsp");
                return;
            }

            if (paiement == null || paiement.trim().isEmpty()) {
                request.getSession().setAttribute("alerteStock", "Veuillez sélectionner un mode de paiement.");
                response.sendRedirect("ventes.jsp");
                return;
            }
            //medicament seuil
            Long medicamentId = Long.parseLong(medicamentIdStr);
            int quantite = Integer.parseInt(quantiteStr);

            if (quantite <= 0) {
                request.getSession().setAttribute("alerteStock", "La quantité doit être supérieure à 0.");
                response.sendRedirect("ventes.jsp");
                return;
            }

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Utilisateur caissier = (Utilisateur) session.getAttribute("user");

            MedicamentService medicamentService = new MedicamentService();
            VenteService venteService = new VenteService();
            MouvementStockService mouvementService = new MouvementStockService();

            Medicament medicament = medicamentService.findById(medicamentId);

            if (medicament == null) {
                request.getSession().setAttribute("alerteStock", "Médicament introuvable.");
                response.sendRedirect("ventes.jsp");
                return;
            }

            if (medicament.getStock() < quantite) {
                request.getSession().setAttribute("alerteStock",
                        String.format("Stock insuffisant pour le médicament '%s'. Stock disponible: %d, quantité demandée: %d",
                                medicament.getNom(), medicament.getStock(), quantite));
                response.sendRedirect("ventes.jsp");
                return;
            }

            double prixTotal = medicament.getPrix() * quantite;

            Vente vente = new Vente();
            vente.setMedicament(medicament);
            vente.setQuantite(quantite);
            vente.setPrixTotal(prixTotal);
            vente.setDateVente(new Date());
            vente.setCaissier(caissier);
            vente.setPaiement(paiement);

            venteService.save(vente);

            medicament.setStock(medicament.getStock() - quantite);
            medicamentService.update(medicament);

            MouvementStock mouvement = new MouvementStock();
            mouvement.setMedicament(medicament);
            mouvement.setQuantite(quantite);
            mouvement.setType("VENTE");
            mouvement.setMotif("Vente ID: " + vente.getId());
            mouvement.setDateMouvement(new Date());
            mouvement.setUtilisateur(caissier);
            mouvementService.save(mouvement);

            if (medicament.getStock() < medicament.getSeuilAlerte()) {
                request.getSession().setAttribute("alerteStock",
                        String.format("Attention : le stock du médicament '%s' est faible (%d unités restantes). Seuil d'alerte: %d",
                                medicament.getNom(), medicament.getStock(), medicament.getSeuilAlerte()));
            }

            request.getSession().setAttribute("alerteStock",
                    String.format("Vente réalisée avec succès ! Facture N°%d - Total: %.2f €",
                            vente.getId(), prixTotal));

            response.sendRedirect("historique-ventes.jsp");

        } catch (NumberFormatException e) {
            e.printStackTrace();
            request.getSession().setAttribute("alerteStock", "Erreur dans les données saisies. Vérifiez les valeurs numériques.");
            response.sendRedirect("ventes.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("alerteStock", "Une erreur inattendue s'est produite lors de la vente: " + e.getMessage());
            response.sendRedirect("ventes.jsp");
        }
    }
}
