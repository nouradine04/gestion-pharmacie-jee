<%@ page import="com.nrd.jee.services.VenteService" %>
<%@ page import="com.nrd.jee.entities.Vente" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Historique des Ventes - Pharmacie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Historique des Ventes</h2>
        <a href="dashboard.jsp" class="btn btn-secondary">Retour</a>
    </div>

    <div class="card">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead class="table-primary">
                    <tr>
                        <th>ID</th>
                        <th>Date</th>
                        <th>Médicament</th>
                        <th>Quantité</th>
                        <th>Prix Total</th>
                        <th>Paiement</th>
                        <th>Caissier</th>
                        <th>Statut</th>
                        <th>Action</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        VenteService venteService = new VenteService();
                        List<Vente> ventes = venteService.findAll();
                        for(Vente v : ventes) {
                    %>
                    <tr>
                        <td><%= v.getId() %></td>
                        <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(v.getDateVente()) %></td>
                        <td><%= v.getMedicament().getNom() %></td>
                        <td><%= v.getQuantite() %></td>
                        <td><%= String.format("%.2f", v.getPrixTotal()) %> €</td>
                        <td><%= v.getPaiement() %></td>
                        <td><%= v.getCaissier() != null ? v.getCaissier().getUsername() : "-" %></td>
                        <td><%= "Annulée".equals(v.getPaiement()) ? "Annulée" : "Confirmée" %></td>
                        <td>
                            <% if (!"Annulée".equals(v.getPaiement())) { %>
                            <form action="annulerVente" method="post" style="display:inline;">
                                <input type="hidden" name="venteId" value="<%= v.getId() %>" />
                                <button type="submit" class="btn btn-sm btn-outline-danger" onclick="return confirm('Annuler cette vente ?');">
                                    Annuler
                                </button>
                            </form>
                            <% } %>
                        </td>
                    </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
