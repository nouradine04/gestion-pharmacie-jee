package com.nrd.jee.services;

import com.nrd.jee.entities.MouvementStock;
import com.nrd.jee.utils.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class MouvementStockService {

    public void save(MouvementStock mouvement) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(mouvement);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public MouvementStock findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(MouvementStock.class, id);
        } finally {
            em.close();
        }
    }

    public List<MouvementStock> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT m FROM MouvementStock m ORDER BY m.dateMouvement DESC", MouvementStock.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public void update(MouvementStock mouvement) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(mouvement);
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
            MouvementStock mouvement = em.find(MouvementStock.class, id);
            if (mouvement != null) {
                em.remove(mouvement);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
