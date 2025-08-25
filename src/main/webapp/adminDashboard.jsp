<%@ page import="com.nrd.jee.services.UtilisateurService" %>
<%@ page import="com.nrd.jee.entities.Utilisateur" %>
<%@ page import="com.nrd.jee.services.VenteService" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Tableau de bord Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script>
    function toggleCaissier(id, btn) {
        $.post('toggleCaissier', {id: id}, function(data) {
            if(data.success) {
                if(data.actif) {
                    $(btn).removeClass('btn-danger').addClass('btn-success').text('Bloquer');
                    $(btn).closest('tr').find('.statut').removeClass('text-danger').addClass('text-success').text('Actif');
                } else {
                    $(btn).removeClass('btn-success').addClass('btn-danger').text('Débloquer');
                    $(btn).closest('tr').find('.statut').removeClass('text-success').addClass('text-danger').text('Bloqué');
                }
            }
        }, 'json');
    }
    </script>
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="text-center text-primary mb-4">Tableau de bord Admin</h2>
    <div class="row mb-4">
        <div class="col-md-4">
            <div class="card text-center">
                <div class="card-body">
                    <h5 class="card-title">Chiffre d'affaires</h5>
                    <% com.nrd.jee.services.VenteService venteService = new com.nrd.jee.services.VenteService();
                       com.nrd.jee.services.MedicamentService medicamentService = new com.nrd.jee.services.MedicamentService(); %>
                    <p class="card-text display-6 text-success"> <%= venteService.getChiffreAffaire() %> € </p>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card text-center">
                <div class="card-body">
                    <h5 class="card-title">Médicaments en stock</h5>
                    <p class="card-text display-6 text-primary"> <%= medicamentService.getNombreMedicamentsEnStock() %> </p>
                    <span class="text-muted">références</span>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card text-center">
                <div class="card-body">
                    <h5 class="card-title">Alertes stock</h5>
                    <% int alertes = medicamentService.getMedicamentsEnRupture().size() + medicamentService.getMedicamentsSousSeuilAlerte().size(); %>
                    <p class="card-text display-6 <%= alertes > 0 ? "text-danger" : "text-success" %>"> <%= alertes %> </p>
                    <span class="text-muted">médicaments</span>
                </div>
            </div>
        </div>
    </div>
    <div class="row mb-4">
        <div class="col-md-12 d-flex align-items-center justify-content-end">
            <a href="#caissiers" class="btn btn-outline-primary">Gestion des caissiers</a>
        </div>
    </div>
    <div id="caissiers" class="form-section mb-4">
        <form action="addCaissier" method="post" class="d-flex gap-2">
            <input type="text" name="username" placeholder="Nom d'utilisateur" required class="form-control">
            <input type="email" name="email" placeholder="Email" required class="form-control">
            <input type="submit" value="Ajouter Caissier" class="btn btn-primary">
        </form>
    </div>
    <table class="table table-bordered table-striped">
        <thead class="table-primary">
        <tr>
            <th>Nom d'utilisateur</th>
            <th>Email</th>
            <th>Statut</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <% UtilisateurService service = new UtilisateurService();
           List<Utilisateur> caissiers = service.findAll();
           for (Utilisateur u : caissiers) {
               if ("caissier".equals(u.getRole())) { %>
        <tr>
            <td><%= u.getUsername() %></td>
            <td><%= u.getEmail() != null ? u.getEmail() : "Non renseigné" %></td>
            <td class="statut <%= u.isActif() ? "text-success" : "text-danger" %>"><%= u.isActif() ? "Actif" : "Bloqué" %></td>
            <td>
                <button type="button" class="btn <%= u.isActif() ? "btn-success" : "btn-danger" %>" onclick="toggleCaissier(<%= u.getId() %>, this)"><%= u.isActif() ? "Bloquer" : "Débloquer" %></button>
            </td>
        </tr>
        <%   }
           } %>
        </tbody>
    </table>
    <form action="logout" method="post" class="mt-4 text-end">
        <input type="submit" value="Déconnexion" class="btn btn-secondary">
    </form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
