package com.nrd.jee.entities;

import jakarta.persistence.*;

@Entity
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String password;
    private String role; // "admin" ou "caissier"
    private boolean actif = true; // true = actif, false = bloqué
    private boolean doitChangerMdp = true; // true = doit changer le mot de passe à la première connexion

    // Getters et setters
    public Long getId() { return id; }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
    public boolean isDoitChangerMdp() { return doitChangerMdp; }
    public void setDoitChangerMdp(boolean doitChangerMdp) { this.doitChangerMdp = doitChangerMdp; }
}
