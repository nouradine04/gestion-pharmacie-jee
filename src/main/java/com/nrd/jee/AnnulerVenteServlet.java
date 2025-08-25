package com.nrd.jee;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.entities.Vente;
import com.nrd.jee.entities.MouvementStock;
import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.services.MedicamentService;
import com.nrd.jee.services.VenteService;
import com.nrd.jee.services.MouvementStockService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;

@WebServlet(name = "AnnulerVenteServlet", urlPatterns = {"/annulerVente"})
public class AnnulerVenteServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Long venteId = Long.parseLong(request.getParameter("venteId"));
            VenteService venteService = new VenteService();
            MedicamentService medicamentService = new MedicamentService();
            MouvementStockService mouvementService = new MouvementStockService();

            Vente vente = venteService.findById(venteId);
            if (vente != null && (vente.getPaiement() == null || !"Annulée".equals(vente.getPaiement()))) {
                Medicament medicament = vente.getMedicament();
                // Réajuster le stock
                medicament.setStock(medicament.getStock() + vente.getQuantite());
                medicamentService.update(medicament);

                // Mettre à jour le paiement de la vente pour indiquer l'annulation
                vente.setPaiement("Annulée");
                venteService.update(vente);

                // Mouvement de stock ANNULATION
                HttpSession session = request.getSession(false);
                Utilisateur user = (Utilisateur) (session != null ? session.getAttribute("user") : null);
                MouvementStock mouvement = new MouvementStock();
                mouvement.setMedicament(medicament);
                mouvement.setQuantite(vente.getQuantite());
                mouvement.setType("ANNULATION");
                mouvement.setMotif("Annulation de vente");
                mouvement.setDateMouvement(new Date());
                mouvement.setUtilisateur(user);
                mouvementService.save(mouvement);

                // Redirection correcte vers l'accueil ou l'onglet ventes
                request.getRequestDispatcher("dashboard.jsp#accueil").forward(request, response);
            } else {
                request.getRequestDispatcher("dashboard.jsp?error=annulation#accueil").forward(request, response);
            }
        } catch (Exception e) {
            response.sendRedirect("dashboard.jsp?error=annulation#accueil");
        }
    }
}
