package com.nrd.jee;

import java.io.*;

import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.services.UtilisateurService;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

//        Utilisateur candidatDto = new Utilisateur();
//        candidatDto.setUsername("nouradine");
//        candidatDto.setPassword("passer");
//        candidatDto.setRole("admin");
//        candidatDto.setEmail("admin@gmail.com");
//        candidatDto.setDoitChangerMdp(false);
//        candidatDto.setActif(true);
//        UtilisateurService service = new UtilisateurService();
//        service.save(candidatDto);
//
//        Utilisateur candidatDto1 = new Utilisateur();
//        candidatDto1.setUsername("adam");
//        candidatDto1.setPassword("passer");
//        candidatDto1.setRole("caissier");
//        candidatDto1.setEmail("nourad23seid@gmail.com");
//        candidatDto1.setDoitChangerMdp(true);
//        candidatDto1.setActif(true);
//        UtilisateurService service1 = new UtilisateurService();
//        service1.save(candidatDto1);
//
//        Utilisateur candidatDto2 = new Utilisateur();
//        candidatDto2.setUsername("diop");
//        candidatDto2.setPassword("passer");
//        candidatDto2.setRole("caissier");
//        candidatDto2.setEmail("diop@gmail.com");
//        candidatDto2.setDoitChangerMdp(true);
//        candidatDto2.setActif(false);
//        UtilisateurService service2 = new UtilisateurService();
//        service2.save(candidatDto2);
//
//
//        // Migration Medicament
//        com.nrd.jee.entities.Medicament med = new com.nrd.jee.entities.Medicament();
//        med.setNom("TestMedicament");
//        med.setDosage("500mg");
//        med.setForme("Comprimé");
//        med.setPrix(100.0);
//        med.setStock(10);
//        med.setSeuilAlerte(5);
//        med.setLaboratoire("TestLab");
//        med.setCategorie("Antalgique");
//        med.setPrincipesActifs("Paracétamol");
//        med.setDateExpiration(java.time.LocalDate.now().plusYears(1));
//        com.nrd.jee.services.MedicamentService medService = new com.nrd.jee.services.MedicamentService();
//        medService.save(med);
//
//        // Migration Vente
//        com.nrd.jee.entities.Vente vente = new com.nrd.jee.entities.Vente();
//        vente.setMedicament(med);
//        vente.setQuantite(1);
//        vente.setPrixTotal(100.0);
//        vente.setDateVente(new java.util.Date());
//        vente.setCaissier(null); // à remplacer par un utilisateur existant si besoin
//        vente.setPaiement("cash");
//        com.nrd.jee.services.VenteService venteService = new com.nrd.jee.services.VenteService();
//        venteService.save(vente);
//
//        Utilisateur adam = service1.findByUsername("adam");
//
//        // Migration MouvementStock
//        com.nrd.jee.entities.MouvementStock mouvement = new com.nrd.jee.entities.MouvementStock();
//        mouvement.setMedicament(med);
//        mouvement.setQuantite(5);
//        mouvement.setType("ENTREE");
//        mouvement.setMotif("Test entrée");
//        mouvement.setDateMouvement(new java.util.Date());
//        mouvement.setUtilisateur(adam); // à remplacer par un utilisateur existant si besoin
//        com.nrd.jee.services.MouvementStockService mouvementService = new com.nrd.jee.services.MouvementStockService();
//        mouvementService.save(mouvement);

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");
    }

    public void destroy() {
    }
}