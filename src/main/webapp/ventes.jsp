<%@ page import="com.nrd.jee.services.MedicamentService" %>
<%@ page import="com.nrd.jee.entities.Medicament" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Nouvelle Vente - Pharmacie</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Nouvelle Vente</h2>
        <a href="dashboard.jsp" class="btn btn-secondary">Retour</a>
    </div>

    <div class="card">
        <div class="card-body">
            <form action="vente" method="post" class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">Médicament :</label>
                    <select name="medicament" class="form-select" id="medicamentSelect" required>
                        <option value="">-- Choisir un médicament --</option>
                        <%
                            MedicamentService medicamentService = new MedicamentService();
                            List<Medicament> meds = medicamentService.findAll();
                            for(Medicament m : meds) {
                                if (m.getStock() > 0) {
                        %>
                        <option value="<%= m.getId() %>" data-stock="<%= m.getStock() %>" data-prix="<%= m.getPrix() %>">
                            <%= m.getNom() %> - <%= m.getDosage() %> (<%= m.getStock() %> en stock)
                        </option>
                        <%      }
                        }
                        %>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Quantité :</label>
                    <input type="number" name="quantite" min="1" class="form-control" required id="quantiteInput">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Mode de paiement :</label>
                    <select name="paiement" class="form-select" required>
                        <option value="">-- Choisir --</option>
                        <option value="cash">Espèces</option>
                        <option value="mobile">Mobile Money</option>
                        <option value="carte">Carte bancaire</option>
                    </select>
                </div>
                <div class="col-12">
                    <button type="submit" class="btn btn-success">
                        Confirmer la vente
                    </button>
                </div>
            </form>
            <div class="mt-3" id="venteInfos"></div>
        </div>
    </div>
</div>

<script>
    $(function(){
        function updateInfos() {
            var selected = $("#medicamentSelect option:selected");
            var stock = selected.data("stock");
            var prix = selected.data("prix");
            var quantite = parseInt($("#quantiteInput").val()) || 0;

        }
        $("#medicamentSelect, #quantiteInput").on("change keyup", updateInfos);
    });
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
