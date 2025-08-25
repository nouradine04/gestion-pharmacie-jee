package com.nrd.jee.services;

import com.nrd.jee.entities.Facture;
import com.nrd.jee.entities.Vente;
import com.nrd.jee.utils.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class FactureService {

    public void save(Facture facture) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(facture);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Facture findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Facture.class, id);
        } finally {
            em.close();
        }
    }

    public List<Facture> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT f FROM Facture f", Facture.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Facture facture) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(facture);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Facture f = em.find(Facture.class, id);
            if (f != null) {
                em.remove(f);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Facture> findByVente(Vente vente) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT f FROM Facture f WHERE f.vente = :vente", Facture.class)
                    .setParameter("vente", vente)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Facture genererFacture(Vente vente) {
        Facture facture = new Facture();
        facture.setVente(vente);
        facture.setDetails("Médicament: " + vente.getMedicament().getNom() +
                ", Quantité: " + vente.getQuantite() +
                ", Prix total: " + vente.getPrixTotal());
        facture.setMontant(vente.getPrixTotal());
        facture.setDateFacture(java.time.LocalDateTime.now());
        save(facture);
        return facture;
    }
}
