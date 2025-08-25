package com.nrd.jee.utils;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(filterName = "SessionFilter", urlPatterns = {"/adminDashboard.jsp", "/dashboard.jsp", "/toggleCaissier", "/addCaissier"})
public class SessionFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }
        Object userObj = session.getAttribute("user");
        String role = null;
        if (userObj instanceof com.nrd.jee.entities.Utilisateur) {
            role = ((com.nrd.jee.entities.Utilisateur) userObj).getRole();
        }
        String uri = req.getRequestURI();
        if (role != null) {
            if (uri.contains("adminDashboard.jsp") && !"admin".equals(role)) {
                res.sendRedirect("dashboard.jsp");
                return;
            }
            if (uri.contains("dashboard.jsp") && !"caissier".equals(role)) {
                res.sendRedirect("adminDashboard.jsp");
                return;
            }
        }
        chain.doFilter(request, response);
    }
}
