package com.nrd.jee;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.entities.MouvementStock;
import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.services.MedicamentService;
import com.nrd.jee.services.MouvementStockService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;

@WebServlet(name = "StockServlet", urlPatterns = {"/stock"})
public class StockServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Long medicamentId = Long.parseLong(request.getParameter("medicament"));
            int quantiteAjoutee = Integer.parseInt(request.getParameter("quantite"));

            MedicamentService medicamentService = new MedicamentService();
            Medicament medicament = medicamentService.findById(medicamentId);

            if (medicament != null && quantiteAjoutee > 0) {
                // Ajout au stock existant
                medicament.setStock(medicament.getStock() + quantiteAjoutee);
                medicamentService.update(medicament);

                // Mouvement de stock ENTREE
                HttpSession session = request.getSession(false);
                Utilisateur user = (Utilisateur) (session != null ? session.getAttribute("user") : null);
                MouvementStock mouvement = new MouvementStock();
                mouvement.setMedicament(medicament);
                mouvement.setQuantite(quantiteAjoutee);
                mouvement.setType("ENTREE");
                mouvement.setMotif("Réapprovisionnement");
                mouvement.setDateMouvement(new Date());
                mouvement.setUtilisateur(user);
                MouvementStockService mouvementService = new MouvementStockService();
                mouvementService.save(mouvement);

                response.sendRedirect("dashboard.jsp?success=stock#stock");
            } else {
                response.sendRedirect("dashboard.jsp?error=stock#stock");
            }
        } catch (Exception e) {
            response.sendRedirect("dashboard.jsp?error=stock#stock");
        }
    }
}

