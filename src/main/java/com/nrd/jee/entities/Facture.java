package com.nrd.jee.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String details;
    private double montant;
    private LocalDateTime dateFacture;

    @ManyToOne
    private Vente vente;

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public LocalDateTime getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDateTime dateFacture) { this.dateFacture = dateFacture; }
    public Vente getVente() { return vente; }
    public void setVente(Vente vente) { this.vente = vente; }
}

