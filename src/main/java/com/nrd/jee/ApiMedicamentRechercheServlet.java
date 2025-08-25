package com.nrd.jee;


import com.nrd.jee.entities.Medicament;
import com.nrd.jee.services.MedicamentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

@WebServlet(name = "ApiMedicamentSearchServlet", urlPatterns = {"/api/medicaments/search"})
public class ApiMedicamentRechercheServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nom = request.getParameter("nom");
        response.setContentType("application/json;charset=UTF-8");
        JSONObject resultJson = new JSONObject();

        if (nom == null || nom.trim().isEmpty()) {
            resultJson.put("error", "Le paramètre 'nom' est obligatoire.");
            response.getWriter().write(resultJson.toString());
            return;
        }

        try {
            String query = URLEncoder.encode(nom.trim(), StandardCharsets.UTF_8);
            String apiUrl = "https://open-medicaments.fr/api/v1/medicaments?query=" + query;

            HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) content.append(line);
                in.close();

                JSONArray apiResult = new JSONArray(content.toString());
                resultJson.put("medicaments", apiResult);
            } else {
                resultJson.put("error", "Erreur API externe, code : " + conn.getResponseCode());
            }
            conn.disconnect();

        } catch (Exception e) {
            resultJson.put("error", "Erreur interne : " + e.getMessage());
        }

        response.getWriter().write(resultJson.toString());
    }
}
