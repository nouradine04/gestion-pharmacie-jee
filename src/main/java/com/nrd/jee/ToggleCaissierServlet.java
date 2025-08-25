package com.nrd.jee;

import com.nrd.jee.services.UtilisateurService;
import com.nrd.jee.entities.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.json.JSONObject;

@WebServlet(name = "ToggleCaissierServlet", urlPatterns = {"/toggleCaissier"})
public class ToggleCaissierServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        Long id = Long.parseLong(request.getParameter("id"));
        UtilisateurService service = new UtilisateurService();
        Utilisateur caissier = service.findById(id);
        boolean success = false;
        boolean actif = false;
        if (caissier != null && "caissier".equals(caissier.getRole())) {
            caissier.setActif(!caissier.isActif());
            service.update(caissier);
            success = true;
            actif = caissier.isActif();
        }
        JSONObject obj = new JSONObject();
        obj.put("success", success);
        obj.put("actif", actif);
        response.getWriter().write(obj.toString());
    }
}
