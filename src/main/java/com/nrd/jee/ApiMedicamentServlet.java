package com.nrd.jee;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.services.MedicamentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

@WebServlet(name = "ApiMedicamentServlet", urlPatterns = {"/api/medicaments"})
public class ApiMedicamentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        response.setContentType("application/json");
        JSONObject obj = new JSONObject();

        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                MedicamentService service = new MedicamentService();
                Medicament med = service.findById(id);
                if (med != null) {
                    obj.put("id", med.getId());
                    obj.put("nom", med.getNom());
                    obj.put("prix", med.getPrix());
                    obj.put("stock", med.getStock());
                } else {
                    // Appel API publique open-medicaments.fr avec le bon endpoint
                    try {
                        String apiUrl = "https://open-medicaments.fr/api/v1/medicaments/" + id;
                        URL url = new URL(apiUrl);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        conn.setRequestMethod("GET");
                        conn.setRequestProperty("Accept", "application/json");

                        int status = conn.getResponseCode();
                        if (status == 200) {
                            InputStream is = conn.getInputStream();
                            Scanner s = new Scanner(is).useDelimiter("\\A");
                            String result = s.hasNext() ? s.next() : "";
                            s.close();
                            is.close();

                            JSONObject ext = new JSONObject(result);
                            // Exemple : récupération du nom via "denomination"
                            obj.put("id", ext.optString("codeCIS", ""));
                            obj.put("nom", ext.optString("denomination", "Nom non disponible"));
                            // L'API ne fournit pas de prix ni stock, donc mettre à 0 ou null
                            obj.put("prix", JSONObject.NULL);
                            obj.put("stock", JSONObject.NULL);
                        } else {
                            obj.put("error", "Médicament introuvable dans l'API publique");
                        }
                        conn.disconnect();
                    } catch(Exception ex) {
                        obj.put("error", "Erreur lors de l'appel API publique");
                    }
                }
            } catch (NumberFormatException e) {
                obj.put("error", "ID invalide");
            }
        } else {
            obj.put("error", "ID manquant");
        }
        response.getWriter().write(obj.toString());
    }
}
