package com.nrd.jee;

import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.services.UtilisateurService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.mindrot.jbcrypt.BCrypt;
import java.io.IOException;

@WebServlet(name = "ChangePasswordServlet", urlPatterns = {"/changePassword"})
public class ChangePasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("user");
        if (user != null && newPassword != null && newPassword.equals(confirmPassword)) {
            String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());
            user.setPassword(hashed);
            user.setDoitChangerMdp(false);
            UtilisateurService service = new UtilisateurService();
            service.update(user);
            session.setAttribute("user", user);
            response.sendRedirect("dashboard.jsp");
        } else {
            response.sendRedirect("changePassword.jsp?error=1");
        }
    }
}

