<%@ page import="com.nrd.jee.services.MouvementStockService" %>
<%@ page import="com.nrd.jee.entities.MouvementStock" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mouvements de Stock</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="mb-0">Historique des Mouvements de Stock</h3>
        <a href="dashboard.jsp" class="btn btn-outline-secondary btn-sm">Retour</a>
    </div>

    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered align-middle text-center">
                    <thead class="table-light">
                    <tr>
                        <th>Date</th>
                        <th>Médicament</th>
                        <th>Quantité</th>
                        <th>Type</th>
                        <th>Motif</th>
                        <th>Utilisateur</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        MouvementStockService mouvementService = new MouvementStockService();
                        List<MouvementStock> mouvements = mouvementService.findAll();
                        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm");
                        for (MouvementStock m : mouvements) {
                    %>
                    <tr>
                        <td><%= sdf.format(m.getDateMouvement()) %></td>
                        <td>
                            <strong><%= m.getMedicament().getNom() %></strong><br>
                            <small class="text-muted"><%= m.getMedicament().getDosage() %></small>
                        </td>
                        <td>
                                <span class="<%= "VENTE".equals(m.getType()) ? "text-danger" : "text-success" %>">
                                    <%= "VENTE".equals(m.getType()) ? "-" : "+" %><%= m.getQuantite() %>
                                </span>
                        </td>
                        <td>
                                <span class="badge
                                    <%= "VENTE".equals(m.getType()) ? "bg-danger" :
                                         "ENTREE".equals(m.getType()) ? "bg-success" : "bg-secondary" %>">
                                    <%= m.getType() %>
                                </span>
                        </td>
                        <td><%= m.getMotif() != null ? m.getMotif() : "-" %></td>
                        <td><%= m.getUtilisateur() != null ? m.getUtilisateur().getUsername() : "Système" %></td>
                    </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
