package com.nrd.jee;

import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.services.UtilisateurService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Properties;
//import javax.mail.*;
//import javax.mail.internet.*;

@WebServlet(name = "AddCaissierServlet", urlPatterns = {"/addCaissier"})
public class AddCaissierServlet extends HttpServlet {
    private String generatePassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom rnd = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) sb.append(chars.charAt(rnd.nextInt(chars.length())));
        return sb.toString();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String tempPassword = generatePassword(8);
        String hashedPassword = org.mindrot.jbcrypt.BCrypt.hashpw(tempPassword, org.mindrot.jbcrypt.BCrypt.gensalt());
        Utilisateur caissier = new Utilisateur();
        caissier.setUsername(username);
        caissier.setEmail(email);
        caissier.setPassword(hashedPassword);
        caissier.setRole("caissier");
        caissier.setActif(true);
        caissier.setDoitChangerMdp(true);
        UtilisateurService service = new UtilisateurService();
        service.save(caissier);

        response.sendRedirect("adminDashboard.jsp");
    }
}
