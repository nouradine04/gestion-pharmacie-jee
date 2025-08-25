package com.nrd.jee.services;

import com.nrd.jee.entities.Medicament;
import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.entities.Vente;
import com.nrd.jee.utils.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class VenteService {

    public void save(Vente vente) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(vente);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Vente findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Vente.class, id);
        } finally {
            em.close();
        }
    }

    public List<Vente> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT v FROM Vente v", Vente.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Vente vente) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(vente);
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
            Vente v = em.find(Vente.class, id);
            if (v != null) {
                em.remove(v);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Vente> findByCaissier(Utilisateur caissier) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT v FROM Vente v WHERE v.caissier = :caissier", Vente.class)
                    .setParameter("caissier", caissier)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Vente> findByMedicament(Medicament medicament) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT v FROM Vente v WHERE v.medicament = :medicament", Vente.class)
                    .setParameter("medicament", medicament)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public double getChiffreAffaire() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Double total = em.createQuery("SELECT SUM(v.prixTotal) FROM Vente v", Double.class)
                    .getSingleResult();
            return total != null ? total : 0.0;
        } finally {
            em.close();
        }
    }
}
