<%@ page import="com.nrd.jee.services.MedicamentService" %>
<%@ page import="com.nrd.jee.entities.Medicament" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard Caissier - Pharmacie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Dashboard Caissier</h2>
        <div>
            <span class="me-3">Bonjour <strong><%= ((com.nrd.jee.entities.Utilisateur)session.getAttribute("user")).getUsername() %></strong></span>
            <form action="logout" method="post" style="display:inline;">
                <button class="btn btn-outline-secondary btn-sm">Déconnexion</button>
            </form>
        </div>
    </div>

    <%-- Alertes de stock --%>
    <%
        MedicamentService medicamentService = new MedicamentService();
        List<Medicament> medsEnRupture = medicamentService.getMedicamentsEnRupture();
        List<Medicament> medsSousSeuilAlerte = medicamentService.getMedicamentsSousSeuilAlerte();
        
        if (!medsEnRupture.isEmpty() || !medsSousSeuilAlerte.isEmpty()) {
    %>
    <div class="alert alert-warning alert-dismissible fade show mb-4">
        <h5 class="alert-heading">Alertes de Stock</h5>
        <% if (!medsEnRupture.isEmpty()) { %>
        <p><strong>Médicaments en rupture de stock (<%= medsEnRupture.size() %>) :</strong></p>
        <ul class="mb-2">
            <% for (Medicament m : medsEnRupture) { %>
            <li><strong><%= m.getNom() %></strong> - <%= m.getDosage() %> (Stock: 0)</li>
            <% } %>
        </ul>
        <% } %>
        <% if (!medsSousSeuilAlerte.isEmpty()) { %>
        <p><strong>Médicaments sous seuil d'alerte (<%= medsSousSeuilAlerte.size() %>) :</strong></p>
        <ul class="mb-0">
            <% for (Medicament m : medsSousSeuilAlerte) { %>
            <li><strong><%= m.getNom() %></strong> - <%= m.getDosage() %> (Stock: <%= m.getStock() %>, Seuil: <%= m.getSeuilAlerte() %>)</li>
            <% } %>
        </ul>
        <% } %>
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
    <% } %>

    <!-- Navigation simple -->
    <div class="d-grid gap-2">
        <a href="ventes.jsp" class="btn btn-primary btn-lg">Nouvelle Vente</a>
        <a href="medicaments.jsp" class="btn btn-info btn-lg">Médicaments</a>
        <a href="stock.jsp" class="btn btn-warning btn-lg">Recharger Stock</a>
        <a href="historique-ventes.jsp" class="btn btn-success btn-lg">Historique Ventes</a>
        <a href="mouvements.jsp" class="btn btn-secondary btn-lg">Mouvements Stock</a>
        <a href="changePassword.jsp" class="btn btn-dark btn-lg">Changer Mot de Passe</a>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>