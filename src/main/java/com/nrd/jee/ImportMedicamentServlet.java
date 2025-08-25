package com.nrd.jee;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.services.MedicamentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.json.JSONObject;
import java.io.IOException;

@WebServlet(name = "ImportMedicamentServlet", urlPatterns = {"/importMedicament"})
public class ImportMedicamentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String codeCIS = request.getParameter("codeCIS");
        response.setContentType("application/json;charset=UTF-8");
        JSONObject obj = new JSONObject();

        if (codeCIS == null || codeCIS.trim().isEmpty()) {
            obj.put("success", false);
            obj.put("error", "Paramètre 'codeCIS' manquant");
            response.getWriter().write(obj.toString());
            return;
        }

        try {
            String apiUrl = "https://open-medicaments.fr/api/v1/medicaments/" + codeCIS;
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection) new java.net.URL(apiUrl).openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == 200) {
                try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(conn.getInputStream()))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = in.readLine()) != null) {
                        sb.append(line);
                    }
                    JSONObject apiMed = new JSONObject(sb.toString());

                    String nom = apiMed.optString("denomination", "Nom inconnu");

                    Medicament med = new Medicament();
                    med.setNom(nom);
                    med.setPrix(0.0);    // Pas de prix dispo dans l'API
                    med.setStock(0);     // Stock à 0 par défaut

                    MedicamentService service = new MedicamentService();
                    service.save(med);

                    obj.put("success", true);
                    obj.put("message", "Médicament importé : " + nom);
                }
            } else {
                obj.put("success", false);
                obj.put("error", "Médicament non trouvé, code HTTP : " + conn.getResponseCode());
            }
            conn.disconnect();

        } catch (Exception e) {
            obj.put("success", false);
            obj.put("error", "Erreur interne : " + e.getMessage());
        }

        response.getWriter().write(obj.toString());
    }
}
