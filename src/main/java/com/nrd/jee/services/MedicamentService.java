package com.nrd.jee.services;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.utils.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MedicamentService {

    public void save(Medicament medicament) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(medicament);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Medicament> getMedicamentsFromJson() {
        List<Medicament> medicaments = new ArrayList<>();
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("medicaments.json");
            if (is == null) throw new RuntimeException("Fichier medicaments.json introuvable");
            Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name());
            String jsonText = scanner.useDelimiter("\\A").next();
            scanner.close();

            JSONArray arr = new JSONArray(jsonText);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                Medicament m = new Medicament();
                m.setId(obj.getLong("id"));
                m.setNom(obj.getString("nom"));
                m.setPrincipesActifs(obj.getString("principesActifs"));
                m.setDosage(obj.getString("dosage"));
                m.setForme(obj.getString("forme"));
                m.setPrix(obj.getDouble("prix"));
                m.setStock(obj.getInt("stock"));
                m.setSeuilAlerte(obj.getInt("seuilAlerte"));
                m.setDateExpiration(LocalDate.parse(obj.getString("dateExpiration")));
                m.setLaboratoire(obj.getString("laboratoire"));
                m.setCategorie(obj.getString("categorie"));
                medicaments.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return medicaments;
    }

    public Medicament findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Medicament.class, id);
        } finally {
            em.close();
        }
    }

    public List<Medicament> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT m FROM Medicament m", Medicament.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Medicament medicament) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(medicament);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Medicament m = em.find(Medicament.class, id);
            if (m != null) {
                em.remove(m);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Medicament findByNom(String nom) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Medicament> list = em.createQuery("SELECT m FROM Medicament m WHERE m.nom = :nom", Medicament.class)
                    .setParameter("nom", nom)
                    .getResultList();
            return list.isEmpty() ? null : list.get(0);
        } finally {
            em.close();
        }
    }

    public List<Medicament> getMedicamentsEnRupture() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT m FROM Medicament m WHERE m.stock = 0", Medicament.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Medicament> getMedicamentsSousSeuilAlerte() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT m FROM Medicament m WHERE m.stock > 0 AND m.stock <= m.seuilAlerte", Medicament.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public int getNombreMedicamentsEnStock() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(m) FROM Medicament m WHERE m.stock > 0", Long.class)
                    .getSingleResult().intValue();
        } finally {
            em.close();
        }
    }

    // Exemple récupération via API externe
    public List<Medicament> getMedicamentsFromApi() {
        List<Medicament> medicaments = new ArrayList<>();
        try {
            URL url = new URL("https://open-medicaments.fr/api/medicaments"); // Remplacer par API réelle
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            conn.disconnect();

            JSONArray arr = new JSONArray(content.toString());
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                Medicament m = new Medicament();
                m.setNom(obj.optString("denomination"));
                // Ajouter d'autres champs si besoin
                medicaments.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return medicaments;
    }
}
