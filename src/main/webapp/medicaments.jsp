<%@ page import="com.nrd.jee.services.MedicamentService" %>
<%@ page import="com.nrd.jee.entities.Medicament" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Médicaments - Pharmacie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Liste des Médicaments</h2>
        <a href="dashboard.jsp" class="btn btn-secondary">Retour</a>
    </div>

    <div class="card">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered">
                    <thead class="table-primary">
                    <tr>
                        <th>Nom</th>
                        <th>Dosage</th>
                        <th>Forme</th>
                        <th>Laboratoire</th>
                        <th>Prix</th>
                        <th>Stock</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        MedicamentService medicamentService = new MedicamentService();
                        List<Medicament> meds = medicamentService.findAll();
                        for(Medicament m : meds) {
                            String rowClass = "";
                            if (m.getStock() == 0) {
                                rowClass = "table-danger";
                            } else if (m.getStock() <= m.getSeuilAlerte()) {
                                rowClass = "table-warning";
                            }
                    %>
                    <tr class="<%= rowClass %>">
                        <td><strong><%= m.getNom() %></strong></td>
                        <td><%= m.getDosage() %></td>
                        <td><%= m.getForme() %></td>
                        <td><%= m.getLaboratoire() %></td>
                        <td><%= String.format("%.2f", m.getPrix()) %> €</td>
                        <td><%= m.getStock() %></td>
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
